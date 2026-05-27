# Tai lieu dau vao phan tich thiet ke he thong

> Ghi chu: source Kotlin goc trong `app/src` hien khong con trong repo. Tai lieu nay duoc tong hop tu `README.md` va bytecode da build trong `app/build/intermediates/classes/debug/transformDebugClassesWithAsm/dirs`.

## 1. Mo ta he thong

- Ten app/package: `com.example.finaltest`, ung dung quan ly nha hang.
- Muc dich: ho tro nha hang quan ly thuc don, dat mon, dat ban, don hang, bep, nhan su, thong bao va thong ke doanh thu.
- Van de giai quyet:
  - Khach hang co the xem menu, dat mon, dat ban, xem lich su va cap nhat ho so.
  - Nhan vien co the nhan order tai ban, theo doi don va checkout.
  - Bep co the xem hang doi mon va cap nhat trang thai che bien.
  - Quan ly/admin co the quan ly ban, khu vuc, mon an, nhan su, chi nhanh va xem thong ke.

## 2. Cong nghe va kien truc

- Android native, Kotlin, Jetpack Compose, Material 3.
- Navigation Compose voi sealed `Screen`.
- MVVM: `Screen` -> `ViewModel` -> `UseCase` -> `Repository` -> Firebase.
- DI: Hilt/Dagger qua `AppModule`, `RepositoryModule`.
- Firebase:
  - Authentication: dang nhap email/password, Google Sign-In.
  - Firestore: du lieu nghiep vu.
  - Realtime Database: live order/table/kitchen/online users.
  - Storage: anh mon an, avatar, banner, chi nhanh.
  - Cloud Messaging: thong bao.
  - Functions: validate voucher.

## 3. Danh sach vai tro nguoi dung

Enum `UserRole`:

- `CUSTOMER`: khach hang.
- `STAFF`: nhan vien phuc vu/thu ngan.
- `KITCHEN`: nhan vien bep.
- `MANAGER`: quan ly chi nhanh.
- `ADMIN`: quan tri he thong.

## 4. Danh sach man hinh/navigation

Routes trong `ui.navigation.Screen`:

- Auth: `login`, `register`.
- Customer: `customer_home`, `customer_menu`, `customer_reservation`, `customer_cart`, `customer_profile`.
- Staff: `staff_main`, `staff_dashboard`, `staff_orders`, `staff_take_order/{tableId}`, `staff_profile`.
- Admin/Manager: `admin_main`, `admin_dashboard`, `admin_menu`, `admin_food`, `admin_tables`, `admin_staff`, `admin_info`, `admin_analytics`, `admin_profile`.

Screen composable tim thay:

- `AuthScreen`
- `CustomerHomeScreen`, `CustomerMainScreen`, `CustomerMenuScreen`, `CustomerProfileScreen`
- `ReservationScreen`, `AdminDashboardScreen`, `StaffDashboardScreen`, `KitchenDashboardScreen`
- `StaffMainScreen`, `StaffOrdersListScreen`, `StaffTakeOrderScreen`
- `AdminMainScreen`, `AdminFoodScreen`, `AdminTablesScreen`, `AdminStaffScreen`, `AdminInfoScreen`

Luon dieu huong chinh:

- Chua dang nhap -> `AuthScreen`.
- Dang nhap thanh cong -> lay `UserRole`.
- `CUSTOMER` -> `CustomerMainScreen`.
- `STAFF` -> `StaffMainScreen`.
- `KITCHEN` -> `KitchenDashboardScreen`.
- `MANAGER`/`ADMIN` -> `AdminMainScreen`.

## 5. Danh sach chuc nang

- Dang nhap, dang ky, dang xuat, Google Sign-In.
- Lay/cap nhat ho so nguoi dung, FCM token.
- Xem danh muc, combo, topping, mon an.
- Tim kiem mon an, xem mon theo category, top foods.
- Gio hang: them/xoa/sua so luong/ap voucher.
- Tao order, xem lich su order, cap nhat trang thai, huy order.
- Dat ban, tim ban trong, xem dat ban cua user/toan bo, cap nhat trang thai dat ban.
- Quan ly ban va khu vuc: them/sua/xoa table, zone, cap nhat trang thai ban.
- Quan ly mon an: them/sua/xoa, bat/tat availability.
- Quan ly nhan su: load staff, them staff, doi role, kich hoat/vo hieu hoa, xoa.
- Quan ly chi nhanh: load/them/sua/xoa branch.
- Thong bao: load, dem unread, mark read, mark all read, delete, subscribe/unsubscribe topic.
- Bep realtime: nghe queue, mark cooking/completed.
- Bao cao: daily revenue, total revenue, top foods, peak hours.
- Seed du lieu mau.

