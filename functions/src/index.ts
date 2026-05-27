import * as admin from "firebase-admin";
import {onCall, HttpsError, onRequest} from "firebase-functions/v2/https";
import {onDocumentCreated, onDocumentUpdated} from "firebase-functions/v2/firestore";
import {onSchedule} from "firebase-functions/v2/scheduler";
export {seedDemoDatabase} from "./seed";

admin.initializeApp();
const db = admin.firestore();

function requireAuth(request: any) {
  if (!request.auth) throw new HttpsError("unauthenticated", "Login required");
  return request.auth.uid;
}

export const onUserCreated = onDocumentCreated("users/{userId}", async (event) => {
  const user = event.data?.data();
  if (!user) return;
  await db.collection("audit_logs").add({
    restaurantId: user.restaurantId ?? "global",
    actorId: event.params.userId,
    action: "USER_PROFILE_CREATED",
    targetType: "users",
    targetId: event.params.userId,
    createdAt: admin.firestore.FieldValue.serverTimestamp()
  });
});

export const createRestaurantProfile = onCall(async (request) => {
  const uid = requireAuth(request);
  const {name, address, phone} = request.data;
  const restaurantRef = db.collection("restaurants").doc();
  await restaurantRef.set({id: restaurantRef.id, ownerId: uid, name, address, phone, createdAt: Date.now()});
  await db.collection("staff").doc(`${uid}_${restaurantRef.id}`).set({
    id: `${uid}_${restaurantRef.id}`, userId: uid, restaurantId: restaurantRef.id, role: "MANAGER", status: "active"
  });
  return {restaurantId: restaurantRef.id};
});

export const assignRoleToStaff = onCall(async (request) => {
  requireAuth(request);
  const {staffId, role} = request.data;
  await db.collection("staff").doc(staffId).update({role});
  await db.collection("audit_logs").add({action: "ROLE_ASSIGNED", targetType: "staff", targetId: staffId, after: {role}, createdAt: Date.now()});
  return {success: true};
});

export const onOrderCreated = onDocumentCreated("orders/{orderId}", async (event) => {
  const order = event.data?.data();
  if (!order) return;
  const orderId = event.params.orderId;
  const itemsSnap = await db.collection("order_items").where("orderId", "==", orderId).get();
  const total = itemsSnap.docs.reduce((sum, doc) => sum + Number(doc.data().qty ?? 0) * Number(doc.data().price ?? 0), 0);
  await event.data?.ref.update({totalAmount: total, status: "NEW", updatedAt: admin.firestore.FieldValue.serverTimestamp()});
  if (order.tableId) await updateTableStatusInternal(order.tableId, "OCCUPIED", orderId);
  await sendOrderToKitchenInternal(order.restaurantId, orderId, order.tableId ?? "Takeaway");
  await syncOrderToESP32Internal(order.restaurantId, orderId, "NEW");
});

export const calculateOrderTotal = onCall(async (request) => {
  requireAuth(request);
  const {orderId} = request.data;
  const items = await db.collection("order_items").where("orderId", "==", orderId).get();
  const total = items.docs.reduce((sum, doc) => sum + Number(doc.data().qty ?? 0) * Number(doc.data().price ?? 0), 0);
  await db.collection("orders").doc(orderId).update({totalAmount: total});
  return {total};
});

export const updateTableStatus = onCall(async (request) => {
  requireAuth(request);
  const {tableId, status, orderId} = request.data;
  await updateTableStatusInternal(tableId, status, orderId);
  return {success: true};
});

export const processPayment = onCall(async (request) => {
  requireAuth(request);
  const {orderId, restaurantId, amount, method} = request.data;
  const paymentRef = db.collection("payments").doc();
  await paymentRef.set({id: paymentRef.id, orderId, restaurantId, amount, method, status: "COMPLETED", paidAt: Date.now()});
  await db.collection("orders").doc(orderId).update({paymentStatus: "COMPLETED", status: "COMPLETED"});
  return {paymentId: paymentRef.id};
});

export const generateVietQR = onCall(async (request) => {
  requireAuth(request);
  const {orderId, amount} = request.data;
  return {vietQrPayload: `vietqr://mock?orderId=${orderId}&amount=${amount}`};
});

export const updateInventoryAfterOrder = onDocumentUpdated("orders/{orderId}", async (event) => {
  const before = event.data?.before.data();
  const after = event.data?.after.data();
  if (before?.status !== "COMPLETED" && after?.status === "COMPLETED") {
    await db.collection("audit_logs").add({restaurantId: after.restaurantId, action: "INVENTORY_AUTO_REDUCE", targetType: "orders", targetId: event.params.orderId, createdAt: Date.now()});
  }
});

export const sendOrderToKitchen = onCall(async (request) => {
  requireAuth(request);
  const {restaurantId, orderId, tableCode} = request.data;
  await sendOrderToKitchenInternal(restaurantId, orderId, tableCode);
  return {success: true};
});

export const sendNotification = onCall(async (request) => {
  requireAuth(request);
  const ref = await db.collection("notifications").add({...request.data, createdAt: Date.now(), read: false});
  return {notificationId: ref.id};
});

export const generateDailyReport = onSchedule("every day 23:55", async () => {
  const today = new Date().toISOString().slice(0, 10);
  const payments = await db.collection("payments").where("status", "==", "COMPLETED").get();
  const byRestaurant = new Map<string, {revenue: number; orderCount: number}>();
  payments.docs.forEach((doc) => {
    const p = doc.data();
    const current = byRestaurant.get(p.restaurantId) ?? {revenue: 0, orderCount: 0};
    current.revenue += Number(p.amount ?? 0);
    current.orderCount += 1;
    byRestaurant.set(p.restaurantId, current);
  });
  await Promise.all([...byRestaurant.entries()].map(([restaurantId, data]) =>
    db.collection("reports").doc(`${restaurantId}_${today}`).set({id: `${restaurantId}_${today}`, restaurantId, date: today, ...data})
  ));
});

export const syncOrderToESP32 = onDocumentUpdated("orders/{orderId}", async (event) => {
  const after = event.data?.after.data();
  if (after) await syncOrderToESP32Internal(after.restaurantId, event.params.orderId, after.status);
});

export const validateWebSocketToken = onRequest(async (request, response) => {
  const token = String(request.query.token ?? "");
  const snap = await db.collection("iot_devices").where("token", "==", token).limit(1).get();
  response.json({valid: !snap.empty, deviceId: snap.docs[0]?.id ?? null});
});

async function updateTableStatusInternal(tableId: string, status: string, orderId?: string) {
  await db.collection("tables").doc(tableId).update({status, currentOrderId: orderId ?? null});
}

async function sendOrderToKitchenInternal(restaurantId: string, orderId: string, tableCode: string) {
  await db.collection("notifications").add({
    restaurantId, role: "kitchen", title: "New order", body: `Order ${orderId} from ${tableCode}`, type: "order_created", read: false, createdAt: Date.now()
  });
}

async function syncOrderToESP32Internal(restaurantId: string, orderId: string, status: string) {
  await db.collection("websocket_events").add({type: "ORDER_STATUS", restaurantId, orderId, payload: {status}, createdAt: Date.now()});
}
