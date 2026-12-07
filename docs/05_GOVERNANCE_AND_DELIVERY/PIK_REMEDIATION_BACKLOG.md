# PIK — Prioritised Remediation Backlog

- **Audit Date**: 2026-12-07
- **Target Commit**: `56f535e` (`main`)

---

## P0 — Critical Security, Privacy, Financial & Foundation
1. **Configure Environment-Aware `API_BASE_URL` & TLS Pins (`GAP-INT-001`, `SEC-AUD-001`)**
   - **Files**: `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt:44-57`
   - **Action**: Replace hardcoded `https://api.pik.internal/` with `BuildConfig.API_BASE_URL` (`local` emulator/LAN, `staging`, `production`) and configure `CertificatePinConfig` for staging/prod.
   - **Regression Test**: Unit test verifying `NetworkModule` rejects cleartext and binds pins when configured.
2. **Wire `SecureTokenStore` into `AuthTokenProvider` (`GAP-INT-002`, `SEC-AUD-002`)**
   - **Files**: `core/core-network/.../NetworkModule.kt:40`, `data/.../DefaultAuthRepository.kt:32`, `core/core-security/.../SecureTokenStore.kt`
   - **Action**: Replace `InMemoryAuthTokenProvider` in Hilt DI with a `SecureTokenStore`-backed `AuthTokenProvider`.
   - **Regression Test**: Instrumentation/unit test verifying token persistence across repository re-instantiation and clearing on logout/DSAR deletion.

## P1 — Core Functional Integration Broken
3. **Connect `DuoWalletScreen` to `DuoWalletViewModel` (`GAP-INT-003`)**
   - **Files**: `feature/expenses/src/main/kotlin/com/pik/feature/expenses/DuoWalletScreen.kt:21-52`
   - **Action**: Inject `DuoWalletViewModel`, render `Loading`/`Empty`/`Error`/`Success` states, and wire expense creation + mutual settlement to `/api/v1/finance/*`.
   - **Regression Test**: `DuoWalletViewModelTest` + Compose UI test verifying real repository calls (no hardcoded `650.00`).
4. **Connect `ConsentCentreScreen` to `SafetyViewModel` (`GAP-INT-004`, `SEC-AUD-003`)**
   - **Files**: `feature/safety/src/main/kotlin/com/pik/feature/safety/ConsentCentreScreen.kt:29-80`
   - **Action**: Inject `SafetyViewModel` so consent toggles, block, and unblock persist via `/api/v1/safety/*` and `/api/v1/consents`.
   - **Regression Test**: `SafetyViewModelTest` + UI test verifying block/unblock persistence.
5. **Connect `HelpSupportScreen` to `/api/v1/support/*` (`GAP-INT-005`)**
   - **Files**: `feature/support/src/main/kotlin/com/pik/feature/support/HelpSupportScreen.kt`, `:domain`, `:data`
   - **Action**: Add `SupportRepository` + `DefaultSupportRepository` + `SupportViewModel` calling `PikApiService` (`/api/v1/support/categories`, `/api/v1/support/tickets`).
   - **Regression Test**: `SupportViewModelTest` verifying ticket submission and list hydration.
6. **Execute Physical-Device Install & E2E Smoke Suite (`GAP-INT-008`)**
   - **Action**: Connect an Android 16 physical device (`adb devices -l`), install `app-debug.apk`, and execute real login/discovery/chat/finance/support journeys against staging backend.

## P2 — Significant Features Incomplete or Snapshot-Only
7. **Wire Remaining UI-Only Screens (`VerificationScreen`, `ConnectionPortalScreen`, `PromisesScreen`, `SelfCareScreen`, `AchievementsScreen`, `StoriesScreen`) (`GAP-INT-006`)**
   - **Action**: Connect `VerificationScreen` to `AuthViewModel`, add backend `/api/v1/connections/*` + `ConnectionRepository` for `ConnectionPortalScreen`, and wire `Promises`/`SelfCare`/`Achievements`/`Stories` to ViewModels + repositories.
8. **Normalize Remaining 7 Backend Domains in `pg_repositories.mjs` (`GAP-INT-007`)**
   - **Files**: `backend/api/src/pg_repositories.mjs`, `backend/api/src/db.mjs`
   - **Action**: Add relational PostgreSQL persistence and hydration for `matching`, `experiences`, `features`, `media`, `platform`, `admin`, and `dsar` instead of `pik_domain_records` JSON snapshots.

## External Vendor Blockers (`BLOCKED`)
9. Provision production/staging credentials for Supabase, Firebase (`google-services.json`), OTP provider, DigiLocker/Yoti/Veriff 18+ KYC, PhotoDNA/CSAM & malware scanners, WebRTC STUN/TURN, `libsignal-android` key server, payment gateway, and schedule OWASP MASTG penetration testing.