## 6. Firebase collections/paths va fields

### Firestore

`users` -> model `User`

- `uid: String`
- `name: String`
- `email: String`
- `phoneNumber: String`
- `avatarUrl: String`
- `role/rawRole: String`
- `branchId: String`
- `isActive: Boolean`
- `points: Int`
- `totalOrders: Int`
- `fcmToken: String`
- `createdAt: Date`

`branches` -> `Branch`

- `branchId: String`, `name: String`, `address: String`, `phone: String`, `email: String`
- `image: String`
- `latitude: Double`, `longitude: Double`
- `openTime: String`, `closeTime: String`
- `isActive: Boolean`, `tableCount: Int`, `createdAt: Date`

`categories` -> `Category`

- `categoryId: String`, `name: String`, `image: String`, `description: String`, `order: Int`

`foods` -> `Food`

- `foodId: String`, `name: String`
- `basePrice: Long`, `price: Long`, `discountedPrice: Long`
- `categoryId: String`, `image: String`, `description: String`
- `isAvailable: Boolean`, `rating: Double`, `tags: List<String>`
- `branchId: String`, `soldCount: Int`, `discountPercent: Int`
- `toppingIds: List<String>`, `createdAt: Date`

`combos` -> `Combo`

- `comboId: String`, `name: String`, `description: String`
- `price: Long`, `originalPrice: Long`, `image: String`
- `foodIds: List<String>`, `isAvailable: Boolean`, `tag: String`, `createdAt: Date`

`toppings` -> `Topping`

- `toppingId: String`, `name: String`, `price: Long`, `isAvailable: Boolean`

`orders` -> `Order`

- `orderId: String`, `userId: String`, `tableId: String`, `branchId: String`
- `status: OrderStatus`
- `totalPrice: Long`, `originalPrice: Long`, `discount: Long`
- `voucherId: String`, `note: String`, `type: OrderType`
- `fcmTopic: String`, `createdAt: Date`, `updatedAt: Date`

`order_items` -> `OrderItem`

- `itemId: String`, `orderId: String`, `foodId: String`, `foodName: String`
- `quantity: Int`, `price: Long`, `note: String`
- `toppingIds: List<String>`, `toppingNames: List<String>`, `createdAt: Date`

`reservations` -> `Reservation`

- `reservationId: String`, `userId: String`, `tableId: String`
- `guestCount: Int`, `reservationDate: String`, `reservationTime: String`
- `status: ReservationStatus`, `zoneId: String`
- `note: String`, `specialRequest: String`
- `createdAt: Date`, `updatedAt: Date`

`tables` -> `Table`

- `tableId: String`, `tableNumber: String`, `capacity: Int`, `zoneId: String`
- `status: TableStatus`, `isActive: Boolean`
- `qrCode: String`, `currentOrderId: String`, `currentReservationId: String`
- `branchId: String`

`zones` -> `Zone`

- `zoneId: String`, `name: String`, `description: String`, `branchId: String`

`notifications` -> `Notification`

- `notificationId: String`, `userId: String`, `title: String`, `body: String`
- `type: NotificationType`, `data: Map<String, String>`
- `isRead: Boolean`, `topic: String`, `createdAt: Date`, `readAt: Date`

`vouchers` -> `Voucher`

- `voucherId: String`, `code: String`, `discountPercent: Int`
- `maxDiscount: Long`, `minOrderValue: Long`, `expiryDate: Date`
- `isActive: Boolean`, `description: String`, `usageCount: Int`, `maxUsage: Int`

`analytics` -> bao cao

- `DailyRevenue`: `id`, `type`, `branchId`, `date`, `revenue`, `orderCount`, `createdAt`
- `TopFoodsReport`: `id`, `type`, `weekStart`, `topFoods: List<TopFoodEntry>`, `createdAt`
- `PeakHourData`: `id`, `type`, `date`, `hourlyData: Map<String, Int>`, `createdAt`
- Cac `type` thay trong code: `DAILY_REVENUE`, `TOP_FOODS_WEEKLY`, `PEAK_HOURS`

Model phu tim thay:

- `Review`: `reviewId`, `userId`, `userName`, `userAvatar`, `foodId`, `branchId`, `orderId`, `rating`, `comment`, `images`, `createdAt`
- `Banner`: `bannerId`, `title`, `subtitle`, `image`, `link`, `isActive`, `order`, `createdAt`
- `GeneralSettings`: `appName`, `contactEmail`, `contactPhone`, `address`, `openTime`, `closeTime`, `currency`, `taxRate`, `serviceChargeRate`
- `BookingSettings`: `maxGuestsPerReservation`, `reservationBufferMinutes`, `maxAdvanceBookingDays`, `cancellationWindowMinutes`, `autoConfirm`, `reminderMinutesBefore`

