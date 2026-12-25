# PIK — File Cleanup, Modification & Removal Log

- **Audit Date**: 2026-12-23
- **Safety Policy**: Zero destructive deletions performed; zero user changes (`gradle.properties`) overwritten; zero secrets logged, modified, or committed; zero Git pushes performed.

## 1. Files Deleted
**None (`0` files deleted).** Every file in the 393-file repository inventory has an active runtime, test, build, historical audit, or external configuration purpose.

## 2. Files Created During Audit & Remediation
- `backend/supabase/migrations/0011_rls_security_hardening.sql` & `_rollback.sql` *(earlier batch)*
- `backend/supabase/migrations/0012_normalized_runtime_tables.sql` & `_rollback.sql` *(all 8 new tables RLS-enabled)*
- `data/src/test/kotlin/com/pik/data/auth/DefaultAuthRepositoryTest.kt`
- `docs/PROJECT_COMPLETION/REPOSITORY_FILE_INVENTORY.md`
- `docs/PROJECT_COMPLETION/DOCUMENTATION_TRACEABILITY.md`
- `docs/PROJECT_COMPLETION/UNUSED_FILE_AUDIT.md`
- `docs/PROJECT_COMPLETION/DUPLICATE_AND_DEAD_CODE_REPORT.md`
- `docs/PROJECT_COMPLETION/RESEARCH_IMPLEMENTATION_GAPS.md`
- `docs/PROJECT_COMPLETION/FILE_CLEANUP_LOG.md`
- `docs/PROJECT_COMPLETION/REPOSITORY_AUDIT_EXECUTION_LOG.md`

## 3. Files Repaired / Modified
- `settings.gradle.kts`: Corrected comment `(21)` → `(22)` feature modules.
- `core/core-network/src/main/kotlin/com/pik/core/network/PikApiService.kt`: Added `RevokeSessionsRequestDto`/`revokeSessions` and `ReactChatMessageRequestDto`/`reactToChatMessage` + `reactions` field on `ChatMessageDto`.
- `domain/src/main/kotlin/com/pik/domain/chat/ChatModels.kt`: Added `reactToMessage` to `ChatRepository`.
- `data/src/main/kotlin/com/pik/data/auth/DefaultAuthRepository.kt`: Wired `revokeSession` and `revokeAllOtherSessions` to backend `/api/v1/auth/sessions/revoke`.
- `data/src/main/kotlin/com/pik/data/chat/DefaultChatRepository.kt`: Excluded self when selecting peer prekey bundle (`UserSessionDao`); wired `reactToMessage` and mapped server `reactions`.
- `data/src/test/kotlin/com/pik/data/chat/DefaultE2eeCipherTest.kt`: Passed fake `UserSessionDao` and asserted peer `"u2"` selected from `listOf("u1", "u2")`.
- `feature/chat/src/main/kotlin/com/pik/feature/chat/ChatViewModel.kt` & `ChatThreadScreen.kt` & `ChatViewModelTest.kt`: Wired server-backed reactions, Delete button, on-device decrypted search filter, and surfaced reaction/delete errors.
- `feature/feed/src/main/kotlin/com/pik/feature/feed/HomeFeedScreen.kt`: Removed hardcoded sample `stories`/`posts` defaults (`"Aarav"`, `"Meera"`), rendered honest empty states.
- `feature/recommendations/src/main/kotlin/com/pik/feature/recommendations/ExploreViewModel.kt` & `ExploreScreen.kt`: Added `dismissError()` + `Retry` button.
- `feature/support/src/main/kotlin/com/pik/feature/support/HelpSupportScreen.kt`: Added `Retry` button on error state.
- `feature/settings/build.gradle.kts` & `SettingsScreen.kt`: Added `:core:notifications` dependency and wired `OemBatteryExemptionHelper` (`NG-04`).
- `backend/api/src/connection.mjs`: Added `createConnectionStore` + `onPersist` persistence for mutual rank proposals.
- `backend/api/src/realtime.mjs`: Added 1,000-event ring buffer cap + `limit`/`hasMore` bounds.
- `backend/api/src/media.mjs`: Fixed signed URL query format (`?mediaId=...`), added atomic quota reservation before `await`, checked uploaded byte quota, scoped `handleCleanupOrphans` to owner or verified staff.
- `backend/api/src/finance.mjs`: Added participant IDOR checks to `handleListExpenses` and `handleConfirmSettlement`.
- `backend/api/src/social.mjs`: Added pagination `limit`/`offset`/`hasMore` bounds on feed, stories, and group posts.
- `backend/api/src/middleware.mjs`: Added async `rateLimiter.allow(...)` support in `withZeroTrustGuard`.
- `backend/api/src/experiences.mjs`: Added `handleComputeCelebrationOverlap` (`MOD-0008`, ignores `personalBelief`).
- `backend/api/src/pg_repositories.mjs`: Fixed DDL column mismatches (`social_posts`, `support_tickets`, `moderation_cases`) and implemented relational save/hydrate for all remaining 7 domains (14/14).
- `backend/api/src/db.mjs`: Persisted `preKeyBundlesByUserId`, added `connection` & `realtime` snapshots, wired all 7 new relational save callbacks.
- `backend/api/src/server.mjs`: Wired `RedisRestRateLimiter`, `connectionStore`, `realtimeStore`, `POST /api/v1/celebrations/overlap`, and persistent `POST /api/v1/promises`.
- `backend/api/test/{relational_pg_repositories,security_idor_hardening,http}.test.mjs`: Added comprehensive regression tests.
- `docs/README.md`, `docs/01_PRODUCT/FEATURE_MASTER_CATALOG.md`, `docs/02_ARCHITECTURE/{DATA_AND_API_SPECIFICATION,SYSTEM_AND_ANDROID_ARCHITECTURE}.md`, `docs/03_SECURITY_AND_PRIVACY/SECURITY_E2EE_AND_PRIVACY.md`, `docs/05_GOVERNANCE_AND_DELIVERY/DECISION_LOG.md`: Fixed factual drift, updated counts, repaired 29 broken links.

## 4. Untouched External / User Items
- `gradle.properties`: Pre-existing external edit (`+ org.gradle.tooling.parallel=true`) preserved untouched.
- `.env`, `backend/api/.env`, `pik.secrets.env`, `local.properties`, `app/google-services.json`: Git-ignored local credentials untouched and never printed.
- `.pik-data/pik_store.json`: Local dev runtime JSON untouched.
