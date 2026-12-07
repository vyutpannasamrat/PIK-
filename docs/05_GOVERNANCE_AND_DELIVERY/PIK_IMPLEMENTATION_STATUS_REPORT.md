# PIK — Implementation Status Report

- **Date**: 2026-12-07
- **Branch**: `main`

## Summary Counts (`F-01`–`F-29`)
- **Total Features Tracked**: `29` (`F-01`–`F-29`, including `F-25` permanently excluded per `ADR-039` and `F-23`/`F-24`/`F-26`/`F-27` deferred post-final per `ADR-016`).
- **Implemented & Verified**: `2` (`F-01`, `F-04`)
- **Integrated (Android + Backend + DB), Pending Physical-Device E2E**: `12` (`F-06`, `F-11`, `F-12`, `F-13`, `F-14`, `F-16`, `F-18`, `F-19`, `F-20`, `F-21`, `F-22`, `F-28`)
- **Partially Implemented (Snapshot DB / Partial External Vendor)**: `5` (`F-02`, `F-03`, `F-07`, `F-09`, `F-15`)
- **Blocked by External Dependency**: `4` (`F-05` KYC, `F-08` `libsignal` key server, `F-10` WebRTC TURN, `F-17` prod SPKI pins & MASTG)
- **Backend Only**: `1` (`F-29`)
- **Not Implemented (Post-Final / Permanently Excluded)**: `5` (`F-23`, `F-24`, `F-25`, `F-26`, `F-27`)

## Key Engineering Completions Since Baseline `d88fad2`
1. **P0 Network & Token Persistence (`71cc1d0`)**: `NetworkEnvironmentValidator`, `BuildConfig.PIK_ENV` / `API_BASE_URL` / TLS pin config, `TokenVault` + `Mutex`-synchronized `PersistentAuthTokenProvider`.
2. **P1 UI-to-Backend Wiring (`898cdc8`, `9a123d8`)**: `DuoWalletScreen` -> `DuoWalletViewModel`, `ConsentCentreScreen` -> `SafetyViewModel`, `HelpSupportScreen` -> `SupportViewModel` / `SupportRepository`.
3. **P2 UI-to-Backend Wiring (current batch)**: `VerificationScreen` -> `VerificationViewModel`, `ConnectionPortalScreen` -> `ConnectionPortalViewModel`, `PromisesScreen` -> `PromisesViewModel`, `SelfCareScreen` -> `SelfCareViewModel`, `AchievementsScreen` -> `AchievementsViewModel`, `StoriesScreen` -> `StoriesViewModel` (`GrowthRepository` / `SocialRepository`).
