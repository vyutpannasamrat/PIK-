-- Pik Prema Ishq Kadal — Feature Eligibility, User Levels, Entitlements, Experiences & Celebrations (F-29 / F-18 / F-19 / ADR-040)

CREATE TABLE IF NOT EXISTS user_progression_levels (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    current_level INTEGER NOT NULL DEFAULT 1 CHECK (current_level >= 1),
    experience_points INTEGER NOT NULL DEFAULT 0 CHECK (experience_points >= 0),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS user_entitlements (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    tier TEXT NOT NULL DEFAULT 'FREE' CHECK (tier IN ('FREE', 'PIK_PLUS')),
    play_purchase_token_hash TEXT,
    expires_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS feature_eligibility_rules (
    feature_key TEXT PRIMARY KEY,
    allowed_modes TEXT[] NOT NULL DEFAULT ARRAY['FRIENDS', 'DATING', 'CASUAL'],
    requires_couple BOOLEAN NOT NULL DEFAULT FALSE,
    min_level INTEGER NOT NULL DEFAULT 1 CHECK (min_level >= 1),
    required_tier TEXT NOT NULL DEFAULT 'FREE' CHECK (required_tier IN ('FREE', 'PIK_PLUS')),
    required_consent_scope TEXT,
    enabled_regions TEXT[] NOT NULL DEFAULT ARRAY['IN'],
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS internal_test_overrides (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tester_user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    feature_key TEXT NOT NULL REFERENCES feature_eligibility_rules(feature_key) ON DELETE CASCADE,
    override_tier TEXT CHECK (override_tier IN ('FREE', 'PIK_PLUS')),
    override_min_level INTEGER CHECK (override_min_level >= 1),
    granted_by_admin_id UUID NOT NULL REFERENCES users(id),
    reason TEXT NOT NULL,
    expires_at TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS experience_sessions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    experience_type TEXT NOT NULL CHECK (experience_type IN (
        'PARALLEL_UNIVERSE', 'MYSTERY_MISSIONS', 'TIME_CAPSULE', 'DATE_ROULETTE',
        'HUMAN_BINGO', 'DREAM_BOARD', 'PERSONALITY_ARCADE', 'CITY_SECRETS',
        'AR_CALENDAR', 'HUMAN_MUSEUM'
    )),
    creator_user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    partner_user_id UUID REFERENCES users(id) ON DELETE SET NULL,
    mutual_consent_confirmed BOOLEAN NOT NULL DEFAULT FALSE,
    unlock_at TIMESTAMPTZ,
    payload JSONB NOT NULL DEFAULT '{}'::jsonb,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS celebration_profiles (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    personal_belief TEXT, -- Strictly private/optional; never used for secret ranking
    cultural_connections TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[],
    celebration_preferences TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[],
    excluded_elements TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[],
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

ALTER TABLE user_progression_levels ENABLE ROW LEVEL SECURITY;
ALTER TABLE user_entitlements ENABLE ROW LEVEL SECURITY;
ALTER TABLE experience_sessions ENABLE ROW LEVEL SECURITY;
ALTER TABLE celebration_profiles ENABLE ROW LEVEL SECURITY;

CREATE POLICY progression_self ON user_progression_levels FOR ALL USING (auth.uid() = user_id);
CREATE POLICY entitlements_self ON user_entitlements FOR SELECT USING (auth.uid() = user_id);
CREATE POLICY experiences_participant ON experience_sessions
    FOR ALL USING (auth.uid() = creator_user_id OR auth.uid() = partner_user_id);
CREATE POLICY celebration_profile_self ON celebration_profiles FOR ALL USING (auth.uid() = user_id);
