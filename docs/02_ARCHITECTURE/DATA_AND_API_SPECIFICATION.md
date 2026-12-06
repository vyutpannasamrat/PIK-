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

## 3. REST API & Realtime Contracts (`/api/v1/*`)
- **Zero-Trust Guard (`middleware.mjs`)**: Verifies Supabase HS256 JWT (`verifySupabaseHs256Jwt`), attaches `X-Correlation-Id`, enforces rate limiting (`SlidingWindowRateLimiter` / `RedisRestRateLimiter`), and checks server-side authorization.
- **Implemented Node HTTP Routes (`server.mjs`)**:
  - `GET /api/v1/health`
  - `POST /api/v1/discovery` (18+ gate, `DISCOVERY_DATING` consent gate, mode isolation, block exclusion)
  - `POST /api/v1/chat/messages` (rejects `plaintextBody`, enforces blocks, first-message anti-spam cap, idempotency)
  - `POST /api/v1/finance/breakup-settlement` (exact decimal math, excludes gifts & unconfirmed expenses)
  - `POST /api/v1/moderation/decisions` (requires human review for suspension)
  - `POST /api/v1/connections/rank` (mutual confirmation + pauses discovery on exclusive partner)
  - `DELETE /api/v1/privacy/dsar/delete` (Tombstone + per-entry ledger `pseudonym_id` + `pulseUserFeaturesPurged`)
  - `POST /api/v1/promises` (`Asia/Kolkata` timezone + recurrence rules)
  - `/api/v1/support/*` & `/api/v1/admin/support/*` (`F-28`)
  - `POST /api/v1/eligibility/evaluate` (`F-29`) & `POST /api/v1/experiences` (`F-19`)
- **Event Catalog**: `MATCH_CREATED`, `EXPENSE_CREATED`, `CONNECTION_RANK_REQUESTED/CONFIRMED/TERMINATED`, `USER_BLOCKED/DELETED`, `MESSAGE_SENT/DELIVERED/READ`, `SUPPORT_TICKET_*` via `TransactionalOutboxWorker`.
