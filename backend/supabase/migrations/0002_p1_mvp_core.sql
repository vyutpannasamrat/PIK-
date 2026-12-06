-- Pik Prema Ishq Kadal — P1 MVP Core PostgreSQL Schema & RLS (F-05, F-06, F-07, F-08, F-16 Core)
-- Rules: UUID PKs, UTC TIMESTAMPTZ, strict RLS, E2EE ciphertext-only messages, isolated Friends/Dating/Casual policies.

-- 1. User Profiles & Connection Intents (F-05, F-07)
CREATE TABLE IF NOT EXISTS user_profiles (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    username TEXT UNIQUE NOT NULL,
    display_name TEXT NOT NULL,
    bio TEXT NOT NULL DEFAULT '',
    city TEXT NOT NULL DEFAULT '',
    profession TEXT,
    languages TEXT[] NOT NULL DEFAULT ARRAY['en'],
    interests TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[],
    coarse_location GEOGRAPHY(POINT, 4326),
    friends_mode_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    dating_mode_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    casual_mode_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    profile_version INT NOT NULL DEFAULT 1,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 2. Adaptive Questionnaire Engine (F-06)
CREATE TABLE IF NOT EXISTS questionnaire_questions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    category TEXT NOT NULL, -- 18 categories + Celebrations Vibe
    prompt_text TEXT NOT NULL,
    answer_type TEXT NOT NULL CHECK (answer_type IN ('SINGLE_CHOICE', 'MULTI_CHOICE', 'SCALE', 'FREE_TEXT')),
    options_json JSONB NOT NULL DEFAULT '[]'::jsonb,
    sensitivity_level TEXT NOT NULL DEFAULT 'STANDARD' CHECK (sensitivity_level IN ('STANDARD', 'PRIVATE_ONLY')),
    is_active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS questionnaire_answers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    question_id UUID NOT NULL REFERENCES questionnaire_questions(id),
    answer_payload JSONB,
    is_skipped BOOLEAN NOT NULL DEFAULT FALSE,
    is_private BOOLEAN NOT NULL DEFAULT TRUE,
    answered_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (user_id, question_id)
);

CREATE TABLE IF NOT EXISTS profile_metrics (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    profile_completeness NUMERIC(4,3) NOT NULL DEFAULT 0.0,
    evidence_confidence NUMERIC(4,3) NOT NULL DEFAULT 0.0,
    preference_stability NUMERIC(4,3) NOT NULL DEFAULT 0.0,
    profile_freshness NUMERIC(4,3) NOT NULL DEFAULT 1.0,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 3. Discovery Interests & Mutual Matches (F-07)
CREATE TABLE IF NOT EXISTS discovery_interests (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    actor_user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    target_user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    mode TEXT NOT NULL CHECK (mode IN ('FRIENDS', 'DATING', 'CASUAL')),
    decision TEXT NOT NULL CHECK (decision IN ('LIKE', 'PASS', 'SAVE')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (actor_user_id, target_user_id, mode)
);

CREATE TABLE IF NOT EXISTS mutual_matches (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_a UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    user_b UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    mode TEXT NOT NULL CHECK (mode IN ('FRIENDS', 'DATING', 'CASUAL')),
    status TEXT NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'PAUSED', 'UNMATCHED')),
    matched_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CHECK (user_a < user_b),
    UNIQUE (user_a, user_b, mode)
);

-- 4. E2EE Conversations & Ciphertext Messages (F-08, ADR-018)
CREATE TABLE IF NOT EXISTS conversations (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    conversation_type TEXT NOT NULL CHECK (conversation_type IN ('DIRECT', 'GROUP')),
    mode_context TEXT NOT NULL CHECK (mode_context IN ('FRIENDS', 'DATING', 'CASUAL', 'CIRCLE')),
    created_by UUID NOT NULL REFERENCES users(id),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS conversation_members (
    conversation_id UUID NOT NULL REFERENCES conversations(id) ON DELETE CASCADE,
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    role TEXT NOT NULL DEFAULT 'MEMBER' CHECK (role IN ('OWNER', 'MODERATOR', 'MEMBER')),
    notification_mode TEXT NOT NULL DEFAULT 'INSTANT' CHECK (notification_mode IN ('INSTANT', 'QUIET', 'WHILE_USING', 'SCHEDULED', 'PRIORITY', 'OFF')),
    joined_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    PRIMARY KEY (conversation_id, user_id)
);

-- Server stores E2EE ciphertext only; never plaintext message bodies
CREATE TABLE IF NOT EXISTS encrypted_messages (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    conversation_id UUID NOT NULL REFERENCES conversations(id) ON DELETE CASCADE,
    sender_id UUID NOT NULL REFERENCES users(id),
    client_idempotency_key UUID NOT NULL,
    sequence_number BIGINT NOT NULL,
    ciphertext_b64 TEXT NOT NULL,
    message_kind TEXT NOT NULL CHECK (message_kind IN ('TEXT', 'MEDIA', 'VOICE', 'REACTION', 'INTERACTIVE')),
    delivery_state TEXT NOT NULL DEFAULT 'SENT' CHECK (delivery_state IN ('SENT', 'DELIVERED', 'READ')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (conversation_id, client_idempotency_key),
    UNIQUE (conversation_id, sequence_number)
);

-- 5. Safety: Blocks & Reports (F-16 Core)
CREATE TABLE IF NOT EXISTS user_blocks (
    blocker_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    blocked_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    PRIMARY KEY (blocker_id, blocked_id)
);

CREATE TABLE IF NOT EXISTS safety_reports (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    reporter_id UUID NOT NULL REFERENCES users(id),
    target_user_id UUID REFERENCES users(id),
    target_message_id UUID REFERENCES encrypted_messages(id),
    category TEXT NOT NULL,
    notes TEXT NOT NULL DEFAULT '',
    status TEXT NOT NULL DEFAULT 'OPEN' CHECK (status IN ('OPEN', 'IN_REVIEW', 'RESOLVED', 'APPEALED')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- RLS Policies
ALTER TABLE user_profiles ENABLE ROW LEVEL SECURITY;
ALTER TABLE questionnaire_answers ENABLE ROW LEVEL SECURITY;
ALTER TABLE profile_metrics ENABLE ROW LEVEL SECURITY;
ALTER TABLE conversation_members ENABLE ROW LEVEL SECURITY;
ALTER TABLE encrypted_messages ENABLE ROW LEVEL SECURITY;
ALTER TABLE user_blocks ENABLE ROW LEVEL SECURITY;

CREATE POLICY profile_owner_write ON user_profiles
    FOR ALL USING (auth.uid() = user_id);
CREATE POLICY answers_self_only ON questionnaire_answers
    FOR ALL USING (auth.uid() = user_id);
CREATE POLICY metrics_self_only ON profile_metrics
    FOR SELECT USING (auth.uid() = user_id);
CREATE POLICY blocks_self_only ON user_blocks
    FOR ALL USING (auth.uid() = blocker_id);
CREATE POLICY messages_member_read ON encrypted_messages
    FOR SELECT USING (
        EXISTS (
            SELECT 1 FROM conversation_members cm
            WHERE cm.conversation_id = encrypted_messages.conversation_id
              AND cm.user_id = auth.uid()
        )
    );
