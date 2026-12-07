# PIK — Physical Device Acceptance Preparation

- **Prepared**: 2026-12-07
- **Target Commit**: `9a123d877977fa1f2bc4b7c10fde7952379a8ccad7563dbd887b0cda62fa4a52` (`main`)
- **CI Artifact Reference**: Run [`47724104259`](https://github.com/vyutpannasamrat/PIK-/actions/runs/47724104259) · `pik-android-artifacts` (`ID 16019486603`, `47,109,941` bytes)
- **Physical Device Status**: **NOT YET EXECUTED (`adb.exe devices -l` empty — no device attached)**

---

## 1. Verified Application Identity, Manifest & SDK Compatibility
- **Application ID**: `com.pik.app` (`versionCode = 1`, `versionName = "0.1.0-alpha"`, `app/build.gradle.kts`)
- **Supported SDK Range** (`PikAndroidApplicationConventionPlugin.kt` + `aapt2 dump badging`):
  - `minSdk = 26` (Android 8.0 Oreo)
  - `targetSdk = 35` (Android 15)
  - `compileSdk = 35` (compatible with Android 16 physical test devices)
- **Manifest Security & Permissions** (`app/src/main/AndroidManifest.xml`):
  - `PikApplication`, exported launcher `MainActivity`, non-exported `FileProvider` (`com.pik.app.fileprovider`).
  - `android:allowBackup="false"`, `android:fullBackupContent="false"`, `android:networkSecurityConfig="@xml/network_security_config"`.
  - Declared permissions: `INTERNET`, `POST_NOTIFICATIONS`, `CAMERA` (`required="false"`), `RECORD_AUDIO`, `VIBRATE`, `RECEIVE_BOOT_COMPLETED`, `USE_BIOMETRIC`, `USE_FINGERPRINT`, `ACCESS_NETWORK_STATE`, `FOREGROUND_SERVICE`.

---

## 2. Build Artifacts & Signing Certificate Verification
- **Debug APK** (`app/build/outputs/apk/debug/app-debug.apk`, `43,693,698` bytes locally; also retained in CI `pik-android-artifacts`):
  - Verified with `apksigner.bat verify --print-certs`:
    - `Signer #1 certificate DN`: `C=US, O=Android, CN=Android Debug`
    - `SHA-256`: `f8c17a27296c54a122f9cca1533458abd3eebebb3292477fb42ce573c68d0112`
- **Release AAB** (`app/build/outputs/bundle/release/app-release.aab`, `16,073,364` bytes locally; retained in CI `pik-android-artifacts`):
  - Minified with R8 (`isMinifyEnabled = true`, `isShrinkResources = true`). Requires a production/beta release keystore for Play/internal app sharing distribution.

---

## 3. Backend Base URL & External Device Reachability
- **Configurable Base URL** (`core/core-network/build.gradle.kts`):
  - `BuildConfig.API_BASE_URL` is configurable at build time via `-PPIK_API_BASE_URL=https://<your-staging-host>/` (defaults to `https://api.pik.internal/`).
- **TLS / Cleartext Constraint** (`network_security_config.xml` + `NetworkModule.kt`):
  - `network_security_config.xml` sets `cleartextTrafficPermitted="false"` and trusts only `system` CAs.
  - `NetworkModule.buildOkHttpClient` enforces `ConnectionSpec.MODERN_TLS` (TLS 1.2 / 1.3).
  - **Result**: An external physical Android phone **cannot** connect to `https://api.pik.internal/` or plain `http://<LAN-IP>:8080`. Before device testing, `backend/api` + PostgreSQL 16 must be reachable over **HTTPS with a system-trusted TLS certificate** (staging deployment or HTTPS tunnel), and the APK must be built with:
    ```powershell
    .\gradlew.bat :app:assembleDebug -PPIK_API_BASE_URL=https://<reachable-staging-api>/
    ```

---

## 4. Auth, Session Persistence, Error Handling & Navigation Readiness
- **Auth & Token Persistence**: `DefaultAuthRepository` persists JWT/refresh tokens into Keystore-encrypted `SecureTokenStore` via `PersistentAuthTokenProvider` (`AuthInterceptor.kt`), surviving app restarts; `AuthInterceptor` injects `Authorization: Bearer <token>` and `X-Correlation-Id`.
- **Error Handling**: `PikStateContainer` renders `Loading`, `Error` (with Retry callback), `Empty`, and `Success`.
- **Navigation**: `PikNavRoot` (`Auth -> Onboarding -> Home` 6 tabs: `Home`, `Discover`, `Create`, `Inbox`, `Explore`, `You` + `InboxThread(conversationId)` + 16 `You` sub-screens).

---

## 5. Exact Prerequisites & Installation Instructions
1. **Hardware**: Physical Android device (Android 8.0–16) with **Developer Options** and **USB Debugging** enabled.
2. **Verify ADB connection**:
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" devices -l
   ```
3. **Start/Deploy Reachable HTTPS Staging Backend + PostgreSQL 16** (with `DATABASE_URL`, `SUPABASE_JWT_SECRET`, `PIK_ENV=staging`, and migrations `0001`–`0010` applied).
4. **Build & Install Device-Targeted Debug APK**:
   ```powershell
   .\gradlew.bat :app:assembleDebug -PPIK_API_BASE_URL=https://<reachable-staging-api>/
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r app\build\outputs\apk\debug\app-debug.apk
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell am start -n com.pik.app/.MainActivity
   ```

---

## 6. Physical-Device Acceptance Test Plan (Real Backend — No Mocks)

| ID | Journey | Preconditions / Action | Expected Real-Device & PostgreSQL Result |
| :--- | :--- | :--- | :--- |
| **DEV-01** | Install, Launch & Health | Install APK, launch `MainActivity` | App opens on `AuthScreen` without crash; `logcat` shows zero uncaught exceptions or PII/token leaks. |
| **DEV-02** | Registration, Age Gate & Session Persistence | Attempt underage DOB (expect `403 UNDERAGE_RESTRICTED`), then register 18+ account, force-stop app, relaunch | `users` row created in PostgreSQL; token persists in `SecureTokenStore` across process restart. |
| **DEV-03** | Onboarding & Profile Creation | Complete `OnboardingScreen` (select Friends/Dating modes), edit bio/city/interests in `ProfileEditorScreen` | `user_profiles` updated in PostgreSQL; mode preferences survive relaunch. |
| **DEV-04** | Discovery & Matching | Open `Discover` tab across Friends vs Dating; send connection request; accept from second test account | Hard mode isolation enforced; mutual match visible in `MatchingScreen`. |
| **DEV-05** | 1:1 Messaging & Read States | Open `Inbox` -> `ChatThreadScreen`, send message, open on second account | Message persisted in `encrypted_messages`, sequence number incremented, delivery/read state updated. |
| **DEV-06** | Social Feed & Communities | Create post + reaction + comment in `HomeFeedScreen`; create/join group in `CommunitiesScreen` | Persists via `/api/v1/social/*` and reloads cleanly after restart. |
| **DEV-07** | DUO WALLET & Support (`F-28`) | Add split expense in `DuoWalletScreen`; submit ticket in `HelpSupportScreen` | Exact decimal balance persisted in `financial_expenses`; ticket persisted in `support_tickets`. |
| **DEV-08** | Safety, Privacy, DSAR & Settings | Block user in `ConsentCentreScreen`, verify hidden in Discovery; request DSAR export & settings update in `SettingsScreen` | Block enforced server-side; DSAR export & settings persisted. |

---

## 7. External Services Required Before Full Journey Testing (`BLOCKED`)
- **Required for basic device E2E**: Reachable HTTPS staging URL for `backend/api` + PostgreSQL 16.
- **Required for full production/closed-beta journeys**:
  - `Supabase` staging/production credentials
  - `Firebase` `google-services.json` & FCM server key (push notifications)
  - SMS/Email OTP provider (`PIK_OTP_PROVIDER_URL`, `PIK_OTP_PROVIDER_KEY`)
  - 18+ Age/KYC vendor (DigiLocker / Yoti / Veriff)
  - Object storage + PhotoDNA/CSAM & malware scanners (media uploads)
  - WebRTC STUN/TURN/SFU relay credentials (audio/video calls)
  - `libsignal-android` live pre-key server
  - Payment provider credentials (non-custodial/settlement integrations if enabled)
