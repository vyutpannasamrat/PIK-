-- Rollback for 0007_customer_support.sql

DROP TABLE IF EXISTS help_articles CASCADE;
DROP TABLE IF EXISTS support_audit_events CASCADE;
DROP TABLE IF EXISTS support_internal_notes CASCADE;
DROP TABLE IF EXISTS support_status_history CASCADE;
DROP TABLE IF EXISTS support_assignments CASCADE;
DROP TABLE IF EXISTS support_attachments CASCADE;
DROP TABLE IF EXISTS support_messages CASCADE;
DROP TABLE IF EXISTS support_tickets CASCADE;
DROP TABLE IF EXISTS support_staff CASCADE;
DROP TABLE IF EXISTS support_roles CASCADE;
DROP TABLE IF EXISTS support_categories CASCADE;
