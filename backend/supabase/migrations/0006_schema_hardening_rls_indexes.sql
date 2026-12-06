-- Pik Prema Ishq Kadal — Schema Hardening, Atomic Sequences, Outbox Index & Audit Retention
-- Addresses Report 6 Schema Findings & REM-045 / REM-065

-- 1. Index on outbox_events(aggregate_id) for per-entity event queries
CREATE INDEX IF NOT EXISTS idx_outbox_events_aggregate_id
    ON outbox_events (aggregate_id);

-- 2. Atomic monotonic sequence assignment per conversation (prevents race on concurrent sends)
CREATE OR REPLACE FUNCTION assign_next_message_sequence(p_conversation_id UUID)
RETURNS BIGINT
LANGUAGE plpgsql
AS $$
DECLARE
    v_next_seq BIGINT;
BEGIN
    PERFORM 1 FROM conversations WHERE id = p_conversation_id FOR UPDATE;
    SELECT COALESCE(MAX(sequence_number), 0) + 1
      INTO v_next_seq
      FROM encrypted_messages
     WHERE conversation_id = p_conversation_id;
    RETURN v_next_seq;
END;
$$;

-- 3. Security audit logs 90-day online retention & archival helper (REM-065)
CREATE TABLE IF NOT EXISTS security_audit_logs_archive (
    LIKE security_audit_logs INCLUDING ALL,
    archived_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE OR REPLACE FUNCTION archive_old_security_audit_logs(p_retention_days INTEGER DEFAULT 90)
RETURNS INTEGER
LANGUAGE plpgsql
AS $$
DECLARE
    v_moved INTEGER := 0;
BEGIN
    WITH moved AS (
        DELETE FROM security_audit_logs
         WHERE created_at < (now() - make_interval(days => p_retention_days))
         RETURNING *
    )
    INSERT INTO security_audit_logs_archive
    SELECT *, now() FROM moved;

    GET DIAGNOSTICS v_moved = ROW_COUNT;
    RETURN v_moved;
END;
$$;

-- 4. Harden encrypted_messages RLS policy (REM-045 / SEC-14): enforce conversation membership on INSERT & SELECT
ALTER TABLE encrypted_messages ENABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS encrypted_messages_member_select ON encrypted_messages;
CREATE POLICY encrypted_messages_member_select ON encrypted_messages
    FOR SELECT
    USING (
        EXISTS (
            SELECT 1 FROM conversation_members cm
             WHERE cm.conversation_id = encrypted_messages.conversation_id
               AND cm.user_id = auth.uid()
        )
    );

DROP POLICY IF EXISTS encrypted_messages_member_insert ON encrypted_messages;
CREATE POLICY encrypted_messages_member_insert ON encrypted_messages
    FOR INSERT
    WITH CHECK (
        sender_id = auth.uid()
        AND EXISTS (
            SELECT 1 FROM conversation_members cm
             WHERE cm.conversation_id = encrypted_messages.conversation_id
               AND cm.user_id = auth.uid()
        )
    );
