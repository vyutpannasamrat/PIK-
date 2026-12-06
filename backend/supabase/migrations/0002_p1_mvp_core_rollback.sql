-- Rollback for 0002_p1_mvp_core.sql
DROP POLICY IF EXISTS messages_member_read ON encrypted_messages;
DROP POLICY IF EXISTS blocks_self_only ON user_blocks;
DROP POLICY IF EXISTS metrics_self_only ON profile_metrics;
DROP POLICY IF EXISTS answers_self_only ON questionnaire_answers;
DROP POLICY IF EXISTS profile_owner_write ON user_profiles;

DROP TABLE IF EXISTS safety_reports;
DROP TABLE IF EXISTS user_blocks;
DROP TABLE IF EXISTS encrypted_messages;
DROP TABLE IF EXISTS conversation_members;
DROP TABLE IF EXISTS conversations;
DROP TABLE IF EXISTS mutual_matches;
DROP TABLE IF EXISTS discovery_interests;
DROP TABLE IF EXISTS profile_metrics;
DROP TABLE IF EXISTS questionnaire_answers;
DROP TABLE IF EXISTS questionnaire_questions;
DROP TABLE IF EXISTS user_profiles;
