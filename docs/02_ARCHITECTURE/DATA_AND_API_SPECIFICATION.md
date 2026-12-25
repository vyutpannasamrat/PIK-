# Pik Data Model, SQL Migrations & API Contracts

## 1. Database Engineering Rules
- **PostgreSQL + PostGIS + pgvector** (Supabase managed backend).
- UUID primary keys, foreign/unique/check constraints, optimistic concurrency, explicit rollback scripts, RLS on all sensitive tables, UTC `TIMESTAMPTZ` (preserving user timezone separately), exact `NUMERIC(12,2)` for money, binary media in Object Storage only, and **Transactional Outbox** (`outbox_events`) with idempotent consumers.

## 2. Migration Inventory (`backend/supabase/migrations/`)
- `0001_p0_core_schema.sql`: `users`, `user_sessions` (`token_family_id`), `verification_records`, `consent_records`, `security_audit_logs`, `outbox_events`.
- `0002_p1_mvp_core.sql`: `user_profiles`, `questionnaire_questions/answers`, `profile_metrics`, `discovery_interests`, `mutual_matches`, `conversations`, `conversation_members`, `encrypted_messages` (ciphertext-only), `user_blocks`, `safety_reports`.
- `0003_p2_social_portal_finance.sql`: `social_posts`, `stories`, `connections`, `connection_rank_proposals`, `financial_expenses`, `financial_expense_shares`, `gift_records`, `breakup_settlements`, `promises`.
- `0004_p3_intelligence_pulse_admin.sql`: `pulse_user_features`, `recommendation_impressions`, `explore_proposals`, `moderation_cases`.
- `0005_remediation_triggers_audit_dsar.sql`: `updated_at` triggers, `edited_at`/`deleted_for_all_at`, `financial_expenses.pseudonym_id`, `device_prekey_bundles`, `device_one_time_prekeys`.
- `0006_schema_hardening_rls_indexes.sql`: `idx_outbox_events_aggregate_id`, `assign_next_message_sequence(UUID)` (`SELECT ... FOR UPDATE`), `archive_old_security_audit_logs(90d)`, `encrypted_messages` membership RLS.
- `0007_customer_support.sql`: 11 Customer Support entities (`support_categories` seeded with 15 categories, `support_roles`, `support_staff`, `support_tickets`, `support_messages`, `support_attachments`, `support_assignments`, `support_status_history`, `support_internal_notes`, `support_audit_events`, `help_articles` with `tsvector` GIN index) + RLS.
- `0008_eligibility_levels_experiences_testing.sql`: `user_progression_levels`, `user_entitlements`, `feature_eligibility_rules`, `internal_test_overrides`, `experience_sessions`, `celebration_profiles`.
- `0009_security_remediation_rls.sql`: `progression_events` + RLS hardening.
- `0010_runtime_domain_tables.sql`: `pik_domain_records` (versioned optimistic concurrency) & `pik_schema_migrations`.
- `0011_rls_security_hardening.sql`: Enables `ROW LEVEL SECURITY` on all 24 previously unprotected public-schema tables (`0001`–`0010`).
- `0012_normalized_runtime_tables.sql`: Adds `media_objects`, `dsar_requests`, `push_devices`, `user_locations`, `user_settings`, `selfcare_habits`, `user_achievements`, and `admin_chained_audit_logs` — all RLS-enabled (`100%` of `CREATE TABLE` statements across `0001`–`0012` covered by automated migration RLS test).

## 3. REST API & Realtime Contracts (`/api/v1/*`)
- **Zero-Trust Guard (`middleware.mjs`)**: Verifies Supabase HS256 JWT (`verifySupabaseHs256Jwt`), attaches `X-Correlation-Id`, enforces async/sync rate limiting (`RedisRestRateLimiter` when `REDIS_REST_URL`/`REDIS_REST_TOKEN` are set, else `SlidingWindowRateLimiter`), deduplicates mutations via `IdempotencyStore` (`Idempotency-Key` header), and checks server-side authorization.
- **Persistence (`db.mjs` + `pg_repositories.mjs`)**: Relational PostgreSQL save/hydrate covers **all 14 domains** (`auth`, `profile`, `matching`, `chat`, `social`, `safety`, `finance`, `support`, `experiences`, `features`, `media`, `platform`, `admin`, `dsar`) alongside `connections` rank proposals and `realtime` events snapshots.
- **Key Route Groups in `server.mjs` (full catalog in `server.mjs` lines 259–465)**:
  - Health/Ops: `GET /api/v1/health`, `GET /api/v1/metrics` (JWT-guarded in prod), `GET /admin`
  - Auth/Consent/Onboarding: `POST /api/v1/auth/{register,login,otp/request,otp/verify,refresh,recovery/request,logout,sessions/revoke,delete-account,verification/start}`, `GET /api/v1/auth/{sessions,verification/status}`, `GET/POST /api/v1/consents`, `POST /api/v1/onboarding/submit`
  - Profile/Discovery/Matching/Connections: `/api/v1/profiles/*`, `/api/v1/questionnaire/*`, `POST /api/v1/discovery`, `/api/v1/matches/*`, `POST /api/v1/connections/rank` (server-authoritative two-party mutual confirmation)
  - Chat/E2EE/Realtime/Calls: `/api/v1/chat/{conversations,messages,messages/status,messages/edit,messages/react,messages/delete}`, `GET/POST /api/v1/keys/prekeys`, `/api/v1/realtime/{events,poll}`, `GET /api/v1/calls/config`
  - Social/Media/Search: `/api/v1/social/{posts,feed,stories,groups,saved,follow}*`, `/api/v1/media/{upload-url,blob,complete,signed-url,delete,cleanup-orphans}`, `GET /api/v1/search`
  - Finance/Experiences/Celebrations/Grow: `/api/v1/finance/{expenses,expenses/dispute,settlements/confirm,export,breakup-settlement}` (participant IDOR enforced + exact minor-unit math), `/api/v1/experiences/*`, `/api/v1/celebrations`, `POST /api/v1/celebrations/overlap` (`MOD-0008`, ignores `personalBelief`), `/api/v1/gifts`, `/api/v1/promises*` (`POST /api/v1/promises` wired to persistent store), `/api/v1/selfcare*`, `/api/v1/settings`, `/api/v1/analytics/insights`
  - Safety/Moderation/Admin/Support/DSAR/Eligibility: `/api/v1/safety/*`, `/api/v1/moderation/decisions`, `/api/v1/admin/*`, `/api/v1/support/*`, `/api/v1/privacy/dsar/*`, `/api/v1/notifications/devices*`, `/api/v1/subscriptions/*`, `/api/v1/location`, `/api/v1/eligibility/evaluate`
- **Event Catalog**: `MATCH_CREATED`, `EXPENSE_CREATED`, `CONNECTION_RANK_REQUESTED/CONFIRMED/TERMINATED`, `USER_BLOCKED/DELETED`, `MESSAGE_SENT/DELIVERED/READ`, `SUPPORT_TICKET_*` via `TransactionalOutboxWorker`.
