# PIK — Integration Gap Report

- **Audit Date**: 2026-12-07
- **Target Commit**: `56f535e` (`main`)

---

## 1. Critical Cross-Layer Integration Gaps

### GAP-INT-001 (`P0`): Hardcoded Non-Routable Retrofit Base URL
- **Location**: `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt:54`
- **Actual**: `.baseUrl("https://api.pik.internal/")` is hardcoded with no `BuildConfig` or environment switching (`local`/`staging`/`production`).
- **Impact**: Every Android HTTP call fails DNS resolution on a real device outside a mocked/proxied test harness.

### GAP-INT-002 (`P0`): Auth Tokens Stored Only in Memory (`InMemoryAuthTokenProvider`)
- **Location**: `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt:40`, `data/src/main/kotlin/com/pik/data/auth/DefaultAuthRepository.kt:32`
- **Actual**: `NetworkModule` binds `AuthTokenProvider` to `InMemoryAuthTokenProvider` while `SecureTokenStore` (`core/core-security`) is unused in DI.
- **Impact**: Users are logged out on every Android process death / app restart.

### GAP-INT-003 (`P1`): `DuoWalletScreen` Renders Hardcoded Mock Data Instead of `DuoWalletViewModel`
- **Location**: `feature/expenses/src/main/kotlin/com/pik/feature/expenses/DuoWalletScreen.kt:21-52`, `app/src/main/kotlin/com/pik/app/MainActivity.kt:232`
- **Actual**: `DuoWalletViewModel` + `DefaultDuoExpenseRepository` + `/api/v1/finance/*` + PostgreSQL `financial_expenses` all exist, yet `DuoWalletScreen()` uses `remember { FinancialLedgerEngine.splitEqually(BigDecimal("650.00"), 2) }`.
- **Impact**: DUO WALLET UI does not display or persist real expenses or settlements.

### GAP-INT-004 (`P1`): `ConsentCentreScreen` Uses Local State Instead of `SafetyViewModel`
- **Location**: `feature/safety/src/main/kotlin/com/pik/feature/safety/ConsentCentreScreen.kt:29-80`
- **Actual**: Uses `remember { SafetyConsentStateHolder() }` and local `blockedList` instead of injecting `SafetyViewModel` (`DefaultSafetyRepository` -> `/api/v1/safety/*`).
- **Impact**: Consent toggles and user blocks in Consent Centre are lost on navigation/restart and never reach the backend.

### GAP-INT-005 (`P1`): `HelpSupportScreen` Uses Local State Instead of `/api/v1/support/*`
- **Location**: `feature/support/src/main/kotlin/com/pik/feature/support/HelpSupportScreen.kt:37-46`
- **Actual**: `PikApiService` defines `/api/v1/support/categories` and `/api/v1/support/tickets`, and `support.mjs` persists to PostgreSQL `support_tickets`, but `:domain`/`:data` lack a `SupportRepository` and `HelpSupportScreen` stores tickets in `remember { mutableStateOf(emptyList()) }`.

### GAP-INT-006 (`P2`): Disconnected Feature Screens (`ConnectionPortal`, `Verification`, `Promises`, `SelfCare`, `Achievements`, `Stories`, `Calls`)
- **Locations**:
  - `feature/connection/.../ConnectionPortalScreen.kt` (backend `connection.mjs` has no REST route wired in `PikApiService.kt`)
  - `feature/verification/.../VerificationScreen.kt` (ignores `AuthViewModel.getVerificationStatus()`)
  - `feature/promises/.../PromisesScreen.kt` (local `mutableStateOf`)
  - `feature/selfcare/.../SelfCareScreen.kt` (local `mutableStateOf`)
  - `feature/achievements/.../AchievementsScreen.kt` (static UI)
  - `feature/stories/.../StoriesScreen.kt` (static parameter default; stories are fetched inside `FeedViewModel`)
  - `feature/calls/.../CallsScreen.kt` (static placeholder; WebRTC TURN `BLOCKED`)

### GAP-INT-007 (`P2`): Seven Backend Domains Still Persist via JSON Snapshots (`pik_domain_records`)
- **Location**: `backend/api/src/db.mjs:295-510`, `backend/api/src/pg_repositories.mjs`
- **Actual**: `auth`, `profile`, `chat`, `finance`, `support`, `social`, and `safety` have relational SQL tables in `pg_repositories.mjs`; `matching`, `experiences`, `features`, `media`, `platform`, `admin`, and `dsar` still write whole-domain JSON blobs to `pik_domain_records`.

### GAP-INT-008 (`P1` / Hardware): Physical-Device Verification Missing
- **Actual**: `adb.exe devices -l` returns no attached devices; real-device install, launch, and end-to-end UI flows have not been executed.
