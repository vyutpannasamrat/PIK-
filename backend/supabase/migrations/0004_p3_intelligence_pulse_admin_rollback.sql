-- Rollback for 0004_p3_intelligence_pulse_admin.sql
DROP POLICY IF EXISTS explore_proposer_manage ON explore_proposals;
DROP POLICY IF EXISTS rec_impressions_self ON recommendation_impressions;
DROP POLICY IF EXISTS pulse_features_self ON pulse_user_features;

DROP TABLE IF EXISTS moderation_cases;
DROP TABLE IF EXISTS explore_proposals;
DROP TABLE IF EXISTS recommendation_impressions;
DROP TABLE IF EXISTS pulse_user_features;
