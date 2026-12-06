-- Pik Prema Ishq Kadal — P2 Social, Connection Portal, DUO WALLET, Promises & Celebrations (F-09..F-20)
-- Rules: UUID PKs, exact NUMERIC(12,2) for money (never float), gifts separate from debt, UTC TIMESTAMPTZ, RLS.

-- 1. Social Posts & Stories (F-09)
CREATE TABLE IF NOT EXISTS social_posts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    author_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    audience TEXT NOT NULL CHECK (audience IN ('PUBLIC', 'FRIENDS', 'CLOSE_CIRCLES', 'PRIVATE')),
    body_text TEXT NOT NULL DEFAULT '',
    media_keys TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[],
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS stories (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    author_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    audience TEXT NOT NULL CHECK (audience IN ('PUBLIC', 'FRIENDS', 'CLOSE_FRIENDS')),
    media_key TEXT NOT NULL,
    expires_at TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_stories_expires_at ON stories(expires_at);

-- 2. Connection Portal & 18-Rank State Machine (F-11)
CREATE TABLE IF NOT EXISTS connections (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_a UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    user_b UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    current_rank TEXT NOT NULL DEFAULT 'PIK',
    exclusive_mode_paused_discovery BOOLEAN NOT NULL DEFAULT FALSE,
    status TEXT NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'PAUSED', 'ARCHIVED_BREAKUP')),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CHECK (user_a < user_b),
    UNIQUE (user_a, user_b)
);

CREATE TABLE IF NOT EXISTS connection_rank_proposals (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    connection_id UUID NOT NULL REFERENCES connections(id) ON DELETE CASCADE,
    proposed_by UUID NOT NULL REFERENCES users(id),
    target_rank TEXT NOT NULL,
    status TEXT NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'CONFIRMED', 'DECLINED', 'EXPIRED')),
    expires_at TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 3. DUO WALLET — Exact-Decimal Ledger & Separate Gifts (F-12)
CREATE TABLE IF NOT EXISTS financial_expenses (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    connection_id UUID NOT NULL REFERENCES connections(id) ON DELETE CASCADE,
    payer_id UUID NOT NULL REFERENCES users(id),
    total_amount NUMERIC(12,2) NOT NULL CHECK (total_amount > 0),
    currency CHAR(3) NOT NULL DEFAULT 'INR',
    category TEXT NOT NULL,
    mutual_agreement_confirmed BOOLEAN NOT NULL DEFAULT FALSE,
    idempotency_key UUID UNIQUE NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS financial_expense_shares (
    expense_id UUID NOT NULL REFERENCES financial_expenses(id) ON DELETE CASCADE,
    participant_id UUID NOT NULL REFERENCES users(id),
    share_amount NUMERIC(12,2) NOT NULL CHECK (share_amount >= 0),
    is_settled BOOLEAN NOT NULL DEFAULT FALSE,
    PRIMARY KEY (expense_id, participant_id)
);

-- Gifts are stored separately and NEVER auto-counted as debt (AGENTS.md Section 6)
CREATE TABLE IF NOT EXISTS gift_records (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    connection_id UUID NOT NULL REFERENCES connections(id) ON DELETE CASCADE,
    giver_id UUID NOT NULL REFERENCES users(id),
    receiver_id UUID NOT NULL REFERENCES users(id),
    title TEXT NOT NULL,
    estimated_amount NUMERIC(12,2),
    currency CHAR(3) NOT NULL DEFAULT 'INR',
    occasion TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS breakup_settlements (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    connection_id UUID NOT NULL REFERENCES connections(id) ON DELETE CASCADE,
    agreed_net_amount NUMERIC(12,2) NOT NULL DEFAULT 0.00,
    payer_id UUID REFERENCES users(id),
    status TEXT NOT NULL DEFAULT 'PENDING_MUTUAL_REVIEW' CHECK (status IN ('PENDING_MUTUAL_REVIEW', 'AGREED', 'SETTLED', 'CLOSED_NO_DEBT')),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- 4. Promises & Celebrations (F-15, F-18)
CREATE TABLE IF NOT EXISTS promises (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    creator_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    connection_id UUID REFERENCES connections(id),
    title TEXT NOT NULL,
    recurrence_rule TEXT NOT NULL DEFAULT 'NONE', -- NONE, WEEKLY, EVERY_4_DAYS, CUSTOM
    user_timezone TEXT NOT NULL DEFAULT 'Asia/Kolkata',
    due_at_utc TIMESTAMPTZ,
    completed BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- RLS
ALTER TABLE social_posts ENABLE ROW LEVEL SECURITY;
ALTER TABLE stories ENABLE ROW LEVEL SECURITY;
ALTER TABLE financial_expenses ENABLE ROW LEVEL SECURITY;
ALTER TABLE gift_records ENABLE ROW LEVEL SECURITY;
ALTER TABLE promises ENABLE ROW LEVEL SECURITY;

CREATE POLICY posts_author_manage ON social_posts FOR ALL USING (auth.uid() = author_id);
CREATE POLICY stories_author_manage ON stories FOR ALL USING (auth.uid() = author_id);
CREATE POLICY promises_creator_manage ON promises FOR ALL USING (auth.uid() = creator_id);
