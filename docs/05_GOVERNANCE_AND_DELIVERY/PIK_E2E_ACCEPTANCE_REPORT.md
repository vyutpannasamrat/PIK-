# PIK — End-to-End Application Acceptance Report

- **Audit Date**: 2026-12-07
- **Target Commit**: `56f535e1b53d921b2c8bf05b802b52232dea7d40adb918db2b53e9bf9accb3f9` (`main`)
- **Scope**: Complete cross-layer audit of Android (`35` Gradle modules), Backend (`/api/v1/*`), PostgreSQL (`0001`–`0010` + `pg_repositories.mjs`), Security/Privacy, and CI/CD.

---

## 1. Executive Maturity Assessment

PIK has a **substantial, well-structured backend and Android domain/data foundation**, with CI passing on `main` (`Run 47719858515`, retaining `pik-android-artifacts`: Debug APK, Release AAB, Lint report) and live PostgreSQL 16 integration verified in CI (`49/49` backend tests, `0` skipped).

However, **end-to-end Android-to-Backend-to-PostgreSQL product readiness is NOT yet complete**:
1. **Hardcoded Non-Routable Android Base URL & Ephemeral Token Storage (`P0`)**:
   - `NetworkModule.kt` hardcodes `.baseUrl("https://api.pik.internal/")` and binds `AuthTokenProvider` to `InMemoryAuthTokenProvider` instead of Keystore-backed `SecureTokenStore`.
2. **UI-Only / Mocked Screens Despite Existing ViewModels/Backends (`P1`/`P2`)**:
   - `DuoWalletScreen.kt` renders hardcoded `remember { BigDecimal("650.00") }` mock data even though `DuoWalletViewModel` + `DefaultDuoExpenseRepository` + `/api/v1/finance/*` + PostgreSQL `financial_expenses` exist.
   - `ConsentCentreScreen.kt` uses local `SafetyConsentStateHolder` + local `blockedList` instead of `SafetyViewModel` + `DefaultSafetyRepository` (`/api/v1/safety/*`).
   - `HelpSupportScreen.kt` uses local `mutableStateOf` ticket list instead of `/api/v1/support/*`.
   - `VerificationScreen.kt` renders static default `VerificationState(UNVERIFIED)` instead of `AuthViewModel.getVerificationStatus()`.
   - `ConnectionPortalScreen.kt`, `PromisesScreen.kt`, `SelfCareScreen.kt`, `AchievementsScreen.kt`, `StoriesScreen.kt`, and `CallsScreen.kt` have no ViewModel/Repository backend wiring in the UI.
3. **Partial PostgreSQL Normalization (`P2`)**:
   - `auth`, `profile`, `chat`, `finance`, `support`, `social`, and `safety` persist to normalized relational SQL tables in `pg_repositories.mjs`; `matching`, `experiences`, `features`, `media`, `platform`, `admin`, and `dsar` still persist via `pik_domain_records` JSON snapshots.
4. **Physical Device & External Vendor Blockers (`BLOCKED`)**:
   - `adb devices -l` is empty; no physical Android device install or live on-device user journey has been executed.
   - External production providers (Supabase prod keys, Firebase `google-services.json`, OTP, DigiLocker/Yoti/Veriff 18+ KYC, CSAM/PhotoDNA, WebRTC TURN, `libsignal` key server, payment gateway, OWASP MASTG pen-test) remain unconfigured.

---

## 2. User Journey Acceptance Summary

| Journey | Android UI -> VM -> Repo | Backend `/api/v1/*` | PostgreSQL Persistence | Overall Status |
| :--- | :--- | :--- | :--- | :--- |
| **Registration, Login, Refresh, Logout, Deletion** | `AuthScreen` -> `AuthViewModel` -> `DefaultAuthRepository` | `/api/v1/auth/*`, `/api/v1/consents` | Normalized (`users`, `user_sessions`, `consent_records`) | **PARTIALLY IMPLEMENTED** (blocked by `api.pik.internal` + `InMemoryAuthTokenProvider` + no physical device test) |
| **Age Verification (`18+`) & Onboarding** | `OnboardingScreen` -> `OnboardingViewModel` wired; `VerificationScreen` static UI only | `/api/v1/auth/verification/*`, `/api/v1/onboarding/submit` | Normalized (`users.age_eligible_18_plus`) | **PARTIALLY IMPLEMENTED** (`VerificationScreen` disconnected; live KYC vendor `BLOCKED`) |
| **Profile & 3 Modes (Friends/Dating/Casual)** | `ProfileEditorScreen` -> `ProfileViewModel` -> `DefaultProfileRepository` | `/api/v1/profiles/me*`, `/api/v1/questionnaire/*` | Normalized (`user_profiles`) | **IMPLEMENTED BUT NOT VERIFIED** (on physical device) |
| **Discover & Recommendations (`Pik Pulse`)** | `DiscoverScreen` -> `DiscoverViewModel` -> `DefaultDiscoveryRepository` | `/api/v1/discovery` | Reads `user_profiles` / `safety` | **IMPLEMENTED BUT NOT VERIFIED** (on physical device) |
| **Connection Requests & Matching** | `MatchingScreen` -> `MatchingViewModel` -> `DefaultMatchingRepository` | `/api/v1/matches/*` | `pik_domain_records` JSON snapshot | **PARTIALLY IMPLEMENTED** (snapshot-only PG; `ConnectionPortalScreen` UI-only) |
| **1:1 Messaging, Delivery/Read States** | `InboxScreen` / `ChatThreadScreen` -> `ChatViewModel` -> `DefaultChatRepository` | `/api/v1/chat/*` | Normalized (`conversations`, `conversation_members`, `encrypted_messages`) | **IMPLEMENTED BUT NOT VERIFIED** (`libsignal` live key server `BLOCKED`; no device test) |
| **Media Sharing** | `ChatAttachmentViewModel` + `ExifMetadataStripper` + `AttachmentUploadWorker` | `/api/v1/media/upload-url` | `pik_domain_records` (`media` snapshot) | **PARTIALLY IMPLEMENTED** (signed URLs & object storage `BLOCKED` on vendor) |
| **Group Conversations** | Backend `chat.mjs` + `conversations` supports groups; Android `ChatThreadScreen` 1:1 focused | `/api/v1/chat/*` | Normalized (`conversations`, `conversation_members`) | **PARTIALLY IMPLEMENTED** |
| **Notifications (FCM)** | `DefaultFcmTokenRepository`, `PikNotificationChannels` | `/api/v1/notifications/devices*` | `pik_domain_records` (`platform` snapshot) | **BLOCKED** (`google-services.json` / FCM credentials missing) |
| **Social Feed, Stories & Communities** | `HomeFeedScreen` -> `FeedViewModel`; `CommunitiesScreen` -> `CommunitiesViewModel`; `StoriesScreen` static | `/api/v1/social/*` | Normalized (`saveSocialRelational`) + snapshot | **PARTIALLY IMPLEMENTED** (`StoriesScreen` UI-only) |
| **Explore, Celebrations & Experiences** | `ExploreScreen` -> `ExploreViewModel` -> `DefaultExperienceRepository` | `/api/v1/experiences/*` | `pik_domain_records` (`experience` snapshot) | **PARTIALLY IMPLEMENTED** (snapshot-only PG) |
| **Gifts & DUO WALLET** | `GiftsScreen` -> `GiftsViewModel` wired; `DuoWalletScreen` **hardcoded mock** (ignores `DuoWalletViewModel`) | `/api/v1/gifts`, `/api/v1/finance/*` | Normalized (`financial_expenses`, `financial_expense_shares`) | **MOCK IMPLEMENTATION** (UI) / **PARTIALLY IMPLEMENTED** (VM+Backend) |
| **Relationship Analytics (`F-14` Non-AI)** | `RelationshipInsightsScreen` -> `RelationshipInsightsViewModel` -> `DefaultSettingsAndAnalyticsRepository` | `/api/v1/analytics/insights` | Computed from persisted domains | **IMPLEMENTED BUT NOT VERIFIED** (on physical device) |
| **Blocking, Reporting & Moderation** | `SafetyViewModel` wired, but `ConsentCentreScreen` uses local state | `/api/v1/safety/*`, `/admin` | Normalized (`saveSafetyRelational`) + snapshot | **PARTIALLY IMPLEMENTED** (`ConsentCentreScreen` disconnected from `SafetyViewModel`) |
| **Account Deletion & DSAR** | `SettingsScreen` -> `SettingsViewModel` -> `DefaultSettingsAndAnalyticsRepository` | `/api/v1/privacy/dsar/export`, `/api/v1/auth/delete-account` | `pik_domain_records` (`dsar` snapshot) + relational tombstones | **IMPLEMENTED BUT NOT VERIFIED** (backend E2E & retry verified; Android device unverified) |
| **Settings, Privacy & Promises/Self-Care/Calls** | `SettingsScreen` wired; `PromisesScreen`, `SelfCareScreen`, `AchievementsScreen`, `CallsScreen` local/UI-only | `/api/v1/settings`, `/api/v1/promises` | `pik_domain_records` / `NOT_IMPLEMENTED` | **UI ONLY** (`Promises`, `SelfCare`, `Achievements`, `Calls`) |
