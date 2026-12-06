import fs from "node:fs";
import path from "node:path";

/**
 * Real PostgreSQL / Supabase persistence adapter.
 * Supports:
 * 1) Direct SQL client/pool (`sqlClient.query(text, params)`) with BEGIN/COMMIT/ROLLBACK transactions
 *    and optimistic concurrency (`WHERE version = $expected`).
 * 2) Supabase PostgREST (`/rest/v1/pik_domain_records`) when SUPABASE_URL + SUPABASE_SERVICE_ROLE_KEY are set.
 */
export function createPostgresAdapter({
  sqlClient = null,
  supabaseUrl = process.env.SUPABASE_URL,
  supabaseServiceKey = process.env.SUPABASE_SERVICE_ROLE_KEY,
  fetchImpl = fetch,
} = {}) {
  const hasSqlClient = Boolean(sqlClient && typeof sqlClient.query === "function");
  const hasSupabaseRest = Boolean(supabaseUrl && supabaseServiceKey);

  if (!hasSqlClient && !hasSupabaseRest) {
    throw new Error("POSTGRES_ADAPTER_MISCONFIGURED: Provide sqlClient or SUPABASE_URL + SUPABASE_SERVICE_ROLE_KEY.");
  }

  async function withTransaction(fn) {
    if (hasSqlClient) {
      await sqlClient.query("BEGIN");
      try {
        const result = await fn(sqlClient);
        await sqlClient.query("COMMIT");
        return result;
      } catch (err) {
        await sqlClient.query("ROLLBACK");
        throw err;
      }
    }
    // PostgREST RPC/stateless fallback executes single-statement atomic upserts
    return fn(null);
  }

  async function checkConnectivity() {
    try {
      if (hasSqlClient) {
        await sqlClient.query("SELECT 1");
        return { connected: true, backend: "postgresql_sql" };
      }
      const res = await fetchImpl(`${supabaseUrl.replace(/\/$/, "")}/rest/v1/pik_domain_records?select=domain&limit=1`, {
        headers: {
          apikey: supabaseServiceKey,
          Authorization: `Bearer ${supabaseServiceKey}`,
        },
      });
      return {
        connected: res.ok,
        backend: "supabase_postgrest",
        httpStatus: res.status,
      };
    } catch (err) {
      return {
        connected: false,
        backend: hasSqlClient ? "postgresql_sql" : "supabase_postgrest",
        error: err?.message ?? "DB_UNREACHABLE",
      };
    }
  }

  async function upsertDomainRecord(domain, recordKey, payload, expectedVersion = null) {
    if (hasSqlClient) {
      if (expectedVersion !== null) {
        const res = await sqlClient.query(
          `UPDATE pik_domain_records
           SET payload = $3::jsonb, version = version + 1, updated_at = NOW()
           WHERE domain = $1 AND record_key = $2 AND version = $4
           RETURNING version`,
          [domain, recordKey, JSON.stringify(payload), expectedVersion],
        );
        if (!res.rows || res.rows.length === 0) {
          const conflictErr = new Error("VERSION_CONFLICT");
          conflictErr.code = "VERSION_CONFLICT";
          throw conflictErr;
        }
        return { version: res.rows[0].version };
      }
      const res = await sqlClient.query(
        `INSERT INTO pik_domain_records (domain, record_key, payload, version, updated_at)
         VALUES ($1, $2, $3::jsonb, 1, NOW())
         ON CONFLICT (domain, record_key)
         DO UPDATE SET payload = EXCLUDED.payload, version = pik_domain_records.version + 1, updated_at = NOW()
         RETURNING version`,
        [domain, recordKey, JSON.stringify(payload)],
      );
      return { version: res.rows?.[0]?.version ?? 1 };
    }

    const res = await fetchImpl(`${supabaseUrl.replace(/\/$/, "")}/rest/v1/pik_domain_records`, {
      method: "POST",
      headers: {
        apikey: supabaseServiceKey,
        Authorization: `Bearer ${supabaseServiceKey}`,
        "Content-Type": "application/json",
        Prefer: "resolution=merge-duplicates,return=representation",
      },
      body: JSON.stringify({
        domain,
        record_key: recordKey,
        payload,
        updated_at: new Date().toISOString(),
      }),
    });
    if (!res.ok) {
      throw new Error(`SUPABASE_PERSIST_FAILED_${res.status}`);
    }
    return { persisted: true };
  }

  async function loadDomainRecords(domain) {
    if (hasSqlClient) {
      const res = await sqlClient.query(
        `SELECT record_key, payload, version FROM pik_domain_records WHERE domain = $1`,
        [domain],
      );
      return res.rows ?? [];
    }
    const res = await fetchImpl(
      `${supabaseUrl.replace(/\/$/, "")}/rest/v1/pik_domain_records?domain=eq.${encodeURIComponent(domain)}&select=record_key,payload,version`,
      {
        headers: {
          apikey: supabaseServiceKey,
          Authorization: `Bearer ${supabaseServiceKey}`,
        },
      },
    );
    if (!res.ok) return [];
    return res.json();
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
    withTransaction,
    checkConnectivity,
    upsertDomainRecord,
    loadDomainRecords,
    applyMigrations,
    rollbackMigration,
  };
}
