import fs from "node:fs";
import path from "node:path";

const DOMAIN_NAME_RE = /^[a-z0-9_]{1,64}$/;
export const CURRENT_RECORD_SCHEMA_VERSION = 1;

export function validateDomainRecord(domain, recordKey, payload, schemaVersion = CURRENT_RECORD_SCHEMA_VERSION) {
  if (typeof domain !== "string" || !DOMAIN_NAME_RE.test(domain)) {
    const err = new Error(`INVALID_DOMAIN_RECORD_SCHEMA: invalid domain '${String(domain)}'`);
    err.code = "INVALID_DOMAIN_RECORD_SCHEMA";
    throw err;
  }
  if (typeof recordKey !== "string" || recordKey.trim().length === 0 || recordKey.length > 128) {
    const err = new Error(`INVALID_DOMAIN_RECORD_SCHEMA: invalid recordKey`);
    err.code = "INVALID_DOMAIN_RECORD_SCHEMA";
    throw err;
  }
  if (!payload || typeof payload !== "object" || Array.isArray(payload)) {
    const err = new Error(`INVALID_DOMAIN_RECORD_SCHEMA: payload for ${domain} must be a non-null JSON object`);
    err.code = "INVALID_DOMAIN_RECORD_SCHEMA";
    throw err;
  }
  if (!Number.isInteger(schemaVersion) || schemaVersion < 1) {
    const err = new Error(`INVALID_DOMAIN_RECORD_SCHEMA: invalid schemaVersion ${schemaVersion}`);
    err.code = "INVALID_DOMAIN_RECORD_SCHEMA";
    throw err;
  }
}

/**
 * Real PostgreSQL / Supabase persistence adapter.
 * Supports:
 * 1) Direct SQL client/pool (`sqlClient.query(text, params)`) with BEGIN/COMMIT/ROLLBACK transactions,
 *    schema verification, and optimistic concurrency (`WHERE version = $expected`).
 * 2) Supabase PostgREST (`/rest/v1/pik_domain_records`) when SUPABASE_URL + SUPABASE_SERVICE_ROLE_KEY are set.
 *    PostgREST is NOT claimed to be transactional unless `rpcTransactionFn` is explicitly provided.
 */
