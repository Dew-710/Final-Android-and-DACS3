import * as admin from "firebase-admin";
import {CallableRequest, HttpsError, onCall} from "firebase-functions/v2/https";

const DEMO_RESTAURANT_ID = "demo_restaurant";
const DEMO_PASSWORD = "12345678";
const DEMO_NOW = Date.now();

type DemoAccount = {
  key: string;
  email: string;
  name: string;
  role: string;
  staffRole?: string;
};

type SeedDoc = {
  collection: string;
  id: string;
  data: Record<string, unknown>;
};

const DEMO_ACCOUNTS: DemoAccount[] = [
  {key: "admin", email: "admin@demo.com", name: "Demo Admin", role: "admin", staffRole: "ADMIN"},
  {key: "manager", email: "manager@demo.com", name: "Demo Manager", role: "manager", staffRole: "MANAGER"},
  {key: "waiter", email: "waiter@demo.com", name: "Demo Waiter", role: "waiter", staffRole: "WAITER"},
  {key: "cashier", email: "cashier@demo.com", name: "Demo Cashier", role: "cashier", staffRole: "CASHIER"},
  {key: "kitchen", email: "kitchen@demo.com", name: "Demo Kitchen", role: "kitchen_staff", staffRole: "KITCHEN_STAFF"},
  {key: "customer", email: "customer@demo.com", name: "Demo Customer", role: "customer"}
];

function demoDocs(uidByKey: Record<string, string>): SeedDoc[] {
  const users = DEMO_ACCOUNTS.map((account) =>
    user(uidByKey[account.key], account.email, account.name, account.role)
  );

  const staff = DEMO_ACCOUNTS
    .filter((account) => account.staffRole)
    .map((account) =>
      staffDoc(uidByKey[account.key], account.email, account.name, account.staffRole as string)
    );

  return [
    ...users,
    ...staff,
    restaurant(uidByKey.manager),
    role("role_admin", "Admin", ["*"]),
    role("role_manager", "Restaurant Manager", ["menu.write", "order.write", "payment.write", "inventory.write", "report.read", "audit.read", "settings.write"]),
    role("role_waiter", "Waiter", ["order.create", "order.update", "table.read"]),
    role("role_cashier", "Cashier", ["payment.write", "order.read", "report.shift.read"]),
    role("role_kitchen", "Kitchen Staff", ["kitchen.read", "kitchen.update", "inventory.read"]),
    permission("perm_menu_write", "menu.write", "menu", "Create, update and delete menu items"),
    permission("perm_order_create", "order.create", "order", "Create customer orders"),
    permission("perm_payment_write", "payment.write", "payment", "Create and complete payments"),
    permission("perm_inventory_write", "inventory.write", "inventory", "Manage stock"),
    permission("perm_report_read", "report.read", "report", "Read management reports"),
    category("cat_main", "Main Dish", 1),
    category("cat_drink", "Drinks", 2),
    menu("dish_pho", "cat_main", "Pho Bo", "Vietnamese beef noodle soup", 65000),
    menu("dish_rice", "cat_main", "Com Ga", "Chicken rice with herbs", 55000),
    menu("dish_salmon", "cat_main", "Grilled Salmon", "Premium grilled salmon plate", 185000),
    menu("dish_coffee", "cat_drink", "Ca Phe Sua", "Vietnamese iced milk coffee", 30000),
    menu("dish_tea", "cat_drink", "Lotus Tea", "Signature lotus tea", 45000),
    table("table_a01", "Main", "A01", 4, "AVAILABLE"),
    table("table_a02", "Main", "A02", 2, "OCCUPIED", "order_demo_001"),
    table("table_b01", "Garden", "B01", 6, "RESERVED"),
    table("table_vip1", "VIP", "VIP1", 8, "AVAILABLE"),
    order("order_demo_001", "table_a02", uidByKey.waiter, "PREPARING", "UNPAID", 160000),
    orderItem("order_item_001", "order_demo_001", "dish_pho", "Pho Bo", 2, 65000, "preparing"),
    orderItem("order_item_002", "order_demo_001", "dish_coffee", "Ca Phe Sua", 1, 30000, "ready"),
    payment("payment_demo_pending", "order_demo_001", 160000, "vietqr", "PENDING"),
    supplier("supplier_freshfood", "Fresh Food Co", "0900111222", "Thu Duc wholesale market"),
    supplier("supplier_drinks", "Premium Drinks", "0900333444", "District 1"),
    ingredient("ing_beef", "Beef", "kg", 220000, "supplier_freshfood", 0),
    ingredient("ing_noodle", "Rice noodle", "kg", 35000, "supplier_freshfood", 0),
    ingredient("ing_coffee", "Coffee bean", "kg", 180000, "supplier_drinks", 0),
    inventory("inv_beef", "ing_beef", "Beef", 18.5, "kg", 5),
    inventory("inv_noodle", "ing_noodle", "Rice noodle", 35, "kg", 8),
    inventory("inv_coffee", "ing_coffee", "Coffee bean", 3, "kg", 4),
    notification("notif_kitchen_001", "kitchen", "New order", "Order from table A02", "order_created"),
    report(uidByKey.waiter),
    feedback(uidByKey.customer),
    promotion(),
    aiChat(uidByKey.manager),
    iotDevice(),
    esp32Session()
  ];
}