### Realtime Database

`live_orders/{branchId}/{orderId}` -> `LiveOrder`

- `orderId: String`, `userId: String`, `tableId: String`, `status: String`, `totalPrice: Long`, `type: String`, `updatedAt: Long`

`live_tables/{branchId}/{tableId}` -> `LiveTable`

- `tableId: String`, `status: String`, `currentOrderId: String`, `updatedAt: Long`

`live_kitchen/{branchId}/{itemKey}` -> `LiveKitchenItem`

- `itemKey: String`, `orderId: String`, `tableId: String`, `foodName: String`, `quantity: Int`, `note: String`, `status: String`, `createdAt: Long`

`active_users/{uid}` -> `ActiveUser`

- `uid: String`, `isOnline: Boolean`, `lastSeen: Long`

## 7. Quan he du lieu

- `User.branchId` -> `Branch.branchId`.
- `Food.categoryId` -> `Category.categoryId`.
- `Food.branchId` -> `Branch.branchId`.
- `Food.toppingIds[]` -> `Topping.toppingId`.
- `Combo.foodIds[]` -> `Food.foodId`.
- `Order.userId` -> `User.uid`.
- `Order.tableId` -> `Table.tableId`.
- `Order.branchId` -> `Branch.branchId`.
- `Order.voucherId` -> `Voucher.voucherId`.
- `OrderItem.orderId` -> `Order.orderId`.
- `OrderItem.foodId` -> `Food.foodId`.
- `Reservation.userId` -> `User.uid`.
- `Reservation.tableId` -> `Table.tableId`.
- `Reservation.zoneId` -> `Zone.zoneId`.
- `Table.zoneId` -> `Zone.zoneId`.
- `Table.currentOrderId` -> `Order.orderId`.
- `Table.currentReservationId` -> `Reservation.reservationId`.
- `Notification.userId` -> `User.uid`.
- `Review.userId` -> `User.uid`, `foodId` -> `Food.foodId`, `branchId` -> `Branch.branchId`, `orderId` -> `Order.orderId`.

## 8. Enum trang thai

`OrderStatus`: `PENDING`, `CONFIRMED`, `COOKING`, `READY`, `SERVED`, `COMPLETED`, `CANCELLED`.

`OrderType`: `DINE_IN`, `TAKE_AWAY`, `DELIVERY`.

`ReservationStatus`: `PENDING`, `CONFIRMED`, `CHECKED_IN`, `COMPLETED`, `CANCELLED`, `NO_SHOW`.

`TableStatus`: `AVAILABLE`, `RESERVED`, `OCCUPIED`, `CLEANING`, `UNAVAILABLE`.

`NotificationType`: `ORDER_CREATED`, `ORDER_STATUS_CHANGED`, `FOOD_READY`, `RESERVATION_CREATED`, `RESERVATION_STATUS_CHANGED`, `REMINDER`, `NO_SHOW`, `PROMOTION`, `VOUCHER`, `GENERAL`.

## 9. Repository/service code can dua vao diagram

`AuthRepository`

- `getCurrentUser()`, `getCurrentUserId()`
- `getUserProfileFlow(userId)`
- `getUserRole(userId)`
- `signIn(email, password)`
- `signUp(email, password, name)`
- `signInWithGoogle(idToken)`
- `updateFcmToken(userId, token)`
- `updateProfile(userId, name, phoneNumber)`
- `signOut()`

`FoodRepository`

- `getFoodsByCategory(categoryId)`
- `getAllAvailableFoods()`
- `getTopFoods(limit)`
- `searchFoods(query)`
- `getFoodById(foodId)`
- `updateAvailability(foodId, isAvailable)`
- `createFood(food)`
- `updateFood(foodId, updates)`
- `deleteFood(foodId)`

`MenuRepository`

- `getCategories()`, `getCombos()`, `getToppings()`, `getToppingsByIds(ids)`

`OrderRepository`

- `getOrdersByUser(userId)`
- `getActiveOrdersByBranch(branchId)`
- `getAllOrdersByBranch(branchId)`
- `getOrderById(orderId)`
- `getItemsByOrder(orderId)`
- `createOrderWithItems(order, items)`
- `updateOrderStatus(orderId, status, branchId)`
- `cancelOrder(orderId, userId)`

`FirebaseReservationRepository`

