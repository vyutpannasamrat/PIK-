-- Rollback for 0009_security_remediation_rls.sql
DROP POLICY IF EXISTS explore_participants_access ON explore_proposals;
CREATE POLICY explore_proposer_manage ON explore_proposals FOR ALL USING (auth.uid() = proposer_id);

DROP TABLE IF EXISTS progression_events CASCADE;

DROP POLICY IF EXISTS progression_self_read ON user_progression_levels;
CREATE POLICY progression_self ON user_progression_levels FOR ALL USING (auth.uid() = user_id);
