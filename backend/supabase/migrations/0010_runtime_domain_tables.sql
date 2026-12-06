-- 0010_runtime_domain_tables.sql
-- Runtime PostgreSQL persistence tables with optimistic concurrency (version) and audit ledger.

CREATE TABLE IF NOT EXISTS pik_domain_records (
    domain TEXT NOT NULL,
    record_key TEXT NOT NULL,
    schema_version INTEGER NOT NULL DEFAULT 1,
    payload JSONB NOT NULL,
    version BIGINT NOT NULL DEFAULT 1,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    PRIMARY KEY (domain, record_key),
    CONSTRAINT chk_pik_domain_records_versions CHECK (version >= 1 AND schema_version >= 1)
);

CREATE TABLE IF NOT EXISTS pik_schema_migrations (
    version TEXT PRIMARY KEY,
    applied_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_pik_domain_records_domain ON pik_domain_records (domain);
