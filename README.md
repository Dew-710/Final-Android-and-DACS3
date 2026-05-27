# Restaurant Management Android

Android Kotlin + Jetpack Compose + Firebase restaurant management project.

## Stack

- Kotlin, Jetpack Compose, Material 3
- MVVM + Clean Architecture
- Hilt Dependency Injection
- Firebase Auth, Firestore, Storage, FCM, Functions
- Room offline pending order queue
- DataStore-ready dependency for local settings/session
- Navigation Compose

## Phase Status

- DONE PHASE 1: Project setup
- DONE PHASE 2: Core layer
- DONE PHASE 3: Firebase base
- DONE PHASE 4: Auth module
- DONE PHASE 5: User and role module
- DONE PHASE 6: Restaurant module
- DONE PHASE 7: Menu module
- DONE PHASE 8: Table module
- DONE PHASE 9: Order module with offline queue
- DONE PHASE 10: Kitchen module
- DONE PHASE 11: Payment module with VietQR mock
- DONE PHASE 12: Inventory module
- DONE PHASE 13: Notification module
- DONE PHASE 14: Report module
- DONE PHASE 15: AI Assistant mock module
- DONE PHASE 16: IoT ESP32 module
- DONE PHASE 17: Role-specific UI vibes
- DONE PHASE 18: Firebase Security Rules
- DONE PHASE 19: Cloud Functions
- DONE PHASE 20: Final integration and demo seed structure

## Build

PowerShell:

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat :app:assembleDebug
```

APK:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Firebase Setup

1. Create Firebase project.
2. Add Android app with package:

```text
com.example.finaltest
```

3. Replace:

```text
app/google-services.json
```

with the real file from Firebase Console.

4. Enable Firebase products:

- Authentication: Email/Password
- Cloud Firestore
- Firebase Storage
- Cloud Messaging
- Cloud Functions
- Analytics
- Crashlytics

5. Deploy rules:

```bash
firebase deploy --only firestore:rules,storage
```

6. Deploy functions:

```bash
cd functions
npm install
npm run build
cd ..
firebase deploy --only functions
```

## Demo Accounts

Create these users manually in Firebase Auth with password `12345678`, then seed matching Firestore documents via `DemoSeeder.seed()` or by importing equivalent data:

- `admin@demo.com`
- `manager@demo.com`
- `waiter@demo.com`
- `cashier@demo.com`
- `kitchen@demo.com`
- `customer@demo.com`

Demo restaurant id:

```text
demo_restaurant
```

## Seed Firestore Demo Database

The backend includes a callable Cloud Function:

```text
seedDemoDatabase
```

It writes demo documents for:

```text
users, staff, roles, permissions, restaurants, categories, menus,
tables, orders, order_items, payments, suppliers, ingredients,
inventory, notifications, reports, feedbacks, promotions,
ai_chats, iot_devices, esp32_sessions
```

Build functions:

```bash
cd functions
npm install
npm run build
```

Run with Firebase Emulator:

```bash
firebase emulators:start --only functions,firestore,auth,storage
```

Call the function from an app/client with:

```json
{
  "confirm": "SEED_DEMO_DATABASE"
}
```

Production safety:

- In emulator, the function allows seeding with the confirmation string.
- In production, the caller must be authenticated with custom claim:

```json
{
  "admin": true
}
```

Function response:

```json
{
  "success": true,
  "restaurantId": "demo_restaurant",
  "documentsWritten": 40
}
```

## Common Issues

- `JAVA_HOME is not set`: use the PowerShell setup above.
- Firebase auth works but profile not found: create matching `users/{uid}` document.
- Firestore permission denied: verify staff document id pattern is `{uid}_{restaurantId}`.
- Payment editing denied: rules block updates after `COMPLETED`.
- ESP32 direct Firestore access is not supported; use the Functions/WebSocket gateway model.

## Main Project Paths

- Android app: `app/src/main/java/com/example/finaltest`
- Firestore rules: `firestore.rules`
- Storage rules: `storage.rules`
- Cloud Functions: `functions/src/index.ts`
