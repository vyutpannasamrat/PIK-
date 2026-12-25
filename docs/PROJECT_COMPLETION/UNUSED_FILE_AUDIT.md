# PIK — Unused, Orphaned & Unwired File Audit

- **Audit Date**: 2026-12-23
- **Methodology**: Static import/reference graph across all `.kt`, `.kts`, `.xml`, `.mjs`, `.sql`, `.json`, `.yml`, `.toml` files (excluding `build/`, `.gradle/`, `.git/`, `.kotlin/`, `.idea/`, `.cxx/`), combined with Hilt/Compose/Gradle/manifest runtime-discovery awareness.

## 1. Confirmed Unwired / Under-Integrated Files (NOT Safe to Delete — Must Wire or Document)

| Path | Category | Static Main Refs | Test Refs | Investigation & Disposition |
|---|---|---:|---:|---|
| `core/core-notifications/src/main/kotlin/com/pik/core/notifications/OemBatteryExemptionHelper.kt` | `ACTIVE` (Fixed!) | 0 → **1** | 1 | Previously implemented & tested only; **now wired into `SettingsScreen.kt`** (`feature/settings/build.gradle.kts` added `projects.core.notifications`). |
| `backend/api/src/rateLimiter.mjs` | `ACTIVE` (Fixed!) | 0 → **1** | 1 | Previously tested only in `http.test.mjs`; **now wired into `server.mjs`** automatically when `REDIS_REST_URL` & `REDIS_REST_TOKEN` are set, with async support added to `middleware.mjs`. |
| `backend/api/src/experiences.mjs` (`computeCelebrationOverlap`) | `ACTIVE` (Fixed!) | 0 → **1** | 1 | Previously test-only export (`MOD-0008`); **now exposed at `POST /api/v1/celebrations/overlap`** ignoring `personalBelief`. |
| `backend/api/src/promises.mjs` | `LEGACY` | 1 → 0 (route replaced) | 1 (`api.test.mjs`) | Stateless `handleCreatePromise` superseded on `server.mjs` by persistent `features.handleCreatePersistentPromise`; retained solely for direct import in `api.test.mjs`. |
| `backend/api/src/outboxWorker.mjs` | `UNCERTAIN` | 0 | 1 (`http.test.mjs`) | Production-ready `TransactionalOutboxWorker` awaiting live PostgreSQL scheduler/cron runner once Supabase migrations `0001`–`0012` are applied. **Retain.** |
| `app/src/main/kotlin/com/pik/app/InAppUpdatePolicy.kt` | `ACTIVE` (Scaffold) | 0 | 0 | Implements `REM-060` (`NG-06`) `IMMEDIATE`/`FLEXIBLE` Play In-App Updates policy. Requires `AppUpdateManager` Play Store runtime binding on release devices. **Retain; wire during Play Console integration.** |
| `core/core-analytics/src/main/kotlin/com/pik/core/analytics/PikTelemetryTracker.kt` | `ACTIVE` (Scaffold) | 0 | 0 | Telemetry helper for `F-17`. Requires OpenTelemetry/Firebase Analytics backend sink. **Retain.** |
| `core/core-security/src/main/kotlin/com/pik/core/security/BiometricPromptAuthenticator.kt` | `ACTIVE` (Scaffold) | 0 | 0 | Class 3 biometric prompt wrapper (`REM-030`). Wire in `SettingsScreen` / sensitive action gate. **Retain.** |
| `core/core-security/src/main/kotlin/com/pik/core/security/PlayIntegrityVerifier.kt` | `ACTIVE` (Scaffold) | 0 | 0 | `REM-014` Play Integrity adapter (`BLOCKED` pending Cloud project number). **Retain.** |
| `core/core-security/src/main/kotlin/com/pik/core/security/SensitiveClipboardHelper.kt` | `ACTIVE` (Scaffold) | 0 | 0 | MASVS clipboard auto-expiry/sensitive flag helper. **Retain.** |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/AttachmentUploadWorker.kt` | `ACTIVE` (Scaffold) | 0 | 0 | WorkManager `CoroutineWorker` for encrypted uploads (`REM-016`). Needs `PickVisualMedia` launcher integration in `ChatThreadScreen`. **Retain.** |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/PersistableUriHelper.kt` | `ACTIVE` (Scaffold) | 0 | 0 | `takePersistableUriPermission` wrapper (`REM-005`). **Retain.** |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/DefaultE2eeCipherProvider.kt` | `ACTIVE` (Adapter) | 0 | 1 | Feature-layer adapter delegating to `:domain` `E2eeCipher` implemented by `DefaultE2eeCipher` in `:data`. **Retain.** |
| `feature/recommendations/src/main/kotlin/com/pik/feature/recommendations/ExperienceEcosystemModels.kt` | `ACTIVE` (Models) | 0 | 0 | Enumerates 10 Experience Ecosystem types & 6 Celebrations sections (`F-18`/`F-19`). **Retain.** |
| `feature/selfcare/src/main/kotlin/com/pik/feature/selfcare/SoloModeHabitTracker.kt` | `ACTIVE` (Domain) | 0 | 0 | Non-punitive SDT habit domain helper (`PIK-PSY-0003`/`0007`). **Retain.** |
| `feature/stories/src/main/kotlin/com/pik/feature/stories/StoryExpirationEvaluator.kt` | `ACTIVE` (Domain) | 0 | 0 | Client-side 24h story expiration helper. **Retain.** |
| `feature/profile/.../AdaptiveQuestionnaireEngine.kt`, `feature/intelligence/.../RelationshipAnalyticsEngine.kt`, `feature/recommendations/.../PikPulseRanker.kt`, `feature/gifts/.../GiftMemoryPolicy.kt`, `feature/matching/.../MutualMatchEvaluator.kt`, `feature/promises/.../PromiseRecurrenceCalculator.kt`, `feature/settings/.../DsarAccountLifecycleCoordinator.kt`, `feature/social/.../SocialCirclePrivacyGuard.kt`, `feature/support/.../SupportStateMachine.kt`, `domain/.../FeatureEligibilityEvaluator.kt`, `core/core-network/.../RequestFlowController.kt` | `ACTIVE` (Unit-tested engines) | 0 | 1–2 | Pure domain/policy engines referenced in `research_to_product_registry.json` and unit tests; backend mirrors enforce the same invariants server-side. **Retain.** |

## 2. False-Positive Non-References Explained (Runtime / Framework Discovery)
- `build-logic/convention/src/main/kotlin/*.kt` (5 convention plugins): Discovered dynamically by Gradle plugin IDs (`pik.android.*`).
- `core/core-database/.../DatabaseModule.kt`, `data/.../DataModule.kt`: Discovered via Hilt `@Module` / `@InstallIn` annotation processing.
- `app/.../MainActivity.kt` (`PikNavRoot`, `PikMainShell`, etc.): Entry point referenced in `AndroidManifest.xml`.
- `backend/api/src/server.mjs`: Primary runtime entrypoint and imported by 22 test suites.

## 3. Gradle Version Catalog (`gradle/libs.versions.toml`) Audit
After checking **both** module `build.gradle.kts` files **and** `build-logic/convention/src/main/kotlin/*.kt` (`findLibrary(...)` + dot notation), **15** catalog aliases currently have zero direct references:
- `androidx-lifecycle-runtime-ktx`
- `androidx-compose-ui-test-junit4`, `androidx-compose-ui-test-manifest`, `androidx-test-ext-junit`, `androidx-espresso-core`, `junit-jupiter` (instrumentation / JUnit5 future test deps)
- `androidx-paging-runtime`, `androidx-paging-compose` (reserved for Paging 3 feed/chat pagination)
- `coil-compose`, `coil-network-okhttp` (reserved for image thumbnail rendering)
- `androidx-camerax-core`, `androidx-camerax-camera2`, `androidx-camerax-lifecycle` (reserved for in-app CameraX capture)
- `androidx-media3-exoplayer`, `androidx-media3-ui` (reserved for video playback)

**Disposition**: **Do NOT remove** — none bloat APKs because they are not declared in any module's `dependencies {}` block, and they are approved stack entries in `AGENTS.md` §3 for upcoming media/CameraX/Media3/Paging3/androidTest phases.

## 4. Confirmed Orphaned Files
**0 files safely classified as delete-ready `ORPHANED`.** Every file in the 393-file inventory serves an active runtime, test, build, historical governance, or external-config purpose.