function user(id: string, email: string, name: string, roleValue: string): SeedDoc {
  return {
    collection: "users",
    id,
    data: {
      id,
      email,
      name,
      phone: "0900000000",
      avatarUrl: "",
      role: roleValue,
      restaurantId: roleValue === "customer" ? null : DEMO_RESTAURANT_ID,
      emailVerified: true,
      status: "active",
      createdAt: DEMO_NOW,
      updatedAt: DEMO_NOW
    }
  };
}

function staffDoc(userId: string, email: string, name: string, staffRole: string): SeedDoc {
  return {
    collection: "staff",
    id: `${userId}_${DEMO_RESTAURANT_ID}`,
    data: {
      id: `${userId}_${DEMO_RESTAURANT_ID}`,
      userId,
      restaurantId: DEMO_RESTAURANT_ID,
      role: staffRole,
      name,
      email,
      status: "active",
      joinedAt: DEMO_NOW
    }
  };
}

function restaurant(ownerId: string): SeedDoc {
  return {
    collection: "restaurants",
    id: DEMO_RESTAURANT_ID,
    data: {
      id: DEMO_RESTAURANT_ID,
      ownerId,
      name: "Lotus Bistro",
      address: "1 Demo Street, Ho Chi Minh City",
      phone: "0900000000",
      logoUrl: "",
      branchName: "Main Branch",
      workingHours: {
        monday: "08:00-22:00",
        tuesday: "08:00-22:00",
        wednesday: "08:00-22:00",
        thursday: "08:00-22:00",
        friday: "08:00-23:00",
        saturday: "08:00-23:00",
        sunday: "08:00-22:00"
      },
      settings: {
        currency: "VND",
        serviceFee: 0,
        taxPercent: 8,
        vietQrBank: "MOCK_BANK",
        vietQrAccount: "0000000000"
      },
      createdAt: DEMO_NOW,
      updatedAt: DEMO_NOW
    }
  };
}

function role(id: string, name: string, permissions: string[]): SeedDoc {
  return {collection: "roles", id, data: {id, restaurantId: DEMO_RESTAURANT_ID, name, permissions, createdAt: DEMO_NOW}};
}

function permission(id: string, code: string, module: string, description: string): SeedDoc {
  return {collection: "permissions", id, data: {id, code, module, description}};
}

function category(id: string, name: string, sortOrder: number): SeedDoc {
  return {collection: "categories", id, data: {id, restaurantId: DEMO_RESTAURANT_ID, name, sortOrder, active: true}};
}

function menu(id: string, categoryId: string, name: string, description: string, price: number): SeedDoc {
  return {
    collection: "menus",
    id,
    data: {
      id,
      restaurantId: DEMO_RESTAURANT_ID,
      categoryId,
      name,
      description,
      price,
      imageUrl: "",
      available: true,
      searchKeywords: name.toLowerCase().split(" "),
      createdAt: DEMO_NOW,
      updatedAt: DEMO_NOW
    }
  };
}

function table(id: string, area: string, code: string, capacity: number, status: string, currentOrderId: string | null = null): SeedDoc {
  return {collection: "tables", id, data: {id, restaurantId: DEMO_RESTAURANT_ID, area, code, capacity, status, currentOrderId}};
}

function order(id: string, tableId: string, staffId: string, status: string, paymentStatus: string, totalAmount: number): SeedDoc {
  return {
    collection: "orders",
    id,
    data: {id, restaurantId: DEMO_RESTAURANT_ID, tableId, customerId: null, staffId, status, paymentStatus, totalAmount, cancelReason: "", createdAt: DEMO_NOW}
  };
}

function orderItem(id: string, orderId: string, menuItemId: string, name: string, qty: number, price: number, status: string): SeedDoc {
  return {collection: "order_items", id, data: {id, orderId, menuItemId, name, qty, price, status, note: ""}};
}

function payment(id: string, orderId: string, amount: number, method: string, status: string): SeedDoc {
  return {collection: "payments", id, data: {id, orderId, restaurantId: DEMO_RESTAURANT_ID, method, amount, status, vietQrPayload: `vietqr://mock?orderId=${orderId}&amount=${amount}`, paidAt: 0}};
}

function supplier(id: string, name: string, phone: string, address: string): SeedDoc {
  return {collection: "suppliers", id, data: {id, restaurantId: DEMO_RESTAURANT_ID, name, phone, address}};
}

function ingredient(id: string, name: string, unit: string, costPrice: number, supplierId: string, expiresAt: number): SeedDoc {
  return {collection: "ingredients", id, data: {id, restaurantId: DEMO_RESTAURANT_ID, name, unit, costPrice, supplierId, expiresAt}};
}

