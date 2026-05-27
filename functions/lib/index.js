"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.validateWebSocketToken = exports.syncOrderToESP32 = exports.generateDailyReport = exports.sendNotification = exports.sendOrderToKitchen = exports.updateInventoryAfterOrder = exports.generateVietQR = exports.processPayment = exports.updateTableStatus = exports.calculateOrderTotal = exports.onOrderCreated = exports.assignRoleToStaff = exports.createRestaurantProfile = exports.onUserCreated = exports.seedDemoDatabase = void 0;
const admin = require("firebase-admin");
const https_1 = require("firebase-functions/v2/https");
const firestore_1 = require("firebase-functions/v2/firestore");
const scheduler_1 = require("firebase-functions/v2/scheduler");
var seed_1 = require("./seed");
Object.defineProperty(exports, "seedDemoDatabase", { enumerable: true, get: function () { return seed_1.seedDemoDatabase; } });
admin.initializeApp();
const db = admin.firestore();
function requireAuth(request) {
    if (!request.auth)
        throw new https_1.HttpsError("unauthenticated", "Login required");
    return request.auth.uid;
}
exports.onUserCreated = (0, firestore_1.onDocumentCreated)("users/{userId}", async (event) => {
    const user = event.data?.data();
    if (!user)
        return;
    await db.collection("audit_logs").add({
        restaurantId: user.restaurantId ?? "global",
        actorId: event.params.userId,
        action: "USER_PROFILE_CREATED",
        targetType: "users",
        targetId: event.params.userId,
        createdAt: admin.firestore.FieldValue.serverTimestamp()
    });
});
exports.createRestaurantProfile = (0, https_1.onCall)(async (request) => {
    const uid = requireAuth(request);
    const { name, address, phone } = request.data;
    const restaurantRef = db.collection("restaurants").doc();
    await restaurantRef.set({ id: restaurantRef.id, ownerId: uid, name, address, phone, createdAt: Date.now() });
    await db.collection("staff").doc(`${uid}_${restaurantRef.id}`).set({
        id: `${uid}_${restaurantRef.id}`, userId: uid, restaurantId: restaurantRef.id, role: "MANAGER", status: "active"
    });
    return { restaurantId: restaurantRef.id };
});
exports.assignRoleToStaff = (0, https_1.onCall)(async (request) => {
    requireAuth(request);
    const { staffId, role } = request.data;
    await db.collection("staff").doc(staffId).update({ role });
    await db.collection("audit_logs").add({ action: "ROLE_ASSIGNED", targetType: "staff", targetId: staffId, after: { role }, createdAt: Date.now() });
    return { success: true };
});
exports.onOrderCreated = (0, firestore_1.onDocumentCreated)("orders/{orderId}", async (event) => {
    const order = event.data?.data();
    if (!order)
        return;
    const orderId = event.params.orderId;
    const itemsSnap = await db.collection("order_items").where("orderId", "==", orderId).get();
    const total = itemsSnap.docs.reduce((sum, doc) => sum + Number(doc.data().qty ?? 0) * Number(doc.data().price ?? 0), 0);
    await event.data?.ref.update({ totalAmount: total, status: "NEW", updatedAt: admin.firestore.FieldValue.serverTimestamp() });
    if (order.tableId)
        await updateTableStatusInternal(order.tableId, "OCCUPIED", orderId);
    await sendOrderToKitchenInternal(order.restaurantId, orderId, order.tableId ?? "Takeaway");
    await syncOrderToESP32Internal(order.restaurantId, orderId, "NEW");
});
exports.calculateOrderTotal = (0, https_1.onCall)(async (request) => {
    requireAuth(request);
    const { orderId } = request.data;
    const items = await db.collection("order_items").where("orderId", "==", orderId).get();
    const total = items.docs.reduce((sum, doc) => sum + Number(doc.data().qty ?? 0) * Number(doc.data().price ?? 0), 0);
    await db.collection("orders").doc(orderId).update({ totalAmount: total });
    return { total };
});
exports.updateTableStatus = (0, https_1.onCall)(async (request) => {
    requireAuth(request);
    const { tableId, status, orderId } = request.data;
    await updateTableStatusInternal(tableId, status, orderId);
    return { success: true };
});
exports.processPayment = (0, https_1.onCall)(async (request) => {
    requireAuth(request);
    const { orderId, restaurantId, amount, method } = request.data;
    const paymentRef = db.collection("payments").doc();
    await paymentRef.set({ id: paymentRef.id, orderId, restaurantId, amount, method, status: "COMPLETED", paidAt: Date.now() });
    await db.collection("orders").doc(orderId).update({ paymentStatus: "COMPLETED", status: "COMPLETED" });
    return { paymentId: paymentRef.id };
});
exports.generateVietQR = (0, https_1.onCall)(async (request) => {
    requireAuth(request);
    const { orderId, amount } = request.data;
    return { vietQrPayload: `vietqr://mock?orderId=${orderId}&amount=${amount}` };
});
exports.updateInventoryAfterOrder = (0, firestore_1.onDocumentUpdated)("orders/{orderId}", async (event) => {
    const before = event.data?.before.data();
    const after = event.data?.after.data();
    if (before?.status !== "COMPLETED" && after?.status === "COMPLETED") {
        await db.collection("audit_logs").add({ restaurantId: after.restaurantId, action: "INVENTORY_AUTO_REDUCE", targetType: "orders", targetId: event.params.orderId, createdAt: Date.now() });
    }
});
exports.sendOrderToKitchen = (0, https_1.onCall)(async (request) => {
    requireAuth(request);
    const { restaurantId, orderId, tableCode } = request.data;
    await sendOrderToKitchenInternal(restaurantId, orderId, tableCode);
    return { success: true };
});
exports.sendNotification = (0, https_1.onCall)(async (request) => {
    requireAuth(request);
    const ref = await db.collection("notifications").add({ ...request.data, createdAt: Date.now(), read: false });
    return { notificationId: ref.id };
});
exports.generateDailyReport = (0, scheduler_1.onSchedule)("every day 23:55", async () => {
    const today = new Date().toISOString().slice(0, 10);
    const payments = await db.collection("payments").where("status", "==", "COMPLETED").get();
    const byRestaurant = new Map();
    payments.docs.forEach((doc) => {
        const p = doc.data();
        const current = byRestaurant.get(p.restaurantId) ?? { revenue: 0, orderCount: 0 };
        current.revenue += Number(p.amount ?? 0);
        current.orderCount += 1;
        byRestaurant.set(p.restaurantId, current);
    });
    await Promise.all([...byRestaurant.entries()].map(([restaurantId, data]) => db.collection("reports").doc(`${restaurantId}_${today}`).set({ id: `${restaurantId}_${today}`, restaurantId, date: today, ...data })));
});
exports.syncOrderToESP32 = (0, firestore_1.onDocumentUpdated)("orders/{orderId}", async (event) => {
    const after = event.data?.after.data();
    if (after)
        await syncOrderToESP32Internal(after.restaurantId, event.params.orderId, after.status);
});
exports.validateWebSocketToken = (0, https_1.onRequest)(async (request, response) => {
    const token = String(request.query.token ?? "");
    const snap = await db.collection("iot_devices").where("token", "==", token).limit(1).get();
    response.json({ valid: !snap.empty, deviceId: snap.docs[0]?.id ?? null });
});
async function updateTableStatusInternal(tableId, status, orderId) {
    await db.collection("tables").doc(tableId).update({ status, currentOrderId: orderId ?? null });
}
async function sendOrderToKitchenInternal(restaurantId, orderId, tableCode) {
    await db.collection("notifications").add({
        restaurantId, role: "kitchen", title: "New order", body: `Order ${orderId} from ${tableCode}`, type: "order_created", read: false, createdAt: Date.now()
    });
}
async function syncOrderToESP32Internal(restaurantId, orderId, status) {
    await db.collection("websocket_events").add({ type: "ORDER_STATUS", restaurantId, orderId, payload: { status }, createdAt: Date.now() });
}
//# sourceMappingURL=index.js.map