# PIK — Actual System Architecture (Reconstructed From Source)

- **Audit Date**: 2026-12-23
- **Baseline**: `main` @ `84e29b7` (+ verified uncommitted working-tree changes)
- **Scope**: Reconstructed directly from live source files (`settings.gradle.kts`, `MainActivity.kt`, `DataModule.kt`, `PikDatabase.kt`, `PikApiService.kt`, `server.mjs`, `pg_repositories.mjs`, SQL `0001`–`0012`). Contains zero aspirational components.

---

## 1. Android Application Topology (`34` Gradle Modules + `build-logic` = `35` Projects)

Source: [settings.gradle.kts](../../settings.gradle.kts)

| Layer | Count | Modules |
|---|---:|---|
| Application | 1 | `:app` (`applicationId = "com.pik.app"`, `versionCode = 1`, `versionName = "0.1.0-alpha"`, `minSdk = 26`, `targetSdk = 35`, `compileSdk = 35`) |
| Core | 9 | `:core:common`, `:core:designsystem`, `:core:database`, `:core:network`, `:core:security`, `:core:navigation`, `:core:analytics`, `:core:notifications`, `:core:testing` |
| Shared | 2 | `:domain`, `:data` |
| Feature | 22 | `:feature:authentication`, `:feature:onboarding`, `:feature:verification`, `:feature:profile`, `:feature:discovery`, `:feature:matching`, `:feature:social`, `:feature:feed`, `:feature:stories`, `:feature:chat`, `:feature:calls`, `:feature:connection`, `:feature:intelligence`, `:feature:expenses`, `:feature:gifts`, `:feature:recommendations`, `:feature:promises`, `:feature:selfcare`, `:feature:achievements`, `:feature:settings`, `:feature:safety`, `:feature:support` |
| Convention Plugins | 1 | `build-logic` (included build) |

### Navigation Graph (`MainActivity.kt`)
- Single-activity Compose shell: `MainActivity` enables `SecureScreenFlag.enable(this)`, `enableEdgeToEdge()`, `preferHighRefreshRate()`, wraps `PikNavRoot` in `PikTheme`, and uses `PikMotion` with `rememberReduceMotion()`.
- Top-level `NavHost` (`PikRoute`, `startDestination = PikRoute.Auth`):
  1. `PikRoute.Auth` → `AuthScreen`
  2. `PikRoute.Onboarding` → `OnboardingScreen` (persists selected modes, clears `Auth` from back stack)
  3. `PikRoute.Home` → `PikMainShell` (6 `NavigationBar` tabs via `Crossfade`)
  4. `PikRoute.InboxThread(conversationId)` → `ChatThreadScreen`
- 6 Top-Level Tabs (`PikTopLevelTab`):
  - `HOME` → `HomeFeedScreen` (`:feature:feed`)
  - `DISCOVER` → `DiscoverScreen` (`:feature:discovery`)
  - `CREATE` → `CreateHubScreen` (shortcuts to Feed, Stories, Communities, Inbox)
  - `INBOX` → `InboxScreen` (`:feature:chat`)
  - `EXPLORE` → `ExploreScreen` (`:feature:recommendations`)
  - `YOU` → `YouDashboardScreen` + **16 `YouSubScreen` destinations** (`VERIFICATION`, `PROMISES`, `SELFCARE`, `ACHIEVEMENTS`, `STORIES`, `CALLS`, `RELATIONSHIP_INSIGHTS`, `PROFILE_EDITOR`, `MATCHING_REQUESTS`, `COMMUNITIES`, `GIFTS`, `SETTINGS` [now wired `onRequestAccountDeletion → CONSENT_CENTRE`], `CONNECTION_PORTAL`, `DUO_WALLET`, `CONSENT_CENTRE`, `HELP_SUPPORT`).
- `BackHandler` pops `YOU` sub-screens back to `YouSubScreen.ROOT`.

### Dependency Injection (`DataModule.kt`)
16 `@Singleton` `@Binds` bindings in [DataModule.kt](../../data/src/main/kotlin/com/pik/data/di/DataModule.kt):
- `AuthRepository` → `DefaultAuthRepository`
- `ProfileRepository` → `DefaultProfileRepository`
- `DiscoveryRepository` → `DefaultDiscoveryRepository`
- `MatchingRepository` → `DefaultMatchingRepository`
- `ChatRepository` → `DefaultChatRepository`
- `SafetyRepository` → `DefaultSafetyRepository`
- `SocialRepository` → `DefaultSocialRepository`
- `DuoExpenseRepository` → `DefaultDuoExpenseRepository`
- `ExperienceRepository` → `DefaultExperienceRepository`
- `SettingsAndAnalyticsRepository` → `DefaultSettingsAndAnalyticsRepository`
- `EligibilityRepository` → `DefaultEligibilityRepository`
- `FcmTokenRepository` → `DefaultFcmTokenRepository`
- `SupportRepository` → `DefaultSupportRepository`
- `GrowthRepository` → `DefaultGrowthRepository`
- `SystemHealthRepository` → `DefaultSystemHealthRepository`
- `E2eeCipher` → `DefaultE2eeCipher`

### Local Persistence (`core-database` + `core-security`)
- `PikDatabase` (`Room`, SQLCipher via `EncryptedDatabaseFactory`) stores 5 entities:
  - `local_drafts` (`LocalDraftEntity`)
  - `pending_attachments` (`AttachmentRecordEntity`)
  - `user_sessions` (`UserSessionEntity`)
  - `e2ee_sessions` (`E2eeSessionEntity` — wrapped keys)
  - `e2ee_prekeys` (`E2eePreKeyEntity` — wrapped private keys)
- `SecureTokenStore` + `KeystoreCryptoManager` (Android Keystore AES-256-GCM with explicit 12-byte IV via `GCMParameterSpec`).
- `AttachmentAesGcmCipher` encrypts media drafts; `ExifMetadataStripper` / `PersistableUriHelper` / `AttachmentUploadWorker` handle media pipeline.
- `core-notifications` exports `api(libs.firebase.messaging)` for `PikFirebaseMessagingService`, `PikNotificationChannels`, and `OemBatteryExemptionHelper` (wired in `SettingsScreen`).

### Networking (`core-network`)
- `NetworkModule` configures OkHttp + Retrofit (`PikApiService`), `AuthInterceptor`, `NetworkEnvironmentConfig`, `PiiLogRedactor`, and conditional certificate pinning.
- Request governance: `ApiRequestGovernor` (single-flight deduplication, idempotency keys, bounded retries) + `RequestFlowController` (debouncing, cancellation, throttling).

---

## 2. Backend Architecture (`backend/api/src/`)

- Runtime: Node.js ES modules (`node:http`, `node:crypto`, `node:zlib` gzip ≥ 1 KB), zero external npm runtime framework required.
- Route surface in [server.mjs](../../backend/api/src/server.mjs): **156 `/api/v1/*` routes** inside `routes` `Map`, plus `GET /admin` (HTML console), `GET /api/v1/health`, `GET /api/v1/metrics` (JWT-guarded in production), and `OPTIONS` CORS preflight (**159 HTTP handlers + OPTIONS**).
- Security middleware (`middleware.mjs`): `withZeroTrustGuard` enforces Bearer HS256 JWT validation (`timingSafeEqual`), active-session check (`guardWithActiveSession` → `auth.isSessionActive(sid)`), async/sync rate limiter (`await rateLimiter.allow(...)`), `Idempotency-Key` response replay (`x-idempotency-replayed: true`), and correlation IDs.
- Rate limiter selection (`server.mjs:84-86`): Uses `RedisRestRateLimiter` (Upstash REST) automatically when `REDIS_REST_URL` and `REDIS_REST_TOKEN` are set; falls back to in-memory `SlidingWindowRateLimiter(60, 60_000)` locally.
- Response security headers (`server.mjs:61-72`): `X-Content-Type-Options: nosniff`, `X-Frame-Options: DENY`, `Referrer-Policy: no-referrer`, `Cache-Control: no-store`, `Access-Control-Allow-Headers` includes `Idempotency-Key`.

### Cross-Feature Backend Wiring (`server.mjs`)

