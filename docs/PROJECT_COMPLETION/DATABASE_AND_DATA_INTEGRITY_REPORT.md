# PIK — Database & Data Integrity Report

- **Audit Date**: 2026-12-23
- **Migrations Directory**: `backend/supabase/migrations/` (`0001`–`0012` + 12 `_rollback.sql` files = **24 SQL files**)
- **Automated Verification**: `cd backend/api; npm test` → **65 passed, 0 failed, 1 skipped** (`Live PostgreSQL disposable database integration test` — `DATABASE_URL` unset & `pg` package not installed)

---

## 1. Schema & Row-Level Security (RLS) Coverage

Automated verification run directly against `backend/supabase/migrations/`:

```text
MIGRATIONS=12 TABLES=61 RLS=61 MISSING=NONE
```

- **Migrations `0001`–`0010`**: Core schema, MVP, social/portal/finance, intelligence/pulse/admin, triggers/audit/DSAR, hardening indexes, `F-28` customer support (10 tables), `F-29` eligibility/experiences, security remediation RLS, runtime domain tables.
- **Migration `0011_rls_security_hardening.sql`** (+ rollback): Enabled `ROW LEVEL SECURITY` on all 24 previously unprotected tables (8 participant/owner-scoped, 3 authenticated read-only reference catalogs, 13 fail-closed service-role-only internal/audit/staff/OPK/snapshot tables).
- **Migration `0012_normalized_runtime_tables.sql`** (+ rollback): Added 8 normalized runtime tables (`media_objects`, `dsar_requests`, `push_devices`, `user_locations`, `user_settings`, `selfcare_habits`, `user_achievements`, `admin_chained_audit_logs`), all with `ENABLE ROW LEVEL SECURITY` (owner-scoped or fail-closed service-role-only for `admin_chained_audit_logs`).
- **Automated Guard**: `security_idor_hardening.test.mjs` — `Every SQL migration CREATE TABLE has ENABLE ROW LEVEL SECURITY across 0001–0012` → **PASS**.

---

## 2. Relational PostgreSQL Repositories (`14/14` Domains)

Source: [pg_repositories.mjs](../../backend/api/src/pg_repositories.mjs)  
Verification: `backend/api/test/relational_pg_repositories.test.mjs` → **PASS** (`All 14 domains persist to normalized PostgreSQL tables in transactions and hydrate across cold starts` + canonical `auth.mjs` shape test).

### DDL / Field Mismatches Fixed During Integration
| File / Table | Previous Bug | Fix Applied |
|---|---|---|
| `saveAuthRelational` | Expected non-canonical auth field names (`userId`, `ageEligible18Plus`, `refreshTokenHash`, `scope`) | Accepts canonical `auth.mjs` shapes (`id ?? userId`, `ageEligible18Plus ?? verificationStatus === "VERIFIED"`, `refreshHash ?? refreshTokenHash`, `consentType ?? scope`, `sessionIdByRefreshHash`) |
| `social_posts` | Wrong column names in repository upsert | Aligned to DDL (`body_text`, `media_keys`) |
| `support_tickets` | Wrong column names in repository upsert | Aligned to DDL (`requester_user_id`, `ticket_number`, `description`, `category_id`) |
| `moderation_cases` | Wrong column names in repository upsert | Aligned to DDL (`report_id`, `assigned_moderator_id`) |
| `media_objects`, `dsar_requests`, `push_devices`, `user_locations`, `user_settings`, `selfcare_habits`, `user_achievements`, `admin_chained_audit_logs` | Snapshot-only (7/14 domains missing normalized tables) | Added `0012` tables + relational save/hydrate inside SQL transactions |

---

## 3. Data Integrity Controls Verified

| Control | Implementation | Verification |
|---|---|---|
| Transaction atomicity & rollback | `withTransaction` (`BEGIN`/`COMMIT`/`ROLLBACK`) in `db.mjs` & `pg_adapter.mjs`; PostgREST adapter refuses fake transactions | `db.test.mjs`, `postgres_integration.test.mjs` (PASS) |
| Optimistic concurrency | `VERSION_CONFLICT` mapped to HTTP `409` in `server.mjs:625` | `postgres_integration.test.mjs` (PASS) |
| Schema / SQLi validation | `INVALID_DOMAIN_RECORD_SCHEMA` mapped to HTTP `400`; parameterized `$1..$n` queries | `security_idor_hardening.test.mjs`, `postgres_integration.test.mjs` (PASS) |
| Exact decimal / minor units for money | `finance.mjs` rejects client-supplied `req.body.expenses` (`FIN-SEC-001`), exact integer/decimal math; gifts kept separate from debt | `api.test.mjs`, `eligibility_experiences.test.mjs`, `experiences_finance.test.mjs` (PASS) |
| Canonical user pairs | `canonicalPair(userA, userB)` in `pg_repositories.mjs` and `connection.mjs` | `relational_pg_repositories.test.mjs`, `security_idor_hardening.test.mjs` (PASS) |
| Idempotent writes & outbox | `Idempotency-Key` header replay + `outboxWorker.mjs` | `http.test.mjs`, `cross_feature_integration.test.mjs` (PASS) |
| Pagination bounds | `limit`/`offset`/`hasMore` on `social.mjs` feed/stories/group posts; `beforeSeq`/`limit`/`hasMore` on `chat.mjs`; `1,000`-event cap + `limit` on `realtime.mjs` | `security_idor_hardening.test.mjs`, `social_community.test.mjs` (PASS) |
| Deletion & retention cascade | DSAR deletes/anonymizes across auth sessions, profiles, social, media, finance (pseudonymised), matching (archived), rank proposals (cleared), persists across restart | `dsar_privacy.test.mjs`, `cross_feature_integration.test.mjs` (PASS) |
| Android local DB (`PikDatabase`) | Room + SQLCipher (`EncryptedDatabaseFactory`), 5 entities (`local_drafts`, `pending_attachments`, `user_sessions`, `e2ee_sessions`, `e2ee_prekeys`), explicit migrations (`PikDatabaseMigrations.kt`) | Pending `task-6205` full Android test confirmation |

---

## 4. Open Live Database Blockers

1. **Live Supabase Migration Not Applied**: Remote REST endpoint `fzujtqcnfwmhksihbwxv.supabase.co/rest/v1/` returned `200 OK` during earlier probe with **`0` exposed tables/views**. Migrations `0001`–`0012` have not been executed against the live remote database (intentionally deferred — no destructive remote schema mutations without explicit approval).
2. **`pg` Driver & `DATABASE_URL` Absent Locally**: `backend/api/package.json` has no `pg` dependency installed, and `DATABASE_URL` is unset in shell — therefore `Live PostgreSQL disposable database integration test` is honestly **SKIPPED** (1/66).
3. **Production Verification Needed Once Live DB Exists**: Re-run `0001`–`0012` up → rollback → up drill, `pg` live integration test, and Supabase PostgREST anon/authenticated cross-user RLS negative tests against real Postgres.
4. **Test Schema Alignment Note (`postgres_integration.test.mjs:334`)**: The disposable live-PG test creates an older inline `support_tickets` shape `(id, user_id, category_slug, subject, ...)` instead of applying `0007_customer_support.sql` (`requester_user_id, ticket_number, description, category_id`). When running against a real disposable Postgres 16 container, apply `0001`–`0012` rather than relying on that inline DDL snippet.
