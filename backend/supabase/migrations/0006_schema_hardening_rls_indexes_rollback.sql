-- Rollback for 0006_schema_hardening_rls_indexes.sql

DROP POLICY IF EXISTS encrypted_messages_member_insert ON encrypted_messages;
DROP POLICY IF EXISTS encrypted_messages_member_select ON encrypted_messages;
DROP FUNCTION IF EXISTS archive_old_security_audit_logs(INTEGER);
DROP TABLE IF EXISTS security_audit_logs_archive;
DROP FUNCTION IF EXISTS assign_next_message_sequence(UUID);
DROP INDEX IF EXISTS idx_outbox_events_aggregate_id;