```mermaid
flowchart LR
  Auth["authStore / auth.mjs"] -->|"isSessionActive, consents, accountStatus"| Discovery["/api/v1/discovery"]
  Auth -->|"revokeSessions on delete"| DSAR["dsar.mjs"]
  Safety["safetyStore / moderation.mjs"] -->|"isBlockedBetween"| Chat["chat.mjs"]
  Safety -->|"isBlockedBetween"| Social["social.mjs"]
  Safety -->|"isBlockedBetween"| Matching["matching.mjs"]
  Safety -->|"isBlockedBetween"| Search["/api/v1/search"]
  Safety -->|"isBlockedBetween"| Profile["profile.mjs"]
  Safety -->|"isBlockedBetween"| Notif["platform_services.mjs"]
  Safety -->|"blocksByUserId merge"| Discovery
  Profile -->|"onBlockUser / onReportProfile"| Safety
  Features["featuresStore / remaining_features.mjs"] -->|"notificationMode"| Notif
  Features -->|"persistent promises"| Promises["POST /api/v1/promises"]
  DSAR -->|"cascade delete/archive"| Auth
  DSAR -->|"cascade"| Profile
  DSAR -->|"cascade"| Social
  DSAR -->|"cascade"| Finance["finance.mjs"]
  DSAR -->|"cascade"| Media["media.mjs"]
  DSAR -->|"cascade"| Matching
  DSAR -->|"cascade"| Connection["connection.mjs"]
```

### Persistence Layer (`db.mjs` + `pg_repositories.mjs`)
- Three runtime modes selected by `createPersistenceRepository({ env })`:
  1. `supabase_postgres` (SQL `BEGIN`/`COMMIT`/`ROLLBACK`, relational save/hydrate across all **14/14 domains** via `pg_repositories.mjs`, migrations `0001`–`0012` + rollbacks, **61 tables, 61 with RLS enabled**).
  2. `supabase_postgrest` (HTTP PostgREST adapter; explicitly refuses fake transactions).
  3. `local_durable_file` (atomic JSON snapshots with `onPersist` hooks; used in local dev/pilot when `DATABASE_URL` is unset).
- Production fail-closed: `createPersistenceRepository` throws if `NODE_ENV`/`APP_ENV=production` lacks PostgreSQL/Supabase credentials.
- Media storage (`media.mjs` + `s3_storage.mjs`): S3-compatible SigV4 adapter targeting local MinIO in `college_pilot`; fails closed with `503` when storage is unconfigured or unreachable.

---

## 3. External & Pilot Provider Boundaries (`college_pilot`)

| Capability | Current Implementation | Status |
|---|---|---|
| SMS OTP | `providers.mjs` interface; zero SMS calls in `college_pilot`; prod fails closed | Deferred (external vendor) |
| KYC / 18+ Verification | `providers.mjs` interface; self-declared age never labelled verified; prod fails closed | Deferred (external vendor) |
| Object Storage (Media) | `s3_storage.mjs` SigV4 MinIO adapter; `503` fail-closed | Local Docker daemon stopped & keys empty |
| Audio/Video Calls (TURN) | `/api/v1/calls/config` returns `callsAvailable: false`; `CallsScreen` disables call controls | Deferred (external TURN) |
| Push Delivery (FCM) | Android `PikFirebaseMessagingService` + backend device registry | Live FCM send awaits service account + device |
| AI Chatbot / LLM (`F-25`) | **Permanently excluded (`ADR-039`)**; zero LLM SDKs/routes | Excluded by product charter |

---

## 4. Architectural Gaps & Inconsistencies Observed

1. **Legacy file retained**: `backend/api/src/promises.mjs` is no longer mounted on `POST /api/v1/promises` (replaced by persistent `features.handleCreatePersistentPromise`), but remains imported by `api.test.mjs`.
2. **Database driver**: `pg` npm package is not installed in `backend/api/package.json`, and remote Supabase (`fzujtqcnfwmhksihbwxv.supabase.co`) has `0` migrated tables yet.
3. **Android scaffold utilities not yet wired to runtime UI**: `InAppUpdatePolicy.kt`, `PikTelemetryTracker.kt`, `BiometricPromptAuthenticator.kt`, `PlayIntegrityVerifier.kt`, `SensitiveClipboardHelper.kt`, and `PickVisualMedia` → `AttachmentUploadWorker` trigger inside `ChatThreadScreen`.
4. **Navigation**: `MainViewModel` stores `selectedTab`/`youSubScreen` in `SavedStateHandle` inside `PikRoute.Home` rather than nested NavGraphs per tab — functional and `BackHandler`-safe, with `InboxThread` pushed onto the root `NavHost`.
5. **E2EE scope**: Uses `DefaultE2eeCipher` (ECDH P-256 + ECDSA + HKDF + AES-256-GCM, `ADR-038` non-AGPLv3 path), NOT `libsignal-android` Double Ratchet/Sesame multi-device fan-out; requires formal external cryptographic audit prior to public launch.
