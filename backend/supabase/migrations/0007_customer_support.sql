-- Pik Prema Ishq Kadal — Human-Operated Customer Support System (F-28 / ADR-039)
-- Rules: UUID PKs, UTC TIMESTAMPTZ, strict RLS (IDOR protection + internal note isolation), zero E2EE access.

CREATE TABLE IF NOT EXISTS support_categories (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    slug TEXT NOT NULL UNIQUE,
    display_name TEXT NOT NULL,
    description TEXT NOT NULL DEFAULT '',
    is_safety_urgent BOOLEAN NOT NULL DEFAULT FALSE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    sort_order INTEGER NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

INSERT INTO support_categories (slug, display_name, is_safety_urgent, sort_order) VALUES
    ('account-login', 'Account and Login', FALSE, 1),
    ('profile-verification', 'Profile and Verification', FALSE, 2),
    ('discovery-modes', 'Friends, Dating and Casual Discovery', FALSE, 3),
    ('matching-connections', 'Matching and Connections', FALSE, 4),
    ('chat-messaging', 'Chat and Messaging', FALSE, 5),
    ('voice-video-calls', 'Voice and Video Calls', FALSE, 6),
    ('posts-stories-media', 'Posts, Stories and Media', FALSE, 7),
    ('payments-subscriptions', 'Payments and Subscriptions', FALSE, 8),
    ('duo-wallet-expenses', 'DUO WALLET and Shared Expenses', FALSE, 9),
    ('privacy-data-requests', 'Privacy and Data Requests', FALSE, 10),
    ('security-suspicious-activity', 'Security and Suspicious Activity', TRUE, 11),
    ('harassment-abuse-reports', 'Harassment, Abuse and User Reports', TRUE, 12),
    ('technical-problems', 'Technical Problems', FALSE, 13),
    ('bugs-feature-issues', 'Bugs and Feature Issues', FALSE, 14),
    ('other', 'Other', FALSE, 15)
ON CONFLICT (slug) DO NOTHING;

CREATE TABLE IF NOT EXISTS support_roles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    role_key TEXT NOT NULL UNIQUE CHECK (role_key IN ('SUPPORT_AGENT', 'SENIOR_SUPPORT_AGENT', 'SUPPORT_MANAGER', 'SAFETY_SPECIALIST', 'SYSTEM_ADMIN')),
    permissions JSONB NOT NULL DEFAULT '{}'::jsonb
);

INSERT INTO support_roles (role_key) VALUES
    ('SUPPORT_AGENT'),
    ('SENIOR_SUPPORT_AGENT'),
    ('SUPPORT_MANAGER'),
    ('SAFETY_SPECIALIST'),
    ('SYSTEM_ADMIN')
ON CONFLICT (role_key) DO NOTHING;

