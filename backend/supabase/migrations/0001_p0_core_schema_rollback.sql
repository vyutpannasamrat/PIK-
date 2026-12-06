-- Rollback for 0001_p0_core_schema.sql
DROP POLICY IF EXISTS consent_self_manage ON consent_records;
DROP POLICY IF EXISTS verification_self_read ON verification_records;
DROP POLICY IF EXISTS sessions_self_manage ON user_sessions;
DROP POLICY IF EXISTS users_self_select ON users;

DROP TABLE IF EXISTS security_audit_logs;
DROP TABLE IF EXISTS outbox_events;
DROP TABLE IF EXISTS consent_records;
DROP TABLE IF EXISTS verification_records;
DROP TABLE IF EXISTS user_sessions;
DROP TABLE IF EXISTS users;
