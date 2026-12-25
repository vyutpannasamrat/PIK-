# PIK — Complete Repository File Inventory

- **Generated**: 2026-12-23
- **Branch**: `main` (HEAD `84e29b7` + local verified working tree changes)
- **Total Files Inventoried**: **413** (`410` excluding `release-artifacts/` + `3` untracked binaries; exact filesystem enumeration updated 2026-12-25)
- **Excluded Generated/Cache Directories**: **41** (listed below)

## Classification Summary

- **ACTIVE**: 219 *(+17 new audit/integration/utilisation/development docs + `DefaultMediaUploadRepository.kt`)*
- **TEST_ONLY**: 81 *(+`cross_feature_integration.test.mjs`, `DefaultMediaUploadRepositoryTest.kt`)*
- **BUILD_INFRASTRUCTURE**: 57
- **REQUIRED_REFERENCE**: 26
- **LEGACY**: 19
- **EXTERNAL_DEPENDENCY**: 5
- **GENERATED**: 4
- **DUPLICATE**: 1
- **UNCERTAIN**: 1

## Excluded Directories (Generated Outputs, Caches & VCS Internals)
The following directories were excluded from content-level review because they are IDE/VCS/build/dependency outputs:
- `.git/`
- `.gradle/`
- `.idea/`
- `.kotlin/`
- `app/build/`
- `build/`
- `build-logic/.gradle/`
- `build-logic/convention/build/`
- `core/core-analytics/build/`
- `core/core-common/build/`
- `core/core-database/build/`
- `core/core-designsystem/build/`
- `core/core-navigation/build/`
- `core/core-network/build/`
- `core/core-notifications/build/`
- `core/core-security/build/`
- `core/core-testing/build/`
- `data/build/`
- `domain/build/`
- `feature/achievements/build/`
- `feature/authentication/build/`
- `feature/calls/build/`
- `feature/chat/build/`
- `feature/connection/build/`
- `feature/discovery/build/`
- `feature/expenses/build/`
- `feature/feed/build/`
- `feature/gifts/build/`
- `feature/intelligence/build/`
- `feature/matching/build/`
- `feature/onboarding/build/`
- `feature/profile/build/`
- `feature/promises/build/`
- `feature/recommendations/build/`
- `feature/safety/build/`
- `feature/selfcare/build/`
- `feature/settings/build/`
- `feature/social/build/`
- `feature/stories/build/`
- `feature/support/build/`
- `feature/verification/build/`

## Full File-by-File Inventory (393 Files)

| Relative Path | Type | Size | Owning Module | Category | Ref Count | Git | Classification | Primary Purpose / Conclusion |
|---|---|---:|---|---|---:|---|---|---|
| `.env` | `.env` | 1297 B | `root` | configuration | 12 | untracked | **EXTERNAL_DEPENDENCY** | Local git-ignored environment/credential file (values never inspected/logged) |
| `.env.example` | `.example` | 845 B | `root` | infrastructure | 12 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `.github/dependabot.yml` | `.yml` | 306 B | `ci-cd` | infrastructure | 1 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `.github/workflows/android-ci.yml` | `.yml` | 2111 B | `ci-cd` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `.gitignore` | `.gitignore` | 291 B | `root` | infrastructure | 0 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `.pik-data/pik_store.json` | `.json` | 1318 B | `root` | generated | 2 | untracked | **GENERATED** | Runtime/build output (untracked, excluded from VCS) |
| `AGENTS.md` | `.md` | 12293 B | `root` | documentation | 22 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `app/build.gradle.kts` | `.kts` | 2381 B | `:app` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `app/google-services.json` | `.json` | 665 B | `:app` | configuration | 12 | untracked | **EXTERNAL_DEPENDENCY** | Local git-ignored environment/credential file (values never inspected/logged) |
| `app/proguard-rules.pro` | `.pro` | 835 B | `:app` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `app/src/main/AndroidManifest.xml` | `.xml` | 2555 B | `:app` | asset | 2 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `app/src/main/kotlin/com/pik/app/InAppUpdatePolicy.kt` | `.kt` | 748 B | `:app` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `app/src/main/kotlin/com/pik/app/MainActivity.kt` | `.kt` | 16262 B | `:app` | source | 10 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `app/src/main/kotlin/com/pik/app/MainViewModel.kt` | `.kt` | 2089 B | `:app` | source | 4 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `app/src/main/kotlin/com/pik/app/PikApplication.kt` | `.kt` | 986 B | `:app` | source | 3 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `app/src/main/res/drawable/ic_pik_launcher.xml` | `.xml` | 574 B | `:app` | asset | 2 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml` | `.xml` | 259 B | `:app` | asset | 1 | tracked | **DUPLICATE** | Byte-identical to ic_launcher.xml (required by Android API 26+ roundIcon manifest attribute) |
| `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml` | `.xml` | 259 B | `:app` | asset | 1 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `app/src/main/res/values/strings.xml` | `.xml` | 562 B | `:app` | asset | 0 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `app/src/main/res/values/themes.xml` | `.xml` | 390 B | `:app` | asset | 4 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `app/src/main/res/xml/data_extraction_rules.xml` | `.xml` | 536 B | `:app` | asset | 2 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `app/src/main/res/xml/file_paths.xml` | `.xml` | 180 B | `:app` | asset | 2 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `app/src/main/res/xml/network_security_config.xml` | `.xml` | 254 B | `:app` | asset | 4 | tracked | **ACTIVE** | Android manifest, network security, backup rules, strings, or icon resource |
| `backend/api/.env` | `.env` | 1297 B | `backend/api` | configuration | 12 | untracked | **EXTERNAL_DEPENDENCY** | Local git-ignored environment/credential file (values never inspected/logged) |
| `backend/api/Dockerfile` | `Dockerfile` | 284 B | `backend/api` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `backend/api/package.json` | `.json` | 234 B | `backend/api` | infrastructure | 195 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `backend/api/src/admin_console_html.mjs` | `.mjs` | 2573 B | `backend/api` | source | 1 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/admin_ops.mjs` | `.mjs` | 14519 B | `backend/api` | source | 6 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/auth.mjs` | `.mjs` | 26270 B | `backend/api` | source | 57 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/chat.mjs` | `.mjs` | 11588 B | `backend/api` | source | 72 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/connection.mjs` | `.mjs` | 4777 B | `backend/api` | source | 44 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/db.mjs` | `.mjs` | 21382 B | `backend/api` | source | 0 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/discovery.mjs` | `.mjs` | 4087 B | `backend/api` | source | 71 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/dsar.mjs` | `.mjs` | 13563 B | `backend/api` | source | 23 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/eligibility.mjs` | `.mjs` | 6392 B | `backend/api` | source | 25 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/experiences.mjs` | `.mjs` | 10303 B | `backend/api` | source | 27 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/finance.mjs` | `.mjs` | 12842 B | `backend/api` | source | 27 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/matching.mjs` | `.mjs` | 7214 B | `backend/api` | source | 35 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/media.mjs` | `.mjs` | 14701 B | `backend/api` | source | 34 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/middleware.mjs` | `.mjs` | 5740 B | `backend/api` | source | 28 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/moderation.mjs` | `.mjs` | 10840 B | `backend/api` | source | 23 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/observability_resilience.mjs` | `.mjs` | 7078 B | `backend/api` | source | 10 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/outboxWorker.mjs` | `.mjs` | 1196 B | `backend/api` | source | 2 | tracked | **UNCERTAIN** | TransactionalOutboxWorker unit-tested in http.test.mjs; awaiting live PostgreSQL cron/worker deployment |
| `backend/api/src/pg_adapter.mjs` | `.mjs` | 12195 B | `backend/api` | source | 6 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/pg_repositories.mjs` | `.mjs` | 42624 B | `backend/api` | source | 12 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/platform_services.mjs` | `.mjs` | 7462 B | `backend/api` | source | 5 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/profile.mjs` | `.mjs` | 17232 B | `backend/api` | source | 43 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/promises.mjs` | `.mjs` | 906 B | `backend/api` | source | 33 | tracked | **LEGACY** | Stateless promise handler superseded on server.mjs by features.handleCreatePersistentPromise; retained for api.test.mjs |
| `backend/api/src/providers.mjs` | `.mjs` | 3252 B | `backend/api` | source | 12 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/rateLimiter.mjs` | `.mjs` | 1270 B | `backend/api` | source | 6 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/realtime.mjs` | `.mjs` | 2579 B | `backend/api` | source | 6 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/remaining_features.mjs` | `.mjs` | 8333 B | `backend/api` | source | 5 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/s3_storage.mjs` | `.mjs` | 5163 B | `backend/api` | source | 4 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/server.mjs` | `.mjs` | 34728 B | `backend/api` | source | 60 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/social.mjs` | `.mjs` | 18270 B | `backend/api` | source | 47 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/src/support.mjs` | `.mjs` | 16793 B | `backend/api` | source | 48 | tracked | **ACTIVE** | Active Node.js backend service, adapter, or HTTP server module |
| `backend/api/test/admin_ops.test.mjs` | `.mjs` | 8087 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/api.test.mjs` | `.mjs` | 10295 B | `backend/api` | test | 4 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/auth_onboarding.test.mjs` | `.mjs` | 8187 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/beta_feedback.test.mjs` | `.mjs` | 3965 B | `backend/api` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/catalogue_features.test.mjs` | `.mjs` | 5044 B | `backend/api` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/chat_safety.test.mjs` | `.mjs` | 8637 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/college_pilot.test.mjs` | `.mjs` | 8358 B | `backend/api` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/core_connection_ecosystem_e2e.test.mjs` | `.mjs` | 8395 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/db_persistence.test.mjs` | `.mjs` | 3637 B | `backend/api` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/discovery_matching.test.mjs` | `.mjs` | 6561 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/dsar_privacy.test.mjs` | `.mjs` | 9797 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/e2e_20_journeys.test.mjs` | `.mjs` | 8645 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/eligibility_experiences.test.mjs` | `.mjs` | 5873 B | `backend/api` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/experiences_finance.test.mjs` | `.mjs` | 9746 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/http.test.mjs` | `.mjs` | 8604 B | `backend/api` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/integrations_platform.test.mjs` | `.mjs` | 6833 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/minio_media_turn.test.mjs` | `.mjs` | 8815 B | `backend/api` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/postgres_integration.test.mjs` | `.mjs` | 18861 B | `backend/api` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/profile_modes.test.mjs` | `.mjs` | 8537 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/relational_pg_repositories.test.mjs` | `.mjs` | 20078 B | `backend/api` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/remaining_features.test.mjs` | `.mjs` | 4797 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/research_registry.test.mjs` | `.mjs` | 3588 B | `backend/api` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/resilience_backup_load.test.mjs` | `.mjs` | 5554 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/security_idor_hardening.test.mjs` | `.mjs` | 13494 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/social_community.test.mjs` | `.mjs` | 6463 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/social_explore_grow_e2e.test.mjs` | `.mjs` | 6795 B | `backend/api` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/api/test/support.test.mjs` | `.mjs` | 4949 B | `backend/api` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `backend/supabase/migrations/0001_p0_core_schema_rollback.sql` | `.sql` | 507 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0001_p0_core_schema.sql` | `.sql` | 4378 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0002_p1_mvp_core_rollback.sql` | `.sql` | 779 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0002_p1_mvp_core.sql` | `.sql` | 7011 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0003_p2_social_portal_finance_rollback.sql` | `.sql` | 568 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0003_p2_social_portal_finance.sql` | `.sql` | 5209 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0004_p3_intelligence_pulse_admin_rollback.sql` | `.sql` | 432 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0004_p3_intelligence_pulse_admin.sql` | `.sql` | 3094 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0005_remediation_triggers_audit_dsar_rollback.sql` | `.sql` | 716 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0005_remediation_triggers_audit_dsar.sql` | `.sql` | 2545 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0006_schema_hardening_rls_indexes_rollback.sql` | `.sql` | 440 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0006_schema_hardening_rls_indexes.sql` | `.sql` | 2517 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0007_customer_support_rollback.sql` | `.sql` | 574 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0007_customer_support.sql` | `.sql` | 8031 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0008_eligibility_levels_experiences_testing_rollback.sql` | `.sql` | 378 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0008_eligibility_levels_experiences_testing.sql` | `.sql` | 3712 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0009_security_remediation_rls_rollback.sql` | `.sql` | 442 B | `backend/supabase` | infrastructure | 0 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0009_security_remediation_rls.sql` | `.sql` | 1409 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0010_runtime_domain_tables_rollback.sql` | `.sql` | 180 B | `backend/supabase` | infrastructure | 1 | tracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0010_runtime_domain_tables.sql` | `.sql` | 759 B | `backend/supabase` | infrastructure | 2 | tracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0011_rls_security_hardening_rollback.sql` | `.sql` | 2337 B | `backend/supabase` | infrastructure | 0 | untracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0011_rls_security_hardening.sql` | `.sql` | 4865 B | `backend/supabase` | infrastructure | 4 | untracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `backend/supabase/migrations/0012_normalized_runtime_tables_rollback.sql` | `.sql` | 371 B | `backend/supabase` | infrastructure | 0 | untracked | **ACTIVE** | PostgreSQL rollback migration script |
| `backend/supabase/migrations/0012_normalized_runtime_tables.sql` | `.sql` | 5555 B | `backend/supabase` | infrastructure | 1 | untracked | **ACTIVE** | PostgreSQL forward schema/RLS migration script |
| `build-logic/convention/build.gradle.kts` | `.kts` | 1303 B | `build-logic` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `build-logic/convention/src/main/kotlin/PikAndroidApplicationConventionPlugin.kt` | `.kt` | 1116 B | `build-logic` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `build-logic/convention/src/main/kotlin/PikAndroidComposeConventionPlugin.kt` | `.kt` | 1133 B | `build-logic` | infrastructure | 1 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `build-logic/convention/src/main/kotlin/PikAndroidFeatureConventionPlugin.kt` | `.kt` | 1173 B | `build-logic` | infrastructure | 1 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `build-logic/convention/src/main/kotlin/PikAndroidHiltConventionPlugin.kt` | `.kt` | 690 B | `build-logic` | infrastructure | 1 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `build-logic/convention/src/main/kotlin/PikAndroidLibraryConventionPlugin.kt` | `.kt` | 1068 B | `build-logic` | infrastructure | 1 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `build-logic/settings.gradle.kts` | `.kts` | 276 B | `build-logic` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `build.gradle.kts` | `.kts` | 502 B | `root` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-analytics/build.gradle.kts` | `.kts` | 260 B | `:core:analytics` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-analytics/src/main/kotlin/com/pik/core/analytics/PikTelemetryTracker.kt` | `.kt` | 681 B | `:core:analytics` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-common/build.gradle.kts` | `.kts` | 225 B | `:core:common` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-database/build.gradle.kts` | `.kts` | 527 B | `:core:database` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-database/src/main/kotlin/com/pik/core/database/DatabaseModule.kt` | `.kt` | 1022 B | `:core:database` | source | 0 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `core/core-database/src/main/kotlin/com/pik/core/database/EncryptedDatabaseFactory.kt` | `.kt` | 1916 B | `:core:database` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-database/src/main/kotlin/com/pik/core/database/PikDatabase.kt` | `.kt` | 4464 B | `:core:database` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-database/src/main/kotlin/com/pik/core/database/PikDatabaseMigrations.kt` | `.kt` | 2671 B | `:core:database` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-database/src/test/kotlin/com/pik/core/database/PikDatabaseMigrationsTest.kt` | `.kt` | 522 B | `:core:database` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-designsystem/build.gradle.kts` | `.kts` | 239 B | `:core:designsystem` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-designsystem/src/main/kotlin/com/pik/core/designsystem/PikComponents.kt` | `.kt` | 4680 B | `:core:designsystem` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-designsystem/src/main/kotlin/com/pik/core/designsystem/PikMotion.kt` | `.kt` | 3005 B | `:core:designsystem` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-designsystem/src/main/kotlin/com/pik/core/designsystem/PikTheme.kt` | `.kt` | 2954 B | `:core:designsystem` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-designsystem/src/main/kotlin/com/pik/core/designsystem/PikUiState.kt` | `.kt` | 3194 B | `:core:designsystem` | source | 45 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-designsystem/src/test/kotlin/com/pik/core/designsystem/PikMotionTest.kt` | `.kt` | 1143 B | `:core:designsystem` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-navigation/build.gradle.kts` | `.kts` | 295 B | `:core:navigation` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-navigation/src/main/kotlin/com/pik/core/navigation/PikDestinations.kt` | `.kt` | 1321 B | `:core:navigation` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-network/build.gradle.kts` | `.kts` | 1547 B | `:core:network` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-network/src/main/kotlin/com/pik/core/network/ApiRequestGovernor.kt` | `.kt` | 11448 B | `:core:network` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-network/src/main/kotlin/com/pik/core/network/AuthInterceptor.kt` | `.kt` | 4826 B | `:core:network` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-network/src/main/kotlin/com/pik/core/network/NetworkEnvironmentConfig.kt` | `.kt` | 4358 B | `:core:network` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt` | `.kt` | 4735 B | `:core:network` | source | 10 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `core/core-network/src/main/kotlin/com/pik/core/network/PikApiService.kt` | `.kt` | 29638 B | `:core:network` | source | 19 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-network/src/main/kotlin/com/pik/core/network/RequestFlowController.kt` | `.kt` | 2533 B | `:core:network` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-network/src/test/kotlin/com/pik/core/network/ApiRequestGovernorTest.kt` | `.kt` | 8010 B | `:core:network` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-network/src/test/kotlin/com/pik/core/network/AuthInterceptorTest.kt` | `.kt` | 2389 B | `:core:network` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-network/src/test/kotlin/com/pik/core/network/NetworkConfigRegressionTest.kt` | `.kt` | 6307 B | `:core:network` | test | 4 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-notifications/build.gradle.kts` | `.kts` | 436 B | `:core:notifications` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-notifications/src/main/kotlin/com/pik/core/notifications/OemBatteryExemptionHelper.kt` | `.kt` | 1500 B | `:core:notifications` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-notifications/src/main/kotlin/com/pik/core/notifications/PikFirebaseMessagingService.kt` | `.kt` | 2535 B | `:core:notifications` | source | 6 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `core/core-notifications/src/main/kotlin/com/pik/core/notifications/PikNotificationChannels.kt` | `.kt` | 2179 B | `:core:notifications` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-notifications/src/main/kotlin/com/pik/core/notifications/PikPushNotificationHandler.kt` | `.kt` | 2125 B | `:core:notifications` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-notifications/src/test/kotlin/com/pik/core/notifications/OemBatteryExemptionHelperTest.kt` | `.kt` | 612 B | `:core:notifications` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-notifications/src/test/kotlin/com/pik/core/notifications/PikFirebaseMessagingServiceTest.kt` | `.kt` | 1804 B | `:core:notifications` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-security/build.gradle.kts` | `.kts` | 401 B | `:core:security` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `core/core-security/src/main/kotlin/com/pik/core/security/AttachmentAesGcmCipher.kt` | `.kt` | 2666 B | `:core:security` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/BiometricAuthPolicy.kt` | `.kt` | 1174 B | `:core:security` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/BiometricPromptAuthenticator.kt` | `.kt` | 1817 B | `:core:security` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/KeystoreCryptoManager.kt` | `.kt` | 4468 B | `:core:security` | source | 12 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/PiiLogRedactor.kt` | `.kt` | 1566 B | `:core:security` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/PlayIntegrityVerifier.kt` | `.kt` | 1835 B | `:core:security` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/SecureScreenFlag.kt` | `.kt` | 798 B | `:core:security` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/SecureTokenStore.kt` | `.kt` | 3373 B | `:core:security` | source | 12 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/main/kotlin/com/pik/core/security/SensitiveClipboardHelper.kt` | `.kt` | 1322 B | `:core:security` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `core/core-security/src/test/kotlin/com/pik/core/security/AttachmentAesGcmCipherTest.kt` | `.kt` | 880 B | `:core:security` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-security/src/test/kotlin/com/pik/core/security/BiometricAuthPolicyTest.kt` | `.kt` | 793 B | `:core:security` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-security/src/test/kotlin/com/pik/core/security/PiiLogRedactorTest.kt` | `.kt` | 722 B | `:core:security` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-security/src/test/kotlin/com/pik/core/security/SecurityHardeningTest.kt` | `.kt` | 1469 B | `:core:security` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `core/core-testing/build.gradle.kts` | `.kts` | 212 B | `:core:testing` | test | 7 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `data/build.gradle.kts` | `.kts` | 482 B | `:data` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `data/src/main/kotlin/com/pik/data/auth/DefaultAuthRepository.kt` | `.kt` | 7677 B | `:data` | source | 12 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/chat/DefaultChatRepository.kt` | `.kt` | 6668 B | `:data` | source | 8 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/chat/DefaultE2eeCipher.kt` | `.kt` | 14170 B | `:data` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/di/DataModule.kt` | `.kt` | 3840 B | `:data` | source | 0 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `data/src/main/kotlin/com/pik/data/discovery/DefaultDiscoveryRepository.kt` | `.kt` | 5230 B | `:data` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/eligibility/DefaultEligibilityRepository.kt` | `.kt` | 1001 B | `:data` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/financial/DefaultFinanceAndExperienceRepository.kt` | `.kt` | 4184 B | `:data` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/growth/DefaultGrowthRepository.kt` | `.kt` | 3829 B | `:data` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/notifications/DefaultFcmTokenRepository.kt` | `.kt` | 683 B | `:data` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/profile/DefaultProfileRepository.kt` | `.kt` | 7937 B | `:data` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/settings/DefaultSettingsAndAnalyticsRepository.kt` | `.kt` | 2904 B | `:data` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/social/DefaultSocialRepository.kt` | `.kt` | 5051 B | `:data` | source | 4 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/support/DefaultSupportRepository.kt` | `.kt` | 1387 B | `:data` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/main/kotlin/com/pik/data/system/SystemHealthRepository.kt` | `.kt` | 989 B | `:data` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `data/src/test/kotlin/com/pik/data/auth/DefaultAuthRepositoryTest.kt` | `.kt` | 2325 B | `:data` | test | 0 | untracked | **TEST_ONLY** | Automated test suite or test helper |
| `data/src/test/kotlin/com/pik/data/chat/DefaultE2eeCipherTest.kt` | `.kt` | 9512 B | `:data` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `docker-compose.yml` | `.yml` | 1709 B | `root` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `docs/01_PRODUCT/EXPERIENCES_AND_CELEBRATIONS.md` | `.md` | 3803 B | `01_PRODUCT` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/01_PRODUCT/FEATURE_MASTER_CATALOG.md` | `.md` | 6943 B | `01_PRODUCT` | documentation | 4 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/01_PRODUCT/PRODUCT_CHARTER_AND_VISION.md` | `.md` | 2791 B | `01_PRODUCT` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/02_ARCHITECTURE/CUSTOMER_SUPPORT_SYSTEM.md` | `.md` | 2098 B | `02_ARCHITECTURE` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/02_ARCHITECTURE/DATA_AND_API_SPECIFICATION.md` | `.md` | 5767 B | `02_ARCHITECTURE` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/02_ARCHITECTURE/FEATURE_ELIGIBILITY_AND_LEVELS.md` | `.md` | 1266 B | `02_ARCHITECTURE` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/02_ARCHITECTURE/SYSTEM_AND_ANDROID_ARCHITECTURE.md` | `.md` | 2779 B | `02_ARCHITECTURE` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/03_SECURITY_AND_PRIVACY/SECURITY_E2EE_AND_PRIVACY.md` | `.md` | 3275 B | `03_SECURITY_AND_PRIVACY` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/03_SECURITY_AND_PRIVACY/TRUST_SAFETY_AND_MODERATION.md` | `.md` | 1339 B | `03_SECURITY_AND_PRIVACY` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/04_ANALYTICS_AND_RESEARCH/PIK_EXHAUSTIVE_RESEARCH_PROGRAMME.md` | `.md` | 8073 B | `04_ANALYTICS_AND_RESEARCH` | documentation | 1 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/04_ANALYTICS_AND_RESEARCH/PIK_RESEARCH_TO_PRODUCT_TRACEABILITY_MATRIX.md` | `.md` | 14192 B | `04_ANALYTICS_AND_RESEARCH` | documentation | 1 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/04_ANALYTICS_AND_RESEARCH/PSYCHOLOGY_AND_SCIENTIFIC_FOUNDATION.md` | `.md` | 2085 B | `04_ANALYTICS_AND_RESEARCH` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/04_ANALYTICS_AND_RESEARCH/RELATIONSHIP_ANALYTICS_AND_MODELS.md` | `.md` | 2987 B | `04_ANALYTICS_AND_RESEARCH` | documentation | 4 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/04_ANALYTICS_AND_RESEARCH/research_source_catalogue.json` | `.json` | 80978 B | `04_ANALYTICS_AND_RESEARCH` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/04_ANALYTICS_AND_RESEARCH/RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md` | `.md` | 3742 B | `04_ANALYTICS_AND_RESEARCH` | documentation | 5 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/04_ANALYTICS_AND_RESEARCH/research_to_product_registry.json` | `.json` | 13813 B | `04_ANALYTICS_AND_RESEARCH` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/05_GOVERNANCE_AND_DELIVERY/CLEANUP_AND_REMOVAL_LOG.md` | `.md` | 2803 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/05_GOVERNANCE_AND_DELIVERY/COLLEGE_PILOT_DEPLOYMENT.md` | `.md` | 10665 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 2 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/05_GOVERNANCE_AND_DELIVERY/CURRENT_STATUS.md` | `.md` | 6480 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 4 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/05_GOVERNANCE_AND_DELIVERY/DECISION_LOG.md` | `.md` | 28252 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/05_GOVERNANCE_AND_DELIVERY/ENGINEERING_BACKLOG_AND_READINESS.md` | `.md` | 2657 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 3 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_AUTOMATED_TEST_REPORT.md` | `.md` | 1062 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_COMPLETE_FEATURE_INVENTORY.md` | `.md` | 7519 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_DEVICE_ACCEPTANCE_PREPARATION.md` | `.md` | 7418 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 2 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_DEVICE_ACCEPTANCE_REPORT.md` | `.md` | 759 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_E2E_ACCEPTANCE_REPORT.md` | `.md` | 7357 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_E2E_USER_JOURNEY_REPORT.md` | `.md` | 943 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_END_TO_END_INTEGRATION_REPORT.md` | `.md` | 1529 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_EXTERNAL_DEPENDENCY_STATUS.md` | `.md` | 1499 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_FEATURE_TRACEABILITY_MATRIX.md` | `.md` | 8538 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_FINAL_RELEASE_ACCEPTANCE_REPORT.md` | `.md` | 2188 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_IMPLEMENTATION_STATUS_REPORT.md` | `.md` | 1743 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_INTEGRATION_GAP_REPORT.md` | `.md` | 4110 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_P0_REMEDIATION_01_REPORT.md` | `.md` | 5269 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_PERFORMANCE_AND_RELIABILITY_REPORT.md` | `.md` | 1005 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_REMEDIATION_BACKLOG.md` | `.md` | 3153 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_SECURITY_AND_PRIVACY_AUDIT.md` | `.md` | 3146 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_SECURITY_AND_PRIVACY_FINAL_REPORT.md` | `.md` | 1398 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/05_GOVERNANCE_AND_DELIVERY/PIK_UI_UX_ACCEPTANCE_REPORT.md` | `.md` | 1051 B | `05_GOVERNANCE_AND_DELIVERY` | documentation | 0 | tracked | **LEGACY** | Point-in-time 2026-12-07 audit snapshot; superseded by CURRENT_STATUS.md & PROJECT_COMPLETION/* |
| `docs/PROJECT_COMPLETION/EXECUTION_HEALTH_AND_RECOVERY_LOG.md` | `.md` | 3138 B | `PROJECT_COMPLETION` | documentation | 2 | untracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/PROJECT_COMPLETION/EXECUTION_LOG.md` | `.md` | 7112 B | `PROJECT_COMPLETION` | documentation | 1 | untracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/PROJECT_COMPLETION/MASTER_REQUIREMENT_TRACEABILITY.md` | `.md` | 16402 B | `PROJECT_COMPLETION` | documentation | 2 | untracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `docs/README.md` | `.md` | 5721 B | `README.md` | documentation | 0 | tracked | **REQUIRED_REFERENCE** | Canonical engineering spec, ADR, research catalogue, or audit register |
| `domain/build.gradle.kts` | `.kts` | 290 B | `:domain` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `domain/src/main/kotlin/com/pik/domain/auth/AuthModels.kt` | `.kt` | 2478 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/chat/ChatModels.kt` | `.kt` | 2357 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/commitments/CommitmentsModels.kt` | `.kt` | 683 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/connection/ConnectionModels.kt` | `.kt` | 1618 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/discovery/DiscoveryModels.kt` | `.kt` | 2046 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/eligibility/EligibilityModels.kt` | `.kt` | 1668 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/eligibility/FeatureEligibilityEvaluator.kt` | `.kt` | 2230 B | `:domain` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/financial/FinancialModels.kt` | `.kt` | 2369 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/growth/GrowthModels.kt` | `.kt` | 1640 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/intelligence/IntelligencePulseModels.kt` | `.kt` | 852 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/profile/ProfileVerificationModels.kt` | `.kt` | 3066 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/questionnaire/QuestionnaireModels.kt` | `.kt` | 806 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/safety/SafetyModels.kt` | `.kt` | 1136 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/settings/SettingsAndAnalyticsModels.kt` | `.kt` | 1096 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/social/SocialModels.kt` | `.kt` | 2158 B | `:domain` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/main/kotlin/com/pik/domain/support/SupportModels.kt` | `.kt` | 519 B | `:domain` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `domain/src/test/kotlin/com/pik/domain/eligibility/FeatureEligibilityEvaluatorTest.kt` | `.kt` | 2263 B | `:domain` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/achievements/build.gradle.kts` | `.kts` | 106 B | `:feature:achievements` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/achievements/src/main/kotlin/com/pik/feature/achievements/AchievementsScreen.kt` | `.kt` | 2559 B | `:feature:achievements` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/achievements/src/main/kotlin/com/pik/feature/achievements/AchievementsViewModel.kt` | `.kt` | 1232 B | `:feature:achievements` | source | 3 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/achievements/src/main/kotlin/com/pik/feature/achievements/MilestoneAchievementEvaluator.kt` | `.kt` | 679 B | `:feature:achievements` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/achievements/src/test/kotlin/com/pik/feature/achievements/MilestoneAchievementEvaluatorTest.kt` | `.kt` | 481 B | `:feature:achievements` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/authentication/build.gradle.kts` | `.kts` | 108 B | `:feature:authentication` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/authentication/src/main/kotlin/com/pik/feature/authentication/AuthScreen.kt` | `.kt` | 12368 B | `:feature:authentication` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/authentication/src/main/kotlin/com/pik/feature/authentication/AuthViewModel.kt` | `.kt` | 10227 B | `:feature:authentication` | source | 9 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/authentication/src/test/kotlin/com/pik/feature/authentication/AuthViewModelTest.kt` | `.kt` | 4329 B | `:feature:authentication` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/calls/build.gradle.kts` | `.kts` | 99 B | `:feature:calls` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/calls/src/main/kotlin/com/pik/feature/calls/CallsScreen.kt` | `.kt` | 3094 B | `:feature:calls` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/calls/src/main/kotlin/com/pik/feature/calls/CallsViewModel.kt` | `.kt` | 2502 B | `:feature:calls` | source | 4 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/calls/src/main/kotlin/com/pik/feature/calls/WebRtcCallSignalling.kt` | `.kt` | 1036 B | `:feature:calls` | source | 4 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/calls/src/test/kotlin/com/pik/feature/calls/CallsViewModelTest.kt` | `.kt` | 1717 B | `:feature:calls` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/chat/build.gradle.kts` | `.kts` | 252 B | `:feature:chat` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/AttachmentUploadWorker.kt` | `.kt` | 3723 B | `:feature:chat` | source | 4 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/ChatAttachmentViewModel.kt` | `.kt` | 4903 B | `:feature:chat` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/ChatContracts.kt` | `.kt` | 1506 B | `:feature:chat` | source | 0 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/ChatMessageStateMachine.kt` | `.kt` | 1879 B | `:feature:chat` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/ChatThreadScreen.kt` | `.kt` | 11570 B | `:feature:chat` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/ChatViewModel.kt` | `.kt` | 5565 B | `:feature:chat` | source | 8 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/ComposerAttachmentSavedState.kt` | `.kt` | 1263 B | `:feature:chat` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/DefaultE2eeCipherProvider.kt` | `.kt` | 746 B | `:feature:chat` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/ExifMetadataStripper.kt` | `.kt` | 1755 B | `:feature:chat` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/InboxScreen.kt` | `.kt` | 6170 B | `:feature:chat` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/MultiImageAttachmentPipeline.kt` | `.kt` | 3519 B | `:feature:chat` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/main/kotlin/com/pik/feature/chat/PersistableUriHelper.kt` | `.kt` | 606 B | `:feature:chat` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/chat/src/test/kotlin/com/pik/feature/chat/ChatAttachmentViewModelTest.kt` | `.kt` | 2119 B | `:feature:chat` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/chat/src/test/kotlin/com/pik/feature/chat/ChatMessageStateMachineTest.kt` | `.kt` | 1624 B | `:feature:chat` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/chat/src/test/kotlin/com/pik/feature/chat/ChatViewModelTest.kt` | `.kt` | 4262 B | `:feature:chat` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/chat/src/test/kotlin/com/pik/feature/chat/ComposerAttachmentSavedStateTest.kt` | `.kt` | 610 B | `:feature:chat` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/chat/src/test/kotlin/com/pik/feature/chat/DefaultE2eeCipherProviderTest.kt` | `.kt` | 1073 B | `:feature:chat` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/chat/src/test/kotlin/com/pik/feature/chat/MultiImageAttachmentPipelineTest.kt` | `.kt` | 1338 B | `:feature:chat` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/connection/build.gradle.kts` | `.kts` | 104 B | `:feature:connection` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/connection/src/main/kotlin/com/pik/feature/connection/ConnectionPortalScreen.kt` | `.kt` | 4518 B | `:feature:connection` | source | 11 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/connection/src/main/kotlin/com/pik/feature/connection/ConnectionPortalViewModel.kt` | `.kt` | 3093 B | `:feature:connection` | source | 3 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/connection/src/main/kotlin/com/pik/feature/connection/ConnectionRankStateMachine.kt` | `.kt` | 1293 B | `:feature:connection` | source | 4 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/connection/src/test/kotlin/com/pik/feature/connection/ConnectionRankStateMachineTest.kt` | `.kt` | 1305 B | `:feature:connection` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/discovery/build.gradle.kts` | `.kts` | 103 B | `:feature:discovery` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/discovery/src/main/kotlin/com/pik/feature/discovery/DiscoverScreen.kt` | `.kt` | 7892 B | `:feature:discovery` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/discovery/src/main/kotlin/com/pik/feature/discovery/DiscoverViewModel.kt` | `.kt` | 5923 B | `:feature:discovery` | source | 7 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/discovery/src/main/kotlin/com/pik/feature/discovery/DiscoveryPolicyFilter.kt` | `.kt` | 1606 B | `:feature:discovery` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/discovery/src/test/kotlin/com/pik/feature/discovery/DiscoverViewModelTest.kt` | `.kt` | 2399 B | `:feature:discovery` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/discovery/src/test/kotlin/com/pik/feature/discovery/DiscoveryPolicyFilterTest.kt` | `.kt` | 1271 B | `:feature:discovery` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/expenses/build.gradle.kts` | `.kts` | 102 B | `:feature:expenses` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/expenses/src/main/kotlin/com/pik/feature/expenses/DuoWalletScreen.kt` | `.kt` | 5686 B | `:feature:expenses` | source | 10 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/expenses/src/main/kotlin/com/pik/feature/expenses/DuoWalletViewModel.kt` | `.kt` | 2918 B | `:feature:expenses` | source | 9 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/expenses/src/main/kotlin/com/pik/feature/expenses/FinancialLedgerEngine.kt` | `.kt` | 2636 B | `:feature:expenses` | source | 8 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/expenses/src/test/kotlin/com/pik/feature/expenses/DuoWalletViewModelTest.kt` | `.kt` | 2018 B | `:feature:expenses` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/expenses/src/test/kotlin/com/pik/feature/expenses/FinancialLedgerEngineTest.kt` | `.kt` | 1567 B | `:feature:expenses` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/feed/build.gradle.kts` | `.kts` | 98 B | `:feature:feed` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/feed/src/main/kotlin/com/pik/feature/feed/FeedViewModel.kt` | `.kt` | 3140 B | `:feature:feed` | source | 7 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/feed/src/main/kotlin/com/pik/feature/feed/HomeFeedScreen.kt` | `.kt` | 7695 B | `:feature:feed` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/feed/src/test/kotlin/com/pik/feature/feed/FeedViewModelTest.kt` | `.kt` | 2042 B | `:feature:feed` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/gifts/build.gradle.kts` | `.kts` | 99 B | `:feature:gifts` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/gifts/src/main/kotlin/com/pik/feature/gifts/GiftMemoryPolicy.kt` | `.kt` | 823 B | `:feature:gifts` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/gifts/src/main/kotlin/com/pik/feature/gifts/GiftsScreen.kt` | `.kt` | 3534 B | `:feature:gifts` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/gifts/src/main/kotlin/com/pik/feature/gifts/GiftsViewModel.kt` | `.kt` | 2034 B | `:feature:gifts` | source | 6 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/gifts/src/test/kotlin/com/pik/feature/gifts/GiftMemoryPolicyTest.kt` | `.kt` | 332 B | `:feature:gifts` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/gifts/src/test/kotlin/com/pik/feature/gifts/GiftsViewModelTest.kt` | `.kt` | 1749 B | `:feature:gifts` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/intelligence/build.gradle.kts` | `.kts` | 106 B | `:feature:intelligence` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/intelligence/src/main/kotlin/com/pik/feature/intelligence/RelationshipAnalyticsEngine.kt` | `.kt` | 1847 B | `:feature:intelligence` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/intelligence/src/main/kotlin/com/pik/feature/intelligence/RelationshipInsightsScreen.kt` | `.kt` | 2633 B | `:feature:intelligence` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/intelligence/src/main/kotlin/com/pik/feature/intelligence/RelationshipInsightsViewModel.kt` | `.kt` | 1478 B | `:feature:intelligence` | source | 6 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/intelligence/src/test/kotlin/com/pik/feature/intelligence/RelationshipAnalyticsEngineTest.kt` | `.kt` | 1455 B | `:feature:intelligence` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/intelligence/src/test/kotlin/com/pik/feature/intelligence/RelationshipInsightsViewModelTest.kt` | `.kt` | 1703 B | `:feature:intelligence` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/matching/build.gradle.kts` | `.kts` | 102 B | `:feature:matching` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/matching/src/main/kotlin/com/pik/feature/matching/MatchingScreen.kt` | `.kt` | 3911 B | `:feature:matching` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/matching/src/main/kotlin/com/pik/feature/matching/MatchingViewModel.kt` | `.kt` | 2256 B | `:feature:matching` | source | 6 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/matching/src/main/kotlin/com/pik/feature/matching/MutualMatchEvaluator.kt` | `.kt` | 749 B | `:feature:matching` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/matching/src/test/kotlin/com/pik/feature/matching/MatchingViewModelTest.kt` | `.kt` | 2282 B | `:feature:matching` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/matching/src/test/kotlin/com/pik/feature/matching/MutualMatchEvaluatorTest.kt` | `.kt` | 944 B | `:feature:matching` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/onboarding/build.gradle.kts` | `.kts` | 104 B | `:feature:onboarding` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/onboarding/src/main/kotlin/com/pik/feature/onboarding/OnboardingScreen.kt` | `.kt` | 5437 B | `:feature:onboarding` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/onboarding/src/main/kotlin/com/pik/feature/onboarding/OnboardingViewModel.kt` | `.kt` | 2992 B | `:feature:onboarding` | source | 4 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/onboarding/src/test/kotlin/com/pik/feature/onboarding/OnboardingViewModelTest.kt` | `.kt` | 1644 B | `:feature:onboarding` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/profile/build.gradle.kts` | `.kts` | 101 B | `:feature:profile` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/profile/src/main/kotlin/com/pik/feature/profile/AdaptiveQuestionnaireEngine.kt` | `.kt` | 1808 B | `:feature:profile` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/profile/src/main/kotlin/com/pik/feature/profile/ProfileEditorScreen.kt` | `.kt` | 10122 B | `:feature:profile` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/profile/src/main/kotlin/com/pik/feature/profile/ProfileViewModel.kt` | `.kt` | 6676 B | `:feature:profile` | source | 6 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/profile/src/main/kotlin/com/pik/feature/profile/YouDashboardScreen.kt` | `.kt` | 6157 B | `:feature:profile` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/profile/src/test/kotlin/com/pik/feature/profile/AdaptiveQuestionnaireEngineTest.kt` | `.kt` | 1061 B | `:feature:profile` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/profile/src/test/kotlin/com/pik/feature/profile/ProfileViewModelTest.kt` | `.kt` | 3667 B | `:feature:profile` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/promises/build.gradle.kts` | `.kts` | 102 B | `:feature:promises` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/promises/src/main/kotlin/com/pik/feature/promises/PromiseRecurrenceCalculator.kt` | `.kt` | 1037 B | `:feature:promises` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/promises/src/main/kotlin/com/pik/feature/promises/PromisesScreen.kt` | `.kt` | 4654 B | `:feature:promises` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/promises/src/main/kotlin/com/pik/feature/promises/PromisesViewModel.kt` | `.kt` | 2576 B | `:feature:promises` | source | 3 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/promises/src/test/kotlin/com/pik/feature/promises/PromiseRecurrenceCalculatorTest.kt` | `.kt` | 643 B | `:feature:promises` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/recommendations/build.gradle.kts` | `.kts` | 109 B | `:feature:recommendations` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/recommendations/src/main/kotlin/com/pik/feature/recommendations/CelebrationCulturalFilter.kt` | `.kt` | 730 B | `:feature:recommendations` | source | 6 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/recommendations/src/main/kotlin/com/pik/feature/recommendations/ExperienceEcosystemModels.kt` | `.kt` | 911 B | `:feature:recommendations` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/recommendations/src/main/kotlin/com/pik/feature/recommendations/ExploreScreen.kt` | `.kt` | 7388 B | `:feature:recommendations` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/recommendations/src/main/kotlin/com/pik/feature/recommendations/ExploreViewModel.kt` | `.kt` | 3495 B | `:feature:recommendations` | source | 5 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/recommendations/src/main/kotlin/com/pik/feature/recommendations/PikPulseRanker.kt` | `.kt` | 1432 B | `:feature:recommendations` | source | 12 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/recommendations/src/test/kotlin/com/pik/feature/recommendations/CelebrationCulturalFilterTest.kt` | `.kt` | 683 B | `:feature:recommendations` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/recommendations/src/test/kotlin/com/pik/feature/recommendations/ExploreViewModelTest.kt` | `.kt` | 2125 B | `:feature:recommendations` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/recommendations/src/test/kotlin/com/pik/feature/recommendations/PikPulseRankerTest.kt` | `.kt` | 1047 B | `:feature:recommendations` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/safety/build.gradle.kts` | `.kts` | 100 B | `:feature:safety` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/safety/src/main/kotlin/com/pik/feature/safety/ConsentCentreScreen.kt` | `.kt` | 4343 B | `:feature:safety` | source | 12 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/safety/src/main/kotlin/com/pik/feature/safety/ConsentViewModel.kt` | `.kt` | 1496 B | `:feature:safety` | source | 1 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/safety/src/main/kotlin/com/pik/feature/safety/ModerationAppealStateMachine.kt` | `.kt` | 1434 B | `:feature:safety` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/safety/src/main/kotlin/com/pik/feature/safety/SafetyConsentStateHolder.kt` | `.kt` | 1468 B | `:feature:safety` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/safety/src/main/kotlin/com/pik/feature/safety/SafetyViewModel.kt` | `.kt` | 3088 B | `:feature:safety` | source | 10 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/safety/src/test/kotlin/com/pik/feature/safety/ModerationAppealStateMachineTest.kt` | `.kt` | 896 B | `:feature:safety` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/safety/src/test/kotlin/com/pik/feature/safety/SafetyViewModelTest.kt` | `.kt` | 1755 B | `:feature:safety` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/selfcare/build.gradle.kts` | `.kts` | 102 B | `:feature:selfcare` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/selfcare/src/main/kotlin/com/pik/feature/selfcare/SelfCareScreen.kt` | `.kt` | 4086 B | `:feature:selfcare` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/selfcare/src/main/kotlin/com/pik/feature/selfcare/SelfCareViewModel.kt` | `.kt` | 1922 B | `:feature:selfcare` | source | 3 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/selfcare/src/main/kotlin/com/pik/feature/selfcare/SoloModeHabitTracker.kt` | `.kt` | 696 B | `:feature:selfcare` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/settings/build.gradle.kts` | `.kts` | 211 B | `:feature:settings` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/settings/src/main/kotlin/com/pik/feature/settings/DsarAccountLifecycleCoordinator.kt` | `.kt` | 1023 B | `:feature:settings` | source | 3 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/settings/src/main/kotlin/com/pik/feature/settings/SettingsScreen.kt` | `.kt` | 8795 B | `:feature:settings` | source | 8 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/settings/src/main/kotlin/com/pik/feature/settings/SettingsViewModel.kt` | `.kt` | 1980 B | `:feature:settings` | source | 6 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/settings/src/test/kotlin/com/pik/feature/settings/DsarAccountLifecycleCoordinatorTest.kt` | `.kt` | 659 B | `:feature:settings` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/settings/src/test/kotlin/com/pik/feature/settings/SettingsViewModelTest.kt` | `.kt` | 1663 B | `:feature:settings` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/social/build.gradle.kts` | `.kts` | 100 B | `:feature:social` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/social/src/main/kotlin/com/pik/feature/social/CommunitiesScreen.kt` | `.kt` | 4902 B | `:feature:social` | source | 7 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/social/src/main/kotlin/com/pik/feature/social/CommunitiesViewModel.kt` | `.kt` | 2813 B | `:feature:social` | source | 6 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/social/src/main/kotlin/com/pik/feature/social/SocialCirclePrivacyGuard.kt` | `.kt` | 881 B | `:feature:social` | source | 4 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/social/src/test/kotlin/com/pik/feature/social/CommunitiesViewModelTest.kt` | `.kt` | 2086 B | `:feature:social` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/social/src/test/kotlin/com/pik/feature/social/SocialCirclePrivacyGuardTest.kt` | `.kt` | 951 B | `:feature:social` | test | 0 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/stories/build.gradle.kts` | `.kts` | 101 B | `:feature:stories` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/stories/src/main/kotlin/com/pik/feature/stories/StoriesScreen.kt` | `.kt` | 3571 B | `:feature:stories` | source | 9 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/stories/src/main/kotlin/com/pik/feature/stories/StoriesViewModel.kt` | `.kt` | 2170 B | `:feature:stories` | source | 3 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/stories/src/main/kotlin/com/pik/feature/stories/StoryExpirationEvaluator.kt` | `.kt` | 342 B | `:feature:stories` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/support/build.gradle.kts` | `.kts` | 97 B | `:feature:support` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/support/src/main/kotlin/com/pik/feature/support/HelpSupportScreen.kt` | `.kt` | 9654 B | `:feature:support` | source | 15 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/support/src/main/kotlin/com/pik/feature/support/SupportModels.kt` | `.kt` | 1843 B | `:feature:support` | source | 1 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/support/src/main/kotlin/com/pik/feature/support/SupportStateMachine.kt` | `.kt` | 1943 B | `:feature:support` | source | 2 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/support/src/main/kotlin/com/pik/feature/support/SupportViewModel.kt` | `.kt` | 2183 B | `:feature:support` | source | 5 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/support/src/test/kotlin/com/pik/feature/support/SupportStateMachineTest.kt` | `.kt` | 1158 B | `:feature:support` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/support/src/test/kotlin/com/pik/feature/support/SupportViewModelTest.kt` | `.kt` | 2199 B | `:feature:support` | test | 2 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `feature/verification/build.gradle.kts` | `.kts` | 106 B | `:feature:verification` | infrastructure | 7 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `feature/verification/src/main/kotlin/com/pik/feature/verification/AgeGateEvaluator.kt` | `.kt` | 943 B | `:feature:verification` | source | 5 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/verification/src/main/kotlin/com/pik/feature/verification/VerificationScreen.kt` | `.kt` | 3806 B | `:feature:verification` | source | 10 | tracked | **ACTIVE** | Active Kotlin domain, data, security, or UI source |
| `feature/verification/src/main/kotlin/com/pik/feature/verification/VerificationViewModel.kt` | `.kt` | 3205 B | `:feature:verification` | source | 3 | tracked | **ACTIVE** | Active Android DI/UI/Worker component |
| `feature/verification/src/test/kotlin/com/pik/feature/verification/AgeGateEvaluatorTest.kt` | `.kt` | 1135 B | `:feature:verification` | test | 1 | tracked | **TEST_ONLY** | Automated test suite or test helper |
| `gradle.properties` | `.properties` | 326 B | `root` | infrastructure | 23 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `gradle/libs.versions.toml` | `.toml` | 7622 B | `root` | infrastructure | 3 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `gradle/wrapper/gradle-wrapper.jar` | `.jar` | 43583 B | `root` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `gradle/wrapper/gradle-wrapper.properties` | `.properties` | 253 B | `root` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `gradlew` | `gradlew` | 8762 B | `root` | infrastructure | 9 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `gradlew.bat` | `.bat` | 2966 B | `root` | infrastructure | 9 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `local.properties` | `.properties` | 106 B | `root` | configuration | 30 | untracked | **EXTERNAL_DEPENDENCY** | Local git-ignored environment/credential file (values never inspected/logged) |
| `pik.secrets.env` | `.env` | 2438 B | `root` | configuration | 2 | untracked | **EXTERNAL_DEPENDENCY** | Local git-ignored environment/credential file (values never inspected/logged) |
| `pik.secrets.env.example` | `.example` | 1592 B | `root` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |
| `release-artifacts/app-debug.apk` | `.apk` | 44386881 B | `root` | generated | 9 | untracked | **GENERATED** | Runtime/build output (untracked, excluded from VCS) |
| `release-artifacts/app-release-unsigned.apk` | `.apk` | 25296843 B | `root` | generated | 4 | untracked | **GENERATED** | Runtime/build output (untracked, excluded from VCS) |
| `release-artifacts/app-release.aab` | `.aab` | 16862413 B | `root` | generated | 6 | untracked | **GENERATED** | Runtime/build output (untracked, excluded from VCS) |
| `settings.gradle.kts` | `.kts` | 2248 B | `root` | infrastructure | 2 | tracked | **BUILD_INFRASTRUCTURE** | Build, dependency catalog, CI/CD, container, or config template |

## Delta Entries Added During Repository Audit, Maximum Utilisation & System Integration (2026-12-23)

| Path | Type | Purpose / Owning Area | Category | Tracking | Classification | Notes |
|---|---|---|---|---|---|---|
| `backend/api/test/cross_feature_integration.test.mjs` | `.mjs` | Cross-feature block/report/consent/notification/DSAR E2E suite | test | untracked | **TEST_ONLY** | Verifies cross-pillar invariants + restart persistence |
| `docs/PROJECT_COMPLETION/ACTUAL_SYSTEM_ARCHITECTURE.md` | `.md` | Reconstructed actual Android/backend/DB architecture | docs | untracked | **ACTIVE** | System Integration deliverable 1/8 |
| `docs/PROJECT_COMPLETION/CROSS_FEATURE_INTEGRATION_AUDIT.md` | `.md` | Cross-feature defects fixed & verified matrix | docs | untracked | **ACTIVE** | System Integration deliverable 2/8 |
| `docs/PROJECT_COMPLETION/DATABASE_AND_DATA_INTEGRITY_REPORT.md` | `.md` | SQL `0001`–`0012`, `61/61` RLS & 14/14 PG repos | docs | untracked | **ACTIVE** | System Integration deliverable 3/8 |
| `docs/PROJECT_COMPLETION/DOCUMENTATION_TRACEABILITY.md` | `.md` | Doc-to-code traceability register | docs | untracked | **ACTIVE** | File Audit deliverable |
| `docs/PROJECT_COMPLETION/DUPLICATE_AND_DEAD_CODE_REPORT.md` | `.md` | SHA-256 duplicate & dead code audit | docs | untracked | **ACTIVE** | File Audit deliverable |
| `docs/PROJECT_COMPLETION/END_TO_END_TEST_MATRIX.md` | `.md` | Multi-layer journey verification matrix | docs | untracked | **ACTIVE** | System Integration deliverable 4/8 |
| `docs/PROJECT_COMPLETION/FILE_CLEANUP_LOG.md` | `.md` | Safe cleanup disposition log | docs | untracked | **ACTIVE** | File Audit deliverable |
| `docs/PROJECT_COMPLETION/MAXIMUM_UTILISATION_REGISTER.md` | `.md` | Maximum-value utilisation tracker | docs | untracked | **ACTIVE** | Maximum Utilisation Addendum deliverable |
| `docs/PROJECT_COMPLETION/PERFORMANCE_VERIFICATION.md` | `.md` | Measured backend load metrics & Android pending hardware note | docs | untracked | **ACTIVE** | System Integration deliverable 5/8 |
| `docs/PROJECT_COMPLETION/REPOSITORY_AUDIT_EXECUTION_LOG.md` | `.md` | File audit execution log | docs | untracked | **ACTIVE** | File Audit deliverable |
| `docs/PROJECT_COMPLETION/REPOSITORY_FILE_INVENTORY.md` | `.md` | Complete repository file inventory (this file) | docs | untracked | **ACTIVE** | File Audit deliverable |
| `docs/PROJECT_COMPLETION/RESEARCH_IMPLEMENTATION_GAPS.md` | `.md` | Research `SRC-0001`–`0074` depth & gaps | docs | untracked | **ACTIVE** | File Audit deliverable |
| `docs/PROJECT_COMPLETION/RUNTIME_VERIFICATION_REPORT.md` | `.md` | Local/live environment probe results | docs | untracked | **ACTIVE** | System Integration deliverable 6/8 |
| `docs/PROJECT_COMPLETION/SECURITY_INTEGRATION_VERIFICATION.md` | `.md` | OWASP MASVS v2 evidence mapping | docs | untracked | **ACTIVE** | System Integration deliverable 7/8 |
| `docs/PROJECT_COMPLETION/SYSTEM_INTEGRATION_EXECUTION_LOG.md` | `.md` | System integration chronological log | docs | untracked | **ACTIVE** | System Integration deliverable 8/8 |
| `docs/PROJECT_COMPLETION/UNUSED_FILE_AUDIT.md` | `.md` | Unreferenced/scaffold/reserved dependency audit | docs | untracked | **ACTIVE** | File Audit deliverable |
| `data/src/main/kotlin/com/pik/data/chat/DefaultMediaUploadRepository.kt` | `.kt` | Encrypted media upload & delete repository | source | untracked | **ACTIVE** | Master Development Mission (`2026-12-25`) |
| `data/src/test/kotlin/com/pik/data/chat/DefaultMediaUploadRepositoryTest.kt` | `.kt` | Unit tests for `503` fail-closed upload & delete | test | untracked | **TEST_ONLY** | Master Development Mission (`2026-12-25`) |
| `docs/PROJECT_COMPLETION/MASTER_CODE_DEVELOPMENT_REGISTER.md` | `.md` | Complete module-by-module development register | docs | untracked | **ACTIVE** | Master Development Mission (`2026-12-25`) |
