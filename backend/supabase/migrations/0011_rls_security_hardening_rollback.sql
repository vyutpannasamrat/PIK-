-- Rollback for Migration 0011: Complete RLS Security Hardening

DROP POLICY IF EXISTS connections_participant_select ON connections;
ALTER TABLE connections DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS rank_proposals_participant_select ON connection_rank_proposals;
ALTER TABLE connection_rank_proposals DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS conversations_member_select ON conversations;
ALTER TABLE conversations DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS mutual_matches_participant_select ON mutual_matches;
ALTER TABLE mutual_matches DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS discovery_interests_participant_select ON discovery_interests;
ALTER TABLE discovery_interests DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS expense_shares_participant_select ON financial_expense_shares;
ALTER TABLE financial_expense_shares DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS breakup_settlements_participant_select ON breakup_settlements;
ALTER TABLE breakup_settlements DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS safety_reports_reporter_select ON safety_reports;
ALTER TABLE safety_reports DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS support_categories_read ON support_categories;
ALTER TABLE support_categories DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS help_articles_read ON help_articles;
ALTER TABLE help_articles DISABLE ROW LEVEL SECURITY;

DROP POLICY IF EXISTS questionnaire_questions_read ON questionnaire_questions;
ALTER TABLE questionnaire_questions DISABLE ROW LEVEL SECURITY;

ALTER TABLE device_one_time_prekeys DISABLE ROW LEVEL SECURITY;
ALTER TABLE feature_eligibility_rules DISABLE ROW LEVEL SECURITY;
ALTER TABLE internal_test_overrides DISABLE ROW LEVEL SECURITY;
ALTER TABLE moderation_cases DISABLE ROW LEVEL SECURITY;
ALTER TABLE outbox_events DISABLE ROW LEVEL SECURITY;
ALTER TABLE pik_domain_records DISABLE ROW LEVEL SECURITY;
ALTER TABLE pik_schema_migrations DISABLE ROW LEVEL SECURITY;
ALTER TABLE security_audit_logs DISABLE ROW LEVEL SECURITY;
ALTER TABLE security_audit_logs_archive DISABLE ROW LEVEL SECURITY;
ALTER TABLE support_assignments DISABLE ROW LEVEL SECURITY;
ALTER TABLE support_roles DISABLE ROW LEVEL SECURITY;
ALTER TABLE support_staff DISABLE ROW LEVEL SECURITY;
ALTER TABLE support_status_history DISABLE ROW LEVEL SECURITY;