function inventory(id: string, ingredientId: string, name: string, quantity: number, unit: string, minThreshold: number): SeedDoc {
  return {collection: "inventory", id, data: {id, restaurantId: DEMO_RESTAURANT_ID, ingredientId, name, quantity, unit, minThreshold}};
}

function notification(id: string, roleName: string, title: string, body: string, type: string): SeedDoc {
  return {collection: "notifications", id, data: {id, restaurantId: DEMO_RESTAURANT_ID, role: roleName, title, body, type, read: false, createdAt: DEMO_NOW}};
}

function report(waiterUid: string): SeedDoc {
  return {
    collection: "reports",
    id: `${DEMO_RESTAURANT_ID}_today`,
    data: {
      id: `${DEMO_RESTAURANT_ID}_today`,
      restaurantId: DEMO_RESTAURANT_ID,
      date: new Date(DEMO_NOW).toISOString().slice(0, 10),
      revenue: 5500000,
      orderCount: 82,
      bestSelling: {dish_pho: 24, dish_coffee: 18},
      staffPerformance: {[waiterUid]: 2200000},
      tableOccupancy: {table_a01: 5, table_a02: 8}
    }
  };
}

function feedback(customerUid: string): SeedDoc {
  return {collection: "feedbacks", id: "feedback_demo_001", data: {id: "feedback_demo_001", restaurantId: DEMO_RESTAURANT_ID, orderId: "order_demo_001", customerId: customerUid, rating: 5, comment: "Great service", createdAt: DEMO_NOW}};
}

function promotion(): SeedDoc {
  return {collection: "promotions", id: "promo_welcome10", data: {id: "promo_welcome10", restaurantId: DEMO_RESTAURANT_ID, code: "WELCOME10", type: "percent", value: 10, status: "active", startAt: DEMO_NOW, endAt: DEMO_NOW + 30 * 86400000}};
}

function aiChat(managerUid: string): SeedDoc {
  return {collection: "ai_chats", id: `default_${managerUid}`, data: {id: `default_${managerUid}`, restaurantId: DEMO_RESTAURANT_ID, userId: managerUid, messages: [{role: "assistant", content: "Ask me about revenue, stock or orders.", createdAt: DEMO_NOW}]}};
}

function iotDevice(): SeedDoc {
  return {collection: "iot_devices", id: "esp32_kitchen_001", data: {id: "esp32_kitchen_001", restaurantId: DEMO_RESTAURANT_ID, name: "Kitchen ESP32", type: "kitchen_display", token: "demo-esp32-token", status: "online", lastSeenAt: DEMO_NOW}};
}

function esp32Session(): SeedDoc {
  return {collection: "esp32_sessions", id: "esp32_session_001", data: {id: "esp32_session_001", deviceId: "esp32_kitchen_001", restaurantId: DEMO_RESTAURANT_ID, status: "connected", ip: "192.168.1.50", connectedAt: DEMO_NOW, disconnectedAt: 0}};
}

async function assertSeedAllowed(request: CallableRequest): Promise<void> {
  if (request.data?.confirm !== "SEED_DEMO_DATABASE") {
    throw new HttpsError("invalid-argument", "Missing confirm=SEED_DEMO_DATABASE");
  }
}

async function ensureDemoAuthUsers(): Promise<Record<string, string>> {
  const uidByKey: Record<string, string> = {};

  for (const account of DEMO_ACCOUNTS) {
    let userRecord;
    try {
      userRecord = await admin.auth().getUserByEmail(account.email);
      await admin.auth().updateUser(userRecord.uid, {
        password: DEMO_PASSWORD,
        displayName: account.name,
        emailVerified: true,
        disabled: false
      });
    } catch {
      userRecord = await admin.auth().createUser({
        email: account.email,
        password: DEMO_PASSWORD,
        displayName: account.name,
        emailVerified: true,
        disabled: false
      });
    }

    if (account.role === "admin") {
      await admin.auth().setCustomUserClaims(userRecord.uid, {admin: true});
    }

    uidByKey[account.key] = userRecord.uid;
  }

  return uidByKey;
}

export const seedDemoDatabase = onCall(async (request) => {
  await assertSeedAllowed(request);
  const uidByKey = await ensureDemoAuthUsers();
  const docs = demoDocs(uidByKey);
  const db = admin.firestore();
  let batch = db.batch();
  let count = 0;

  for (const doc of docs) {
    batch.set(db.collection(doc.collection).doc(doc.id), doc.data, {merge: true});
    count += 1;
    if (count % 450 === 0) {
      await batch.commit();
      batch = db.batch();
    }
  }

  await batch.commit();
  return {
    success: true,
    restaurantId: DEMO_RESTAURANT_ID,
    password: DEMO_PASSWORD,
    documentsWritten: docs.length,
    uidByKey,
    demoAccounts: DEMO_ACCOUNTS.map((account) => account.email)
  };
});