export function createPostgresAdapter({
  sqlClient = null,
  supabaseUrl = process.env.SUPABASE_URL,
  supabaseServiceKey = process.env.SUPABASE_SERVICE_ROLE_KEY,
  rpcTransactionFn = null,
  fetchImpl = fetch,
} = {}) {
  const hasSqlClient = Boolean(sqlClient && typeof sqlClient.query === "function");
  const hasSupabaseRest = Boolean(supabaseUrl && supabaseServiceKey);

  if (!hasSqlClient && !hasSupabaseRest) {
    throw new Error("POSTGRES_ADAPTER_MISCONFIGURED: Provide sqlClient or SUPABASE_URL + SUPABASE_SERVICE_ROLE_KEY.");
  }

  const supportsTransactions = Boolean(hasSqlClient || typeof rpcTransactionFn === "function");

  async function withTransaction(fn) {
    if (hasSqlClient) {
      await sqlClient.query("BEGIN");
      try {
        const result = await fn(sqlClient);
        await sqlClient.query("COMMIT");
        return result;
      } catch (err) {
        try {
          await sqlClient.query("ROLLBACK");
        } catch {
          // Preserve original error
        }
        throw err;
      }
    }
    if (typeof rpcTransactionFn === "function") {
      return rpcTransactionFn(fn);
    }
    const err = new Error(
      "TRANSACTION_NOT_SUPPORTED_ON_POSTGREST: Multi-operation transactions require a PostgreSQL SQL client or a transactional database RPC.",
    );
    err.code = "TRANSACTION_NOT_SUPPORTED_ON_POSTGREST";
    throw err;
  }

  async function verifySchema() {
    if (hasSqlClient) {
      await sqlClient.query(
        `SELECT domain, record_key, schema_version, payload, version FROM pik_domain_records LIMIT 0`,
      );
      return { verified: true, backend: "postgresql_sql" };
    }
    const res = await fetchImpl(
      `${supabaseUrl.replace(/\/$/, "")}/rest/v1/pik_domain_records?select=domain,record_key,schema_version,version&limit=1`,
      {
        headers: {
          apikey: supabaseServiceKey,
          Authorization: `Bearer ${supabaseServiceKey}`,
        },
      },
    );
    if (!res.ok) {
      throw new Error(`SCHEMA_VERIFICATION_FAILED_${res.status}`);
    }
    return { verified: true, backend: "supabase_postgrest" };
  }

  async function checkConnectivity() {
    try {
      if (hasSqlClient) {
        await sqlClient.query("SELECT 1");
        return { connected: true, backend: "postgresql_sql", supportsTransactions };
      }
      const res = await fetchImpl(
        `${supabaseUrl.replace(/\/$/, "")}/rest/v1/pik_domain_records?select=domain&limit=1`,
        {
          headers: {
            apikey: supabaseServiceKey,
            Authorization: `Bearer ${supabaseServiceKey}`,
          },
        },
      );
      return {
        connected: res.ok,
        backend: "supabase_postgrest",
        supportsTransactions,
        httpStatus: res.status,
      };
    } catch (err) {
      return {
        connected: false,
        backend: hasSqlClient ? "postgresql_sql" : "supabase_postgrest",
        supportsTransactions,
        error: err?.message ?? "DB_UNREACHABLE",
      };
    }
  }

  async function upsertDomainRecord(
    domain,
    recordKey,
    payload,
    expectedVersion = null,
    schemaVersion = CURRENT_RECORD_SCHEMA_VERSION,
  ) {
    validateDomainRecord(domain, recordKey, payload, schemaVersion);

    if (hasSqlClient) {
      if (expectedVersion !== null) {
        const res = await sqlClient.query(
          `UPDATE pik_domain_records
           SET payload = $3::jsonb, schema_version = $4, version = version + 1, updated_at = NOW()
           WHERE domain = $1 AND record_key = $2 AND version = $5
           RETURNING version, schema_version`,
          [domain, recordKey, JSON.stringify(payload), schemaVersion, expectedVersion],
        );
        if (!res.rows || res.rows.length === 0) {
          const conflictErr = new Error(
            `VERSION_CONFLICT: concurrent modification detected for ${domain}/${recordKey} (expected version ${expectedVersion})`,
          );
          conflictErr.code = "VERSION_CONFLICT";
          throw conflictErr;
        }
        return { version: Number(res.rows[0].version), schemaVersion: Number(res.rows[0].schema_version ?? schemaVersion) };
      }

      const res = await sqlClient.query(
        `INSERT INTO pik_domain_records (domain, record_key, schema_version, payload, version, updated_at)
         VALUES ($1, $2, $3, $4::jsonb, 1, NOW())
         ON CONFLICT (domain, record_key) DO NOTHING
         RETURNING version, schema_version`,
        [domain, recordKey, schemaVersion, JSON.stringify(payload)],
      );
      if (!res.rows || res.rows.length === 0) {
        const conflictErr = new Error(
          `VERSION_CONFLICT: record ${domain}/${recordKey} already exists; provide expectedVersion to prevent lost updates`,
        );
        conflictErr.code = "VERSION_CONFLICT";
        throw conflictErr;
      }
      return { version: Number(res.rows[0].version), schemaVersion: Number(res.rows[0].schema_version ?? schemaVersion) };
    }

    const base = supabaseUrl.replace(/\/$/, "");
    if (expectedVersion !== null) {
      const res = await fetchImpl(
        `${base}/rest/v1/pik_domain_records?domain=eq.${encodeURIComponent(domain)}&record_key=eq.${encodeURIComponent(recordKey)}&version=eq.${encodeURIComponent(String(expectedVersion))}`,
        {
          method: "PATCH",
          headers: {
            apikey: supabaseServiceKey,
            Authorization: `Bearer ${supabaseServiceKey}`,
            "Content-Type": "application/json",
            Prefer: "return=representation",
          },
          body: JSON.stringify({
            payload,
            schema_version: schemaVersion,
            version: expectedVersion + 1,
            updated_at: new Date().toISOString(),
          }),
        },
      );
      if (!res.ok) {
        throw new Error(`SUPABASE_PERSIST_FAILED_${res.status}`);
      }
      const rows = await res.json();
      if (!Array.isArray(rows) || rows.length === 0) {
        const conflictErr = new Error(
          `VERSION_CONFLICT: concurrent modification detected for ${domain}/${recordKey} (expected version ${expectedVersion})`,
        );
        conflictErr.code = "VERSION_CONFLICT";
        throw conflictErr;
      }
      return { version: Number(rows[0].version ?? expectedVersion + 1), schemaVersion };
    }

    const res = await fetchImpl(`${base}/rest/v1/pik_domain_records`, {
      method: "POST",
      headers: {
        apikey: supabaseServiceKey,
        Authorization: `Bearer ${supabaseServiceKey}`,
        "Content-Type": "application/json",
        Prefer: "return=representation",
      },
      body: JSON.stringify({
        domain,
        record_key: recordKey,
        schema_version: schemaVersion,
        payload,
        version: 1,
        updated_at: new Date().toISOString(),
      }),
    });
    if (res.status === 409) {
      const conflictErr = new Error(
        `VERSION_CONFLICT: record ${domain}/${recordKey} already exists`,
      );
      conflictErr.code = "VERSION_CONFLICT";
      throw conflictErr;
    }
    if (!res.ok) {
      throw new Error(`SUPABASE_PERSIST_FAILED_${res.status}`);
    }
    const rows = await res.json().catch(() => []);
    return {
      version: Number(rows?.[0]?.version ?? 1),
      schemaVersion: Number(rows?.[0]?.schema_version ?? schemaVersion),
    };
  }

  async function loadDomainRecords(domain) {
    if (hasSqlClient) {
      const res = await sqlClient.query(
        `SELECT record_key, schema_version, payload, version FROM pik_domain_records WHERE domain = $1`,
        [domain],
      );
      return (res.rows ?? []).map((row) => ({
        ...row,
        version: Number(row.version ?? 1),
        schema_version: Number(row.schema_version ?? 1),
      }));
    }
    const res = await fetchImpl(
      `${supabaseUrl.replace(/\/$/, "")}/rest/v1/pik_domain_records?domain=eq.${encodeURIComponent(domain)}&select=record_key,schema_version,payload,version`,
      {
        headers: {
          apikey: supabaseServiceKey,
          Authorization: `Bearer ${supabaseServiceKey}`,
        },
      },
    );
    if (!res.ok) {
      throw new Error(`SUPABASE_LOAD_FAILED_${res.status}`);
    }
    const rows = await res.json();
    return (rows ?? []).map((row) => ({
      ...row,
      version: Number(row.version ?? 1),
      schema_version: Number(row.schema_version ?? 1),
    }));
  }

  async function loadAllDomainRecords() {
    if (hasSqlClient) {
      const res = await sqlClient.query(
        `SELECT domain, record_key, schema_version, payload, version FROM pik_domain_records`,
      );
      return (res.rows ?? []).map((row) => ({
        ...row,
        version: Number(row.version ?? 1),
        schema_version: Number(row.schema_version ?? 1),
      }));
    }
    const res = await fetchImpl(
      `${supabaseUrl.replace(/\/$/, "")}/rest/v1/pik_domain_records?select=domain,record_key,schema_version,payload,version`,
      {
        headers: {
          apikey: supabaseServiceKey,
          Authorization: `Bearer ${supabaseServiceKey}`,
        },
      },
    );
    if (!res.ok) {
      throw new Error(`SUPABASE_LOAD_FAILED_${res.status}`);
    }
    const rows = await res.json();
    return (rows ?? []).map((row) => ({
      ...row,
      version: Number(row.version ?? 1),
      schema_version: Number(row.schema_version ?? 1),
    }));
  }

  async function applyMigrations(migrationsDir) {
    if (!hasSqlClient) throw new Error("SQL_CLIENT_REQUIRED_FOR_MIGRATIONS");
    const files = fs.readdirSync(migrationsDir).filter((f) => /^\d+_.*\.sql$/.test(f) && !f.endsWith("_rollback.sql")).sort();
    const applied = [];
    await withTransaction(async (client) => {
      for (const file of files) {
        const sql = fs.readFileSync(path.join(migrationsDir, file), "utf8");
        await client.query(sql);
        applied.push(file);
      }
    });
    return applied;
  }

  async function rollbackMigration(rollbackSqlFile) {
    if (!hasSqlClient) throw new Error("SQL_CLIENT_REQUIRED_FOR_MIGRATIONS");
    const sql = fs.readFileSync(rollbackSqlFile, "utf8");
    await withTransaction(async (client) => {
      await client.query(sql);
    });
    return path.basename(rollbackSqlFile);
  }

  return {
    mode: hasSqlClient ? "postgresql_sql" : "supabase_postgres",
    supportsTransactions,
    withTransaction,
    verifySchema,
    checkConnectivity,
    upsertDomainRecord,
    loadDomainRecords,
    loadAllDomainRecords,
    applyMigrations,
    rollbackMigration,
  };
}
