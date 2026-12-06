-- Pik Prema Ishq Kadal — P3 Intelligence, Pik Pulse, Explore & Admin Moderation (F-13, F-14, F-16, F-21)
-- Rules: UUID PKs, UTC TIMESTAMPTZ, strict RLS, consent-gated AI, human-reviewed moderation appeals.

-- 1. Pik Pulse Shared User Feature Store & Impressions (F-21 / PIK-REC-001)
CREATE TABLE IF NOT EXISTS pulse_user_features (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    interest_weights JSONB NOT NULL DEFAULT '{}'::jsonb,
    surface_tuning_reset_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS recommendation_impressions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    surface TEXT NOT NULL CHECK (surface IN ('DISCOVER', 'FEED', 'REELS', 'STORIES', 'TRENDS', 'MATCH', 'CHAT_IQ', 'EXPLORE', 'CONNECTION', 'GROW')),
    item_id UUID NOT NULL,
    explanation_reason TEXT NOT NULL,
    ucb_exploration_bonus NUMERIC(6,4) NOT NULL DEFAULT 0.0,
    feedback TEXT CHECK (feedback IN ('LIKE', 'HIDE', 'NOT_INTERESTED', 'REPORT')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_rec_impressions_user_surface ON recommendation_impressions(user_id, surface, created_at DESC);

-- 2. Explore Mutual Activity Proposals (F-13 / PIK-EXP-001)
CREATE TABLE IF NOT EXISTS explore_proposals (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    proposer_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    connection_id UUID NOT NULL REFERENCES connections(id) ON DELETE CASCADE,
    category TEXT NOT NULL CHECK (category IN ('FOOD', 'MOVIE', 'GIFT', 'DATE_ROULETTE', 'CITY_SECRET')),
    title TEXT NOT NULL,
    estimated_budget NUMERIC(12,2),
    currency CHAR(3) NOT NULL DEFAULT 'INR',
    status TEXT NOT NULL DEFAULT 'PROPOSED' CHECK (status IN ('PROPOSED', 'MUTUALLY_CONFIRMED', 'RESCHEDULED', 'CANCELLED')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 3. Human-Reviewed Moderation Cases & Appeals (F-16 / Module X)
CREATE TABLE IF NOT EXISTS moderation_cases (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    report_id UUID NOT NULL REFERENCES safety_reports(id),
    assigned_moderator_id UUID REFERENCES users(id),
    decision TEXT CHECK (decision IN ('NO_ACTION', 'WARNING', 'TEMPORARY_RESTRICTION', 'SUSPENDED')),
    human_review_required BOOLEAN NOT NULL DEFAULT TRUE,
    appeal_reason TEXT,
    status TEXT NOT NULL DEFAULT 'OPEN' CHECK (status IN ('OPEN', 'IN_REVIEW', 'DECIDED', 'APPEALED', 'APPEAL_RESOLVED')),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- RLS
ALTER TABLE pulse_user_features ENABLE ROW LEVEL SECURITY;
ALTER TABLE recommendation_impressions ENABLE ROW LEVEL SECURITY;
ALTER TABLE explore_proposals ENABLE ROW LEVEL SECURITY;

CREATE POLICY pulse_features_self ON pulse_user_features FOR ALL USING (auth.uid() = user_id);
CREATE POLICY rec_impressions_self ON recommendation_impressions FOR ALL USING (auth.uid() = user_id);
CREATE POLICY explore_proposer_manage ON explore_proposals FOR ALL USING (auth.uid() = proposer_id);
