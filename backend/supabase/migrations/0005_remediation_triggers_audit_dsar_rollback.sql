-- Rollback for 0005_remediation_triggers_audit_dsar.sql
DROP POLICY IF EXISTS prekey_owner_manage ON device_prekey_bundles;
DROP TABLE IF EXISTS device_one_time_prekeys;
DROP TABLE IF EXISTS device_prekey_bundles;

ALTER TABLE financial_expenses DROP COLUMN IF EXISTS pseudonym_id;
ALTER TABLE encrypted_messages
    DROP COLUMN IF EXISTS deleted_for_all_at,
    DROP COLUMN IF EXISTS edited_at;

DROP TRIGGER IF EXISTS trg_moderation_cases_updated_at ON moderation_cases;
DROP TRIGGER IF EXISTS trg_connections_updated_at ON connections;
DROP TRIGGER IF EXISTS trg_user_profiles_updated_at ON user_profiles;
DROP TRIGGER IF EXISTS trg_users_updated_at ON users;
DROP FUNCTION IF EXISTS update_updated_at_column();
