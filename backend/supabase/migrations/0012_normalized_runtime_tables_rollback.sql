-- Rollback for Migration 0012: Normalized Runtime Domain Tables

DROP TABLE IF EXISTS admin_chained_audit_logs;
DROP TABLE IF EXISTS user_achievements;
DROP TABLE IF EXISTS selfcare_habits;
DROP TABLE IF EXISTS user_settings;
DROP TABLE IF EXISTS user_locations;
DROP TABLE IF EXISTS push_devices;
DROP TABLE IF EXISTS dsar_requests;
DROP TABLE IF EXISTS media_objects;
