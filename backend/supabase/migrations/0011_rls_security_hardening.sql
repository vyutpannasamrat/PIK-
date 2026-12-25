-- Pik Prema Ishq Kadal — Migration 0011: Complete RLS Security Hardening
-- Closes RLS gaps across all remaining public-schema tables created in 0001–0010.
-- Safe for Supabase PostgREST: internal/audit/staff/OPK/snapshot tables default to service-role only.

-- 1. Participant/owner-scoped user-facing tables
ALTER TABLE connections ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS connections_participant_select ON connections;
CREATE POLICY connections_participant_select ON connections
    FOR SELECT USING (auth.uid() = user_a OR auth.uid() = user_b);

ALTER TABLE connection_rank_proposals ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS rank_proposals_participant_select ON connection_rank_proposals;
CREATE POLICY rank_proposals_participant_select ON connection_rank_proposals
    FOR SELECT USING (
        EXISTS (
            SELECT 1 FROM connections c
            WHERE c.id = connection_rank_proposals.connection_id
              AND (c.user_a = auth.uid() OR c.user_b = auth.uid())
        )
    );

ALTER TABLE conversations ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS conversations_member_select ON conversations;
CREATE POLICY conversations_member_select ON conversations
    FOR SELECT USING (
        EXISTS (
            SELECT 1 FROM conversation_members cm
            WHERE cm.conversation_id = conversations.id
              AND cm.user_id = auth.uid()
        )
    );

ALTER TABLE mutual_matches ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS mutual_matches_participant_select ON mutual_matches;
CREATE POLICY mutual_matches_participant_select ON mutual_matches
    FOR SELECT USING (auth.uid() = user_a OR auth.uid() = user_b);

ALTER TABLE discovery_interests ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS discovery_interests_participant_select ON discovery_interests;
CREATE POLICY discovery_interests_participant_select ON discovery_interests
    FOR SELECT USING (auth.uid() = actor_user_id OR auth.uid() = target_user_id);

ALTER TABLE financial_expense_shares ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS expense_shares_participant_select ON financial_expense_shares;
CREATE POLICY expense_shares_participant_select ON financial_expense_shares
    FOR SELECT USING (
        auth.uid() = participant_id OR EXISTS (
            SELECT 1 FROM financial_expenses fe
            WHERE fe.id = financial_expense_shares.expense_id
              AND fe.payer_id = auth.uid()
        )
    );

ALTER TABLE breakup_settlements ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS breakup_settlements_participant_select ON breakup_settlements;
CREATE POLICY breakup_settlements_participant_select ON breakup_settlements
    FOR SELECT USING (
        EXISTS (
            SELECT 1 FROM connections c
            WHERE c.id = breakup_settlements.connection_id
              AND (c.user_a = auth.uid() OR c.user_b = auth.uid())
        )
    );

ALTER TABLE safety_reports ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS safety_reports_reporter_select ON safety_reports;
CREATE POLICY safety_reports_reporter_select ON safety_reports
    FOR SELECT USING (auth.uid() = reporter_id);

-- 2. Read-only reference catalogs for authenticated users
ALTER TABLE support_categories ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS support_categories_read ON support_categories;
CREATE POLICY support_categories_read ON support_categories
    FOR SELECT USING (auth.role() = 'authenticated' OR auth.role() = 'service_role');

ALTER TABLE help_articles ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS help_articles_read ON help_articles;
CREATE POLICY help_articles_read ON help_articles
    FOR SELECT USING (auth.role() = 'authenticated' OR auth.role() = 'service_role');

ALTER TABLE questionnaire_questions ENABLE ROW LEVEL SECURITY;
DROP POLICY IF EXISTS questionnaire_questions_read ON questionnaire_questions;
CREATE POLICY questionnaire_questions_read ON questionnaire_questions
    FOR SELECT USING (auth.role() = 'authenticated' OR auth.role() = 'service_role');

-- 3. Fail-closed service-role-only internal / security / admin / OPK / migration tables
ALTER TABLE device_one_time_prekeys ENABLE ROW LEVEL SECURITY;
ALTER TABLE feature_eligibility_rules ENABLE ROW LEVEL SECURITY;
ALTER TABLE internal_test_overrides ENABLE ROW LEVEL SECURITY;
ALTER TABLE moderation_cases ENABLE ROW LEVEL SECURITY;
ALTER TABLE outbox_events ENABLE ROW LEVEL SECURITY;
ALTER TABLE pik_domain_records ENABLE ROW LEVEL SECURITY;
ALTER TABLE pik_schema_migrations ENABLE ROW LEVEL SECURITY;
ALTER TABLE security_audit_logs ENABLE ROW LEVEL SECURITY;
ALTER TABLE security_audit_logs_archive ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_assignments ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_roles ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_staff ENABLE ROW LEVEL SECURITY;
ALTER TABLE support_status_history ENABLE ROW LEVEL SECURITY;