- `getReservationsForUser(userId)`
- `getAllReservations()`
- `createReservation(reservation)`
- `updateReservationStatus(reservationId, status, tableId)`
- private `checkConflict(reservation)`, `timeToMinutes(time)`

`FirebaseTableRepository`

- `getTableById(tableId)`, `getTables()`, `getTablesByZone(zoneId)`, `getZones()`
- `createZone(zone)`, `updateZone(zone)`, `deleteZone(zoneId)`
- `createTable(table)`, `updateTable(table)`, `deleteTable(tableId)`
- `updateTableStatus(tableId, status)`
- `getAvailableTables(date, time, guestCount)`

`NotificationRepository`

- `getNotificationsForUser(userId)`
- `getUnreadCount(userId)`
- `markAsRead(notificationId)`
- `markAllAsRead(userId)`
- `deleteNotification(notificationId)`
- `subscribeToTopic(topic)`, `unsubscribeFromTopic(topic)`

`RealtimeRepository`

- `listenLiveOrders(branchId)`
- `listenLiveTables(branchId)`
- `listenKitchenQueue(branchId)`
- `updateKitchenItemStatus(branchId, itemKey, status)`
- `updateLiveTableStatus(branchId, tableId, status)`
- `setUserOnline(uid)`, `setUserOffline(uid)`

`AnalyticsRepository`

- `getDailyRevenue(branchId, days)`
- `getTopFoodsReport()`
- `getPeakHoursReport(date)`
- `getTotalRevenue(branchId, startDate, endDate)`

`BranchRepository`

- `getActiveBranches()`, `getBranchById(branchId)`

`VoucherRepository`

- `getActiveVouchers()`
- `validateVoucher(code, orderTotal)` qua Firebase Functions `validateVoucher`

`FirebaseStorageService`

- `uploadFoodImage(foodId, uri)`
- `uploadUserAvatar(userId, uri)`
- `uploadBanner(bannerId, uri)`
- `uploadBranchImage(branchId, uri)`
- `deleteImage(url)`

`DatabaseSeeder`

- `seedAll()`, seed: zones, tables, categories, toppings, foods, combos, vouchers, branches, settings, users.

## 10. Luong hoat dong chinh

### Dang nhap

1. User nhap email/password tren `AuthScreen`.
2. `LoginViewModel.authenticate()` goi private `login()`.
3. `AuthRepository.signIn(email, password)` goi Firebase Auth.
4. Thanh cong -> tra `uid`.
5. `LoginViewModel.fetchUserRole()` goi `AuthRepository.getUserRole(uid)`.
6. `AppNavGraph` dieu huong theo role.

### Dang ky

1. User chuyen sang register mode, nhap name/email/password/confirmPassword.
2. `LoginViewModel.authenticate()` goi private `register()`.
3. `AuthRepository.signUp(email, password, name)` goi Firebase Auth tao account.
4. Repository tao document `users/{uid}` voi role mac dinh `CUSTOMER`, `branchId = branch_01`, `isActive = true`, `points = 0`, `totalOrders = 0`.
5. Fetch role va dieu huong.

### Xem/tim mon

1. Customer mo menu.
2. `MenuViewModel` load category/combo qua `GetMenuUseCase` -> `MenuRepository`.
3. `FoodViewModel.loadFoodsByCategory(categoryId)` hoac `search(query)`.
4. `FoodRepository` query collection `foods` theo `categoryId`, `isAvailable`, hoac search.
5. UI nhan `StateFlow/UiState` va render list.

### Tao order

1. User/staff them mon vao gio hang.
2. `OrderViewModel.placeOrder(...)` hoac `StaffViewModel.placeOrder(...)`.
3. Tao `Order` va danh sach `OrderItem`.
4. `CreateOrderUseCase` -> `OrderRepository.createOrderWithItems(order, items)`.
5. Repository dung Firestore transaction tao document trong `orders` va `order_items`.
6. Cap nhat realtime path `live_orders/{branchId}/{orderId}` de staff/bep theo doi.

### Cap nhat trang thai order

1. Staff/bep/admin chon trang thai moi.
2. `OrderViewModel.updateStatus(...)` hoac `StaffViewModel.updateOrderStatus(...)`.
3. `OrderRepository.updateOrderStatus(orderId, status, branchId)` update `orders/{orderId}.status`, `updatedAt`.
4. Dong bo realtime `live_orders/{branchId}/{orderId}`.
5. Bep dung `KitchenViewModel.markCooking/markCompleted` -> `RealtimeRepository.updateKitchenItemStatus(...)`.

### Huy order

