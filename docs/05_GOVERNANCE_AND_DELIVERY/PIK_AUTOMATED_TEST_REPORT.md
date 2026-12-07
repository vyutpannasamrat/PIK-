# PIK — Automated Test Report

- **Date**: 2026-12-07
- **Branch**: `main`

## Executed Automated Suites
1. **Backend Node.js Suite (`npm test` in `backend/api`, Node `v24.22.1`)**:
   - Local host (`DATABASE_URL` unset): `tests 49`, `pass 48`, `fail 0`, `skipped 1` (`Live PostgreSQL disposable database integration test`), `duration_ms 3228.4084`.
   - CI live PostgreSQL 16 (`postgres:16-alpine`, Run `47724104259` / `146318253477`): `tests 49`, `pass 49`, `fail 0`, `skipped 0`.
2. **Android Unit Tests, Lint & Debug APK (`.\gradlew.bat testDebugUnitTest :app:lintDebug :app:assembleDebug --stacktrace`)**:
   - Result: `BUILD SUCCESSFUL in 8m` (`1624 actionable tasks: 328 executed, 1296 up-to-date`), exit code `0`.
   - Includes `NetworkConfigRegressionTest`, `SupportViewModelTest`, and all module unit tests across `core/*` and `feature/*`.
3. **Android Release AAB (`:app:bundleRelease`)**:
   - Verified in CI Run `47724104259` (`android-build-and-test` `146318253701` `completed / success`), retaining `pik-android-artifacts` (`47,109,941` bytes).
