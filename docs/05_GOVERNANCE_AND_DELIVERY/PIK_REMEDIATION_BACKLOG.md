# PIK — Prioritised Remediation Backlog

- **Audit Date**: 2026-12-07
- **Target Commit**: `main` (remediated in `898cdc8`, `9a123d8`)

---

## P0 — Critical Security, Privacy, Financial & Foundation
1. **Configure Environment-Aware `API_BASE_URL` & TLS Pins (`GAP-INT-001`, `SEC-AUD-001`) — `DONE` (`898cdc8` + configurable `PIK_TLS_PIN_HOST`/`PIK_TLS_PIN_SHA256`)**
   - **Files**: `core/core-network/build.gradle.kts`, `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt`
   - **Regression Test**: `NetworkConfigRegressionTest.kt`.
2. **Wire `SecureTokenStore` into `AuthTokenProvider` (`GAP-INT-002`, `SEC-AUD-002`) — `DONE` (`898cdc8`)**
   - **Files**: `core/core-network/src/main/kotlin/com/pik/core/network/AuthInterceptor.kt`, `NetworkModule.kt`, `data/src/main/kotlin/com/pik/data/auth/DefaultAuthRepository.kt`
   - **Regression Test**: `NetworkConfigRegressionTest.kt`.

## P1 — Core Functional Integration Broken
3. **Connect `DuoWalletScreen` to `DuoWalletViewModel` (`GAP-INT-003`) — `DONE` (`898cdc8`)**
   - **Files**: `feature/expenses/src/main/kotlin/com/pik/feature/expenses/DuoWalletScreen.kt`
4. **Connect `ConsentCentreScreen` to `SafetyViewModel` (`GAP-INT-004`, `SEC-AUD-003`) — `DONE` (`898cdc8`)**
   - **Files**: `feature/safety/src/main/kotlin/com/pik/feature/safety/ConsentCentreScreen.kt`
5. **Connect `HelpSupportScreen` to `/api/v1/support/*` (`GAP-INT-005`) — `DONE` (`9a123d8`)**
   - **Files**: `domain/.../SupportModels.kt`, `data/.../DefaultSupportRepository.kt`, `feature/support/.../SupportViewModel.kt`, `HelpSupportScreen.kt`
   - **Regression Test**: `SupportViewModelTest.kt`.
6. **Execute Physical-Device Install & E2E Smoke Suite (`GAP-INT-008`) — `BLOCKED` (hardware not attached)**
   - **Action**: Connect an Android 16 physical device (`adb devices -l`), install `app-debug.apk` built with `-PPIK_API_BASE_URL`, and execute `DEV-01`–`DEV-08` from `PIK_DEVICE_ACCEPTANCE_PREPARATION.md`.

## P2 — Significant Features Incomplete or Snapshot-Only
7. **Wire Remaining UI-Only Screens (`VerificationScreen`, `ConnectionPortalScreen`, `PromisesScreen`, `SelfCareScreen`, `AchievementsScreen`, `StoriesScreen`) (`GAP-INT-006`)**
   - **Action**: Connect `VerificationScreen` to `AuthViewModel`, add backend `/api/v1/connections/*` + `ConnectionRepository` for `ConnectionPortalScreen`, and wire `Promises`/`SelfCare`/`Achievements`/`Stories` to ViewModels + repositories.
8. **Normalize Remaining 7 Backend Domains in `pg_repositories.mjs` (`GAP-INT-007`)**
   - **Files**: `backend/api/src/pg_repositories.mjs`, `backend/api/src/db.mjs`
   - **Action**: Add relational PostgreSQL persistence and hydration for `matching`, `experiences`, `features`, `media`, `platform`, `admin`, and `dsar` instead of `pik_domain_records` JSON snapshots.

## External Vendor Blockers (`BLOCKED`)
9. Provision production/staging credentials for Supabase, Firebase (`google-services.json`), OTP provider, DigiLocker/Yoti/Veriff 18+ KYC, PhotoDNA/CSAM & malware scanners, WebRTC STUN/TURN, `libsignal-android` key server, payment gateway, and schedule OWASP MASTG penetration testing.
