-- Pik Prema Ishq Kadal — Security & RLS Remediation Migration (PROG-SEC-001, EXP-RLS-001)

-- 1. PROG-SEC-001: Restrict user_progression_levels to read-only for clients
DROP POLICY IF EXISTS progression_self ON user_progression_levels;
CREATE POLICY progression_self_read ON user_progression_levels
    FOR SELECT USING (auth.uid() = user_id);

-- 2. Immutable server-authoritative progression events ledger
CREATE TABLE IF NOT EXISTS progression_events (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    event_type TEXT NOT NULL,
    xp_delta INTEGER NOT NULL CHECK (xp_delta >= 0),
    idempotency_key UUID NOT NULL UNIQUE,
    source_ref TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
ALTER TABLE progression_events ENABLE ROW LEVEL SECURITY;
CREATE POLICY progression_events_self_read ON progression_events
    FOR SELECT USING (auth.uid() = user_id);

-- 3. EXP-RLS-001: Allow both connection participants to read/confirm explore_proposals
DROP POLICY IF EXISTS explore_proposer_manage ON explore_proposals;
CREATE POLICY explore_participants_access ON explore_proposals
    FOR ALL USING (
        auth.uid() = proposer_id OR EXISTS (
            SELECT 1 FROM connections c
            WHERE c.id = explore_proposals.connection_id
              AND (c.user_a = auth.uid() OR c.user_b = auth.uid())
        )
    );
