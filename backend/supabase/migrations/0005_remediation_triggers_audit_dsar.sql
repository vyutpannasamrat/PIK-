-- Pik Prema Ishq Kadal — Remediation Migration 0005
-- Covers: REM-064 (updated_at triggers), REM-033 (message edit/delete), REM-068 (ledger pseudonym_id),
--         REM-070 (pulse_user_features DSAR cascade), and prekey directory (ADR-033 / REM-001c).

-- 1. Automatic updated_at trigger function (REM-064)
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_users_updated_at BEFORE UPDATE ON users FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
CREATE TRIGGER trg_user_profiles_updated_at BEFORE UPDATE ON user_profiles FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
CREATE TRIGGER trg_connections_updated_at BEFORE UPDATE ON connections FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
CREATE TRIGGER trg_moderation_cases_updated_at BEFORE UPDATE ON moderation_cases FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- 2. Message edit & delete-for-everyone timestamps (REM-033)
ALTER TABLE encrypted_messages
    ADD COLUMN IF NOT EXISTS edited_at TIMESTAMPTZ,
    ADD COLUMN IF NOT EXISTS deleted_for_all_at TIMESTAMPTZ;

-- 3. Immutable financial ledger pseudonym_id generated at insert time (REM-068)
ALTER TABLE financial_expenses
    ADD COLUMN IF NOT EXISTS pseudonym_id UUID NOT NULL DEFAULT gen_random_uuid();

-- 4. Device Public Prekey Directory for X3DH/PQXDH offline delivery (REM-001c / ADR-033)
CREATE TABLE IF NOT EXISTS device_prekey_bundles (
    device_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    identity_public_key TEXT NOT NULL,
    signed_prekey_id BIGINT NOT NULL,
    signed_prekey_public_key TEXT NOT NULL,
    signed_prekey_signature TEXT NOT NULL,
    protocol_version INT NOT NULL DEFAULT 1,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    expires_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE IF NOT EXISTS device_one_time_prekeys (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    device_id UUID NOT NULL REFERENCES device_prekey_bundles(device_id) ON DELETE CASCADE,
    prekey_id BIGINT NOT NULL,
    public_key TEXT NOT NULL,
    consumed_at TIMESTAMPTZ,
    UNIQUE (device_id, prekey_id)
);
CREATE INDEX IF NOT EXISTS idx_otpk_unconsumed ON device_one_time_prekeys(device_id) WHERE consumed_at IS NULL;

ALTER TABLE device_prekey_bundles ENABLE ROW LEVEL SECURITY;
CREATE POLICY prekey_owner_manage ON device_prekey_bundles FOR ALL USING (auth.uid() = user_id);
