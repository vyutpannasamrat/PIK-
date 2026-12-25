-- Pik Prema Ishq Kadal — Migration 0012: Normalized Runtime Domain Tables
-- Covers remaining domains from GAP-INT-007 (media, dsar, platform devices/locations,
-- settings, self-care habits, achievements, admin chained audit logs).
-- Every table enables ROW LEVEL SECURITY by default (fail-closed / owner-scoped).

CREATE TABLE IF NOT EXISTS media_objects (
    id UUID PRIMARY KEY,
    owner_user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    purpose TEXT NOT NULL,
    mime_type TEXT NOT NULL,
    size_bytes BIGINT NOT NULL CHECK (size_bytes > 0),
    object_key TEXT NOT NULL,
    visibility TEXT NOT NULL DEFAULT 'PRIVATE' CHECK (visibility IN ('PRIVATE', 'PUBLIC')),
    allowed_viewer_ids TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[],
    status TEXT NOT NULL DEFAULT 'PENDING_UPLOAD',
    malware_scan_status TEXT NOT NULL DEFAULT 'NOT_CONFIGURED',
    csam_scan_status TEXT NOT NULL DEFAULT 'NOT_CONFIGURED',
    created_at_ms BIGINT NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_media_objects_owner ON media_objects(owner_user_id);

CREATE TABLE IF NOT EXISTS dsar_requests (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    request_type TEXT NOT NULL,
    idempotency_key TEXT,
    status TEXT NOT NULL,
    steps_completed TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[],
    partial_failures JSONB NOT NULL DEFAULT '[]'::jsonb,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    completed_at TIMESTAMPTZ
);
CREATE INDEX IF NOT EXISTS idx_dsar_requests_user ON dsar_requests(user_id, created_at DESC);

CREATE TABLE IF NOT EXISTS push_devices (
    device_token TEXT PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    platform TEXT NOT NULL DEFAULT 'ANDROID',
    active BOOLEAN NOT NULL DEFAULT TRUE,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_push_devices_user ON push_devices(user_id);

CREATE TABLE IF NOT EXISTS user_locations (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    coarse_lat NUMERIC(6,2) NOT NULL,
    coarse_lon NUMERIC(6,2) NOT NULL,
    accuracy_km NUMERIC(6,2) NOT NULL CHECK (accuracy_km >= 1),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS user_settings (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    notification_mode TEXT NOT NULL DEFAULT 'INSTANT',
    read_receipts_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    discoverable_in_friends BOOLEAN NOT NULL DEFAULT TRUE,
    discoverable_in_dating BOOLEAN NOT NULL DEFAULT FALSE,
    discoverable_in_casual BOOLEAN NOT NULL DEFAULT FALSE,
    accessibility JSONB NOT NULL DEFAULT '{}'::jsonb,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS selfcare_habits (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title TEXT NOT NULL,
    completed_count INTEGER NOT NULL DEFAULT 1,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_selfcare_habits_user ON selfcare_habits(user_id);

CREATE TABLE IF NOT EXISTS user_achievements (
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    code TEXT NOT NULL,
    title TEXT NOT NULL,
    earned_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    PRIMARY KEY (user_id, code)
);

CREATE TABLE IF NOT EXISTS admin_chained_audit_logs (
    id UUID PRIMARY KEY,
    prev_hash TEXT NOT NULL,
    entry_hash TEXT NOT NULL UNIQUE,
    staff_id TEXT NOT NULL,
    action TEXT NOT NULL,
    target_id TEXT NOT NULL,
    metadata JSONB NOT NULL DEFAULT '{}'::jsonb,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- RLS Policies (owner-scoped for user tables; fail-closed service-role only for internal audit chain)
ALTER TABLE media_objects ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS media_objects_owner_select ON media_objects;
CREATE POLICY media_objects_owner_select ON media_objects
    FOR SELECT USING (
        auth.uid() = owner_user_id
        OR visibility = 'PUBLIC'
        OR auth.uid()::text = ANY(allowed_viewer_ids)
    );

ALTER TABLE dsar_requests ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS dsar_requests_owner_select ON dsar_requests;
CREATE POLICY dsar_requests_owner_select ON dsar_requests
    FOR SELECT USING (auth.uid() = user_id);

ALTER TABLE push_devices ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS push_devices_owner_all ON push_devices;
CREATE POLICY push_devices_owner_all ON push_devices
    FOR ALL USING (auth.uid() = user_id);

ALTER TABLE user_locations ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS user_locations_owner_all ON user_locations;
CREATE POLICY user_locations_owner_all ON user_locations
    FOR ALL USING (auth.uid() = user_id);

ALTER TABLE user_settings ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS user_settings_owner_all ON user_settings;
CREATE POLICY user_settings_owner_all ON user_settings
    FOR ALL USING (auth.uid() = user_id);

ALTER TABLE selfcare_habits ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS selfcare_habits_owner_all ON selfcare_habits;
CREATE POLICY selfcare_habits_owner_all ON selfcare_habits
    FOR ALL USING (auth.uid() = user_id);

ALTER TABLE user_achievements ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS user_achievements_owner_select ON user_achievements;
CREATE POLICY user_achievements_owner_select ON user_achievements
    FOR SELECT USING (auth.uid() = user_id);

ALTER TABLE admin_chained_audit_logs ENABLE ROW LEVEL SECURITY;
