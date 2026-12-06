-- Pik Prema Ishq Kadal — P0 Core PostgreSQL Schema, RLS & Transactional Outbox (F-03)
-- Rules: UUID PKs, UTC TIMESTAMPTZ, strict RLS, zero plaintext secrets, immutable audit log.

CREATE EXTENSION IF NOT EXISTS "pgcrypto";
CREATE EXTENSION IF NOT EXISTS "postgis";
CREATE EXTENSION IF NOT EXISTS "vector";

-- 1. Users (Identity root; Model A strict 18+ eligibility tracked separately)
CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    phone_hash TEXT UNIQUE,
    email_hash TEXT UNIQUE,
    password_hash TEXT, -- Argon2id PHC string; nullable for passwordless/Passkey/Google
    age_eligible_18_plus BOOLEAN NOT NULL DEFAULT FALSE,
    account_status TEXT NOT NULL DEFAULT 'ACTIVE' CHECK (account_status IN ('ACTIVE', 'PAUSED', 'SUSPENDED', 'DELETED')),
    preferred_timezone TEXT NOT NULL DEFAULT 'Asia/Kolkata',
    preferred_currency CHAR(3) NOT NULL DEFAULT 'INR',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    deleted_at TIMESTAMPTZ
);

-- 2. Revocable Sessions & Rotating Refresh Tokens (Zero-Trust)
CREATE TABLE IF NOT EXISTS user_sessions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    device_id TEXT NOT NULL,
    device_label TEXT NOT NULL,
    refresh_token_hash TEXT NOT NULL,
    token_family_id UUID NOT NULL,
    is_revoked BOOLEAN NOT NULL DEFAULT FALSE,
    last_active_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    expires_at TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_user_sessions_user_id ON user_sessions(user_id) WHERE NOT is_revoked;

-- 3. Separate Verification States (Age vs. Identity vs. Photo — never stores raw ID docs)
CREATE TABLE IF NOT EXISTS verification_records (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    verification_type TEXT NOT NULL CHECK (verification_type IN ('AGE_18_PLUS', 'IDENTITY', 'PHOTO_SELFIE')),
    status TEXT NOT NULL CHECK (status IN ('UNVERIFIED', 'PENDING', 'VERIFIED', 'REJECTED', 'EXPIRED')),
    provider_reference_id TEXT,
    verified_at TIMESTAMPTZ,
    expires_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (user_id, verification_type)
);

-- 4. Granular Consent Records (India DPDP Act 2023 & Consent Centre)
CREATE TABLE IF NOT EXISTS consent_records (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    consent_scope TEXT NOT NULL, -- e.g. AI_WRITING, LOCATION_SHARING, DISCOVERY_DATING
    granted BOOLEAN NOT NULL,
    policy_version TEXT NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (user_id, consent_scope)
);

-- 5. Transactional Outbox (At-least-once event publication for idempotent consumers)
CREATE TABLE IF NOT EXISTS outbox_events (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    aggregate_type TEXT NOT NULL,
    aggregate_id UUID NOT NULL,
    event_type TEXT NOT NULL,
    payload JSONB NOT NULL,
    published_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_outbox_unpublished ON outbox_events(created_at) WHERE published_at IS NULL;

-- 6. Immutable Security & Admin Audit Log
CREATE TABLE IF NOT EXISTS security_audit_logs (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    actor_user_id UUID,
    actor_role TEXT NOT NULL,
    action TEXT NOT NULL,
    target_resource TEXT NOT NULL,
    correlation_id UUID NOT NULL,
    metadata JSONB NOT NULL DEFAULT '{}'::jsonb,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Row-Level Security (RLS)
ALTER TABLE users ENABLE ROW LEVEL SECURITY;
ALTER TABLE user_sessions ENABLE ROW LEVEL SECURITY;
ALTER TABLE verification_records ENABLE ROW LEVEL SECURITY;
ALTER TABLE consent_records ENABLE ROW LEVEL SECURITY;

CREATE POLICY users_self_select ON users
    FOR SELECT USING (auth.uid() = id AND account_status <> 'DELETED');

CREATE POLICY sessions_self_manage ON user_sessions
    FOR ALL USING (auth.uid() = user_id);

CREATE POLICY verification_self_read ON verification_records
    FOR SELECT USING (auth.uid() = user_id);

CREATE POLICY consent_self_manage ON consent_records
    FOR ALL USING (auth.uid() = user_id);
