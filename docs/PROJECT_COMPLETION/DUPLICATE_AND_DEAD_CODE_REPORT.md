# PIK — Duplicate & Dead-Code Report

- **Audit Date**: 2026-12-23
- **Method**: Exact SHA-256 content hash comparison across all non-secret included files (`393` total), plus symbol/export cross-checking in Kotlin and Node.js.

## 1. Exact Byte-Level Duplicates

| SHA-256 Prefix | Files | Classification | Analysis & Action |
|---|---|---|---|
| `80789e5f0c` | `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml` == `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml` | **`DUPLICATE` (Intentional Android Requirement)** | Identical adaptive icon XML referenced separately by `android:icon` and `android:roundIcon` in `AndroidManifest.xml`. **Retain both.** *(Note: `lintDebug` also reports `2 MonochromeLauncherIcon` warnings — safe cosmetic enhancement for Android 13+ themed icons.)* |

*(Secret `.env` files excluded from content hashing to prevent accidental value exposure; `.env` and `backend/api/.env` are both `1,297 B` git-ignored local config copies required when running Docker Compose at root vs `node src/server.mjs` inside `backend/api/`.)*

## 2. Functional / Architectural Overlap & Superseded Handlers

| Candidate | Overlap With | Verdict | Action Taken |
|---|---|---|---|
| `backend/api/src/promises.mjs` (`handleCreatePromise`) | `backend/api/src/remaining_features.mjs` (`handleCreatePersistentPromise`) | **`LEGACY` Duplicate Route** | `server.mjs` previously mounted `POST /api/v1/promises` to stateless `promises.mjs` (dropping created promises!) while `POST /api/v1/promises/create` persisted them. **Fixed**: `server.mjs` now routes `POST /api/v1/promises` to `features.handleCreatePersistentPromise` (verified in `http.test.mjs`). Retained `promises.mjs` so `api.test.mjs` direct import continues passing. |
| `feature/chat/.../DefaultE2eeCipherProvider.kt` | `data/.../DefaultE2eeCipher.kt` | **Intentional Thin Adapter** | Delegates cleanly to `:domain` `E2eeCipher` implemented by `DefaultE2eeCipher` in `:data` so `:feature:chat` avoids depending on `:data`. **Retain.** |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_*.md` (18 files from `2026-12-07`) | `CURRENT_STATUS.md` + `docs/PROJECT_COMPLETION/*` | **`LEGACY` Point-in-Time Reports** | Duplicate overlapping audit snapshots whose counts (`48`/`49`) and bug lists (`api.pik.internal`, `InMemoryAuthTokenProvider`, mock `DuoWalletScreen`) are obsolete. **Retained for audit history**, explicitly marked `LEGACY` in `docs/README.md`. |
| `backend/api/src/finance.mjs` (`parseDecimalToMinorUnits`, `formatMinorUnits`) | Used internally inside `finance.mjs` | **Not Dead Code** | Exported helper functions invoked internally by `handleBreakupSettlement`, `handleCreateExpense`, `handleEditExpense`, and `handleListExpenses` (static cross-file check showed 0 external refs only because callers are in the same module). |
| `backend/api/src/middleware.mjs` (`verifySupabaseHs256Jwt`) | Used internally inside `withZeroTrustGuard` | **Not Dead Code** | Exported for reuse & called directly on line 149 of `middleware.mjs`. |

## 3. Dead / Empty UI Handlers Fixed Earlier & During This Audit
- `feature/feed/.../HomeFeedScreen.kt`: Removed hardcoded sample default `stories`/`posts` (`"Aarav · Friends"`, `"Meera · Social Circle"`) and replaced empty `AssistChip(onClick = {})` with story preview dialog.
- `feature/chat/.../ChatThreadScreen.kt`: Replaced local-only Compose reaction map with real backend `viewModel.reactToMessage(msg.id, reaction)`, added Delete button (`viewModel.deleteMessage`), and added on-device decrypted search filter.
- `feature/recommendations/.../ExploreScreen.kt`: Added `Retry` button on `PikUiState.Error` (`ExploreViewModel.dismissError`).
- `feature/support/.../HelpSupportScreen.kt`: Added `Retry` button on `PikUiState.Error` (`viewModel.loadTickets`).
- `feature/settings/.../SettingsScreen.kt`: Wired `OemBatteryExemptionHelper` (`NG-04` / `REM-062`).
- Static re-scan result across all `feature/`, `app/`, `data/`, `core/` main `.kt` files: **`0` empty `onClick = {}`, `0` empty `onRetry = {}`, `0` `TODO`/`FIXME`/`NotImplementedError`, `0` hardcoded sample lists**.
