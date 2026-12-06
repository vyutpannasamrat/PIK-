-- Rollback for 0008_eligibility_levels_experiences_testing.sql

DROP TABLE IF EXISTS celebration_profiles CASCADE;
DROP TABLE IF EXISTS experience_sessions CASCADE;
DROP TABLE IF EXISTS internal_test_overrides CASCADE;
DROP TABLE IF EXISTS feature_eligibility_rules CASCADE;
DROP TABLE IF EXISTS user_entitlements CASCADE;
DROP TABLE IF EXISTS user_progression_levels CASCADE;