CREATE TABLE IF NOT EXISTS support_staff (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
    role_id UUID NOT NULL REFERENCES support_roles(id),
    display_name TEXT NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    mfa_enforced BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS support_tickets (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_number TEXT NOT NULL UNIQUE,
    requester_user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    category_id UUID NOT NULL REFERENCES support_categories(id),
    subject TEXT NOT NULL,
    description TEXT NOT NULL,
    status TEXT NOT NULL DEFAULT 'SUBMITTED' CHECK (status IN ('SUBMITTED', 'OPEN', 'ASSIGNED', 'IN_PROGRESS', 'WAITING_FOR_USER', 'RESOLVED', 'CLOSED', 'REOPENED', 'ESCALATED')),
    priority TEXT NOT NULL DEFAULT 'NORMAL' CHECK (priority IN ('LOW', 'NORMAL', 'HIGH', 'URGENT')),
    assigned_staff_id UUID REFERENCES support_staff(id),
    escalation_level INTEGER NOT NULL DEFAULT 0,
    resolution_reason TEXT,
    reopen_count INTEGER NOT NULL DEFAULT 0,
    resolved_at TIMESTAMPTZ,
    closed_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_support_tickets_requester ON support_tickets(requester_user_id, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_support_tickets_status_priority ON support_tickets(status, priority, created_at ASC);

CREATE TABLE IF NOT EXISTS support_messages (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_id UUID NOT NULL REFERENCES support_tickets(id) ON DELETE CASCADE,
    sender_type TEXT NOT NULL CHECK (sender_type IN ('CUSTOMER', 'STAFF', 'SYSTEM_NOTICE')),
    sender_user_id UUID NOT NULL REFERENCES users(id),
    sender_staff_id UUID REFERENCES support_staff(id),
    body TEXT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT chk_staff_message_identity CHECK (sender_type <> 'STAFF' OR sender_staff_id IS NOT NULL)
);

CREATE TABLE IF NOT EXISTS support_attachments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_id UUID NOT NULL REFERENCES support_tickets(id) ON DELETE CASCADE,
    message_id UUID REFERENCES support_messages(id) ON DELETE SET NULL,
    uploader_user_id UUID NOT NULL REFERENCES users(id),
    object_key TEXT NOT NULL,
    mime_type TEXT NOT NULL,
    byte_size BIGINT NOT NULL CHECK (byte_size > 0),
    sha256_hex TEXT NOT NULL,
    scan_status TEXT NOT NULL DEFAULT 'PENDING' CHECK (scan_status IN ('PENDING', 'CLEAN', 'QUARANTINED')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS support_assignments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_id UUID NOT NULL REFERENCES support_tickets(id) ON DELETE CASCADE,
    staff_id UUID NOT NULL REFERENCES support_staff(id),
    assigned_by_staff_id UUID NOT NULL REFERENCES support_staff(id),
    assigned_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    unassigned_at TIMESTAMPTZ
);

CREATE TABLE IF NOT EXISTS support_status_history (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_id UUID NOT NULL REFERENCES support_tickets(id) ON DELETE CASCADE,
    from_status TEXT NOT NULL,
    to_status TEXT NOT NULL,
    actor_user_id UUID NOT NULL REFERENCES users(id),
    actor_role TEXT NOT NULL,
    note TEXT NOT NULL DEFAULT '',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS support_internal_notes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_id UUID NOT NULL REFERENCES support_tickets(id) ON DELETE CASCADE,
    author_staff_id UUID NOT NULL REFERENCES support_staff(id),
    note_body TEXT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS support_audit_events (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_id UUID REFERENCES support_tickets(id) ON DELETE SET NULL,
    staff_id UUID NOT NULL REFERENCES support_staff(id),
    action TEXT NOT NULL,
    target_resource TEXT NOT NULL,
    metadata JSONB NOT NULL DEFAULT '{}'::jsonb,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS help_articles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    category_id UUID NOT NULL REFERENCES support_categories(id),
    slug TEXT NOT NULL UNIQUE,
    title TEXT NOT NULL,
    body_markdown TEXT NOT NULL,
    search_vector TSVECTOR GENERATED ALWAYS AS (to_tsvector('english', title || ' ' || body_markdown)) STORED,
    is_published BOOLEAN NOT NULL DEFAULT TRUE,
    locale TEXT NOT NULL DEFAULT 'en-IN',
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_help_articles_search ON help_articles USING GIN (search_vector);

-- RLS: Enforce IDOR protection & isolate internal notes from customers
ALTER TABLE support_tickets ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_messages ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_attachments ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_internal_notes ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_audit_events ENABLE ROW LEVEL SECURITY;

CREATE POLICY support_tickets_owner_select ON support_tickets
    FOR SELECT USING (auth.uid() = requester_user_id);

CREATE POLICY support_tickets_owner_insert ON support_tickets
    FOR INSERT WITH CHECK (auth.uid() = requester_user_id);

CREATE POLICY support_messages_owner_select ON support_messages
    FOR SELECT USING (
        EXISTS (
            SELECT 1 FROM support_tickets st
             WHERE st.id = support_messages.ticket_id
               AND st.requester_user_id = auth.uid()
        )
    );
