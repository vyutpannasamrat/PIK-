-- 0010_runtime_domain_tables_rollback.sql
DROP INDEX IF EXISTS idx_pik_domain_records_domain;
DROP TABLE IF EXISTS pik_schema_migrations;
DROP TABLE IF EXISTS pik_domain_records;