1. User chon huy don.
2. `OrderViewModel.cancelOrder(orderId, userId)`.
3. `OrderRepository.cancelOrder(orderId, userId)` kiem tra order ton tai, dung user, trang thai con duoc huy.
4. Update status `CANCELLED`.

### Dat ban

1. Customer mo `ReservationScreen`, chon ngay/gio/so khach/khu vuc.
2. `ReservationViewModel.findAvailableTables(date, time, guestCount)`.
3. `FirebaseTableRepository.getAvailableTables(...)` loc `tables` theo capacity va kiem tra `reservations` trung gio.
4. User chon ban va xac nhan.
5. `ReservationViewModel.makeReservation(reservation)`.
6. `FirebaseReservationRepository.createReservation(reservation)` goi `checkConflict`.
7. Neu khong trung -> add document vao `reservations`.

### Cap nhat trang thai dat ban

1. Staff/admin doi trang thai booking.
2. `ReservationViewModel.updateBookingStatus(reservationId, status, tableId)`.
3. `FirebaseReservationRepository.updateReservationStatus(...)` dung transaction update `reservations`.
4. Dong thoi cap nhat `tables/{tableId}`:
   - `CONFIRMED`/`CHECKED_IN` co the gan `currentReservationId`, status ban `OCCUPIED`.
   - Hoan tat/huy/no-show co the chuyen ban sang `CLEANING` hoac trang thai phu hop.

### Quan ly ban/khu vuc

1. Admin vao `AdminTablesScreen`.
2. `AdminViewModel.loadTables/loadZones`.
3. Them/sua/xoa goi `FirebaseTableRepository.create/update/deleteTable` hoac `create/update/deleteZone`.
4. Firestore collection `tables`, `zones` duoc cap nhat.

### Quan ly mon an

1. Admin vao `AdminFoodScreen`.
2. `AdminViewModel.loadFoods()`.
3. Them/sua/xoa/toggle availability goi `FoodRepository`.
4. Firestore collection `foods` duoc cap nhat.

### Quan ly nhan su

1. Admin vao `AdminStaffScreen`.
2. `AdminViewModel.loadStaff()`.
3. Them nhan su/cap nhat role/kich hoat/xoa goi Firestore `users`.
4. Field lien quan: `role`, `isActive`, `branchId`.

### Thong bao

1. App nhan FCM qua `RestaurantFcmService`/`ReservationNotificationService`.
2. Notification duoc luu/doc tu `notifications`.
3. `NotificationViewModel.load(userId)` lay notification va unread count.
4. User mark read/delete -> `NotificationRepository`.

### Thong ke

1. Admin/mo dashboard analytics.
2. `AnalyticsViewModel.loadDashboard(branchId)`.
3. `GetRevenueReportUseCase`, `GetTopFoodsUseCase` goi `AnalyticsRepository`.
4. Repository query `analytics` theo `type`, `branchId`, `date`.

## 11. Quyen truy cap du lieu de dua vao diagram

Day la quyen suy ra tu role/chuc nang, vi repo khong co Firebase Security Rules:

- Khach hang:
  - Xem menu, category, combo, topping, branch, voucher active.
  - Tao/xem/huy order cua chinh minh.
  - Tao/xem/cap nhat/huy reservation cua chinh minh theo rule nghiep vu.
  - Xem/cap nhat profile cua chinh minh.
  - Xem/xoa/mark read notification cua chinh minh.
- Staff:
  - Xem active orders theo branch.
  - Tao order tai ban, cap nhat trang thai order, checkout.
  - Xem/cap nhat trang thai ban, dat ban trong branch.
- Kitchen:
  - Xem `live_kitchen/{branchId}`.
  - Cap nhat trang thai item bep: cooking/completed.
- Manager:
  - Quan ly du lieu trong branch: orders, tables, zones, staff, foods, reservations, analytics.
- Admin:
  - Toan quyen: user/staff/branch/menu/table/reservation/order/analytics/seed data.

## 12. Goi y diagram

- Use Case Diagram: actor `Customer`, `Staff`, `Kitchen`, `Manager`, `Admin`; use case theo muc 5.
- Class Diagram: dung cac model trong muc 6 va enum muc 8.
- ERD/Firebase Database Diagram: dung collections/paths muc 6 va relation muc 7.
- Sequence Diagram:
  - Dang nhap.
  - Tao order.
  - Dat ban.
  - Cap nhat order tu bep.
  - Admin quan ly mon/ban.
- Activity Diagram:
  - Auth flow theo role.
  - Order lifecycle.
  - Reservation lifecycle.
- Component Diagram:
  - Compose UI, ViewModel, UseCase, Repository, Firebase Auth, Firestore, RTDB, Storage, FCM, Functions.
