import fs from "node:fs";
import path from "node:path";
import { createPostgresAdapter, CURRENT_RECORD_SCHEMA_VERSION, validateDomainRecord } from "./pg_adapter.mjs";
import { createRelationalPgRepositories } from "./pg_repositories.mjs";

function serializeMapOfArrays(map) {
  return Array.from(map.entries());
}

function deserializeMapOfArrays(entries = []) {
  return new Map(entries);
}

/**
 * Authoritative Persistence Repository:
 * - Uses PostgreSQL / Supabase (`createPostgresAdapter`) when `sqlClient` or `SUPABASE_URL` + `SUPABASE_SERVICE_ROLE_KEY` are configured.
 * - Fails closed in production (`PIK_ENV=production` or `NODE_ENV=production`) if no PostgreSQL/Supabase DB is configured.
 * - Allows `local_durable_file_dev_only` ONLY in non-production dev/test environments.
 */
export function createPersistenceRepository({
  env = process.env,
  sqlClient = null,
  supabaseUrl = env.SUPABASE_URL,
  supabaseServiceKey = env.SUPABASE_SERVICE_ROLE_KEY,
  rpcTransactionFn = null,
  databaseUrl = env.DATABASE_URL,
  dataDir = env.PIK_DATA_DIR ?? path.resolve(process.cwd(), ".pik-data"),
  fetchImpl = fetch,
} = {}) {
  const isProduction = env.PIK_ENV === "production" || env.NODE_ENV === "production";
  const hasPostgres = Boolean(sqlClient || (supabaseUrl && supabaseServiceKey));

  if (isProduction && !hasPostgres) {
    throw new Error(
      "PRODUCTION_DB_NOT_CONFIGURED: Refusing to fall back to local JSON persistence in production. Configure DATABASE_URL/sqlClient or SUPABASE_URL + SUPABASE_SERVICE_ROLE_KEY.",
    );
  }

  const pgAdapter = hasPostgres
    ? createPostgresAdapter({ sqlClient, supabaseUrl, supabaseServiceKey, rpcTransactionFn, fetchImpl })
    : null;

  const relationalRepos = sqlClient && pgAdapter ? createRelationalPgRepositories(sqlClient, pgAdapter.withTransaction) : null;
  const mode = pgAdapter ? pgAdapter.mode : "local_durable_file_dev_only";
  const storeFile = path.join(dataDir, "pik_store.json");
  const hydratedDomains = new Map();
  const versionByDomain = new Map();
  const pendingWrites = new Set();
  const writeQueueByDomain = new Map();
  let hydrated = !pgAdapter;

  function readLocalSnapshot() {
    if (!fs.existsSync(storeFile)) return null;
    try {
      return JSON.parse(fs.readFileSync(storeFile, "utf8"));
    } catch {
      return null;
    }
  }

  function writeLocalSnapshot(snapshot) {
    fs.mkdirSync(dataDir, { recursive: true });
    const tmpFile = `${storeFile}.${process.pid}.tmp`;
    fs.writeFileSync(tmpFile, JSON.stringify(snapshot, null, 2), "utf8");
    fs.renameSync(tmpFile, storeFile);
  }

  async function hydrate() {
    if (!pgAdapter) {
      hydrated = true;
      return { mode, hydrated: true, domains: [] };
    }
    await pgAdapter.verifySchema();
    const rows = await pgAdapter.loadAllDomainRecords();
    hydratedDomains.clear();
    versionByDomain.clear();
    for (const row of rows) {
      if (row.record_key !== "snapshot") continue;
      validateDomainRecord(row.domain, row.record_key, row.payload, row.schema_version ?? CURRENT_RECORD_SCHEMA_VERSION);
      hydratedDomains.set(row.domain, row.payload);
      versionByDomain.set(row.domain, Number(row.version ?? 1));
    }
    if (relationalRepos) {
      const rel = await relationalRepos.hydrateRelationalDomains();
      if (rel?.relationalTablesPresent && rel.hydratedSnapshots) {
        for (const [domainKey, snap] of Object.entries(rel.hydratedSnapshots)) {
          const existing = hydratedDomains.get(domainKey) ?? {};
          hydratedDomains.set(domainKey, { ...existing, ...snap });
        }
      }
    }
    hydrated = true;
    return { mode, hydrated: true, relational: Boolean(relationalRepos), domains: [...hydratedDomains.keys()] };
  }

  function persistDomain(domainKey, data, relationalSaveFn = null) {
    validateDomainRecord(domainKey, "snapshot", data, CURRENT_RECORD_SCHEMA_VERSION);
    if (pgAdapter) {
      const prev = writeQueueByDomain.get(domainKey) ?? Promise.resolve();
      const writePromise = prev
        .catch(() => {})
        .then(async () => {
          if (relationalSaveFn) {
            await relationalSaveFn();
          }
          const expectedVersion = versionByDomain.get(domainKey) ?? null;
          const res = await pgAdapter.upsertDomainRecord(
            domainKey,
            "snapshot",
            data,
            expectedVersion,
            CURRENT_RECORD_SCHEMA_VERSION,
          );
          if (res?.version !== undefined) {
            versionByDomain.set(domainKey, Number(res.version));
          }
          hydratedDomains.set(domainKey, data);
          return res;
        });
      writeQueueByDomain.set(domainKey, writePromise.catch(() => {}));
      pendingWrites.add(writePromise);
      writePromise.then(
        () => pendingWrites.delete(writePromise),
        () => pendingWrites.delete(writePromise),
      );
      return writePromise;
    }
    const existing = readLocalSnapshot() ?? {};
    writeLocalSnapshot({
      ...existing,
      [domainKey]: data,
      updatedAt: new Date().toISOString(),
    });
    return Promise.resolve({ local: true });
  }

  async function flushPendingWrites() {
    if (pendingWrites.size === 0) return;
    const batch = [...pendingWrites];
    await Promise.all(batch);
  }

  function loadDomain(domainKey) {
    if (pgAdapter) {
      return hydratedDomains.get(domainKey) ?? null;
    }
    const snap = readLocalSnapshot();
    return snap?.[domainKey] ?? null;
  }

  return {
    mode,
    isProduction,
    isSupabaseConfigured: Boolean(supabaseUrl && supabaseServiceKey),
    hasDatabaseUrl: Boolean(databaseUrl),
    pgAdapter,
    relationalRepos,
    hydrate,
    flushPendingWrites,
    isHydrated: () => hydrated,
    getDomainVersion: (domainKey) => versionByDomain.get(domainKey) ?? null,

    async withTransaction(fn) {
      if (pgAdapter) {
        return pgAdapter.withTransaction(fn);
      }
      const before = readLocalSnapshot();
      try {
        return await fn(null);
      } catch (err) {
        if (before !== null) {
          writeLocalSnapshot(before);
        }
        throw err;
      }
    },

    async checkHealthStatus() {
      const redisConfigured = Boolean(env.REDIS_REST_URL && env.REDIS_REST_TOKEN);
      if (pgAdapter) {
        const dbCheck = await pgAdapter.checkConnectivity();
        return {
          status: dbCheck.connected ? "ok" : "degraded",
          connected: dbCheck.connected,
          persistenceMode: mode,
          databaseBackend: dbCheck.backend,
          supportsTransactions: Boolean(dbCheck.supportsTransactions),
          redisConfigured,
          ...(dbCheck.error ? { error: dbCheck.error } : {}),
        };
      }
      return {
        status: "ok",
        connected: true,
        persistenceMode: mode,
        devOnlyWarning: "Using local_durable_file_dev_only; not for production use.",
        redisConfigured,
      };
    },

    // Synchronous alias retained for non-async callers, reporting configured mode
    getHealthStatus() {
      return {
        status: pgAdapter ? "check_async_health" : "ok",
        persistenceMode: mode,
        redisConfigured: Boolean(env.REDIS_REST_URL && env.REDIS_REST_TOKEN),
      };
    },

    loadSupportSnapshot() {
      const s = loadDomain("support");
      if (!s) return null;
      return {
        tickets: new Map(s.tickets ?? []),
        messagesByTicket: deserializeMapOfArrays(s.messagesByTicket),
        internalNotesByTicket: deserializeMapOfArrays(s.internalNotesByTicket),
        historyByTicket: deserializeMapOfArrays(s.historyByTicket),
        auditEvents: s.auditEvents ?? [],
        betaFeedback: s.betaFeedback ?? [],
        ticketSeq: s.ticketSeq ?? 1000,
      };
    },
    saveSupportSnapshot(store) {
      return persistDomain(
        "support",
        {
          tickets: Array.from(store.tickets.entries()),
          messagesByTicket: serializeMapOfArrays(store.messagesByTicket),
          internalNotesByTicket: serializeMapOfArrays(store.internalNotesByTicket),
          historyByTicket: serializeMapOfArrays(store.historyByTicket),
          auditEvents: store.auditEvents,
          betaFeedback: store.betaFeedback ?? [],
          ticketSeq: store.ticketSeq,
        },
        relationalRepos ? () => relationalRepos.saveSupportRelational(store) : null,
      );
    },

    loadAuthSnapshot() {
      const a = loadDomain("auth");
      if (!a) return null;
      return {
        usersById: new Map(a.usersById ?? []),
        userIdByEmail: new Map(a.userIdByEmail ?? []),
        sessionsById: new Map(a.sessionsById ?? []),
        sessionIdByRefreshHash: new Map(a.sessionIdByRefreshHash ?? []),
        consentsByUserId: new Map(a.consentsByUserId ?? []),
        verificationsByUserId: new Map(a.verificationsByUserId ?? []),
        onboardingByUserId: new Map(a.onboardingByUserId ?? []),
        recoveryTokensByHash: new Map(a.recoveryTokensByHash ?? []),
        auditEvents: a.auditEvents ?? [],
      };
    },
    saveAuthSnapshot(store) {
      return persistDomain(
        "auth",
        {
          usersById: Array.from(store.usersById.entries()),
          userIdByEmail: Array.from(store.userIdByEmail.entries()),
          sessionsById: Array.from(store.sessionsById.entries()),
          sessionIdByRefreshHash: Array.from(store.sessionIdByRefreshHash.entries()),
          consentsByUserId: Array.from(store.consentsByUserId.entries()),
          verificationsByUserId: Array.from(store.verificationsByUserId.entries()),
          onboardingByUserId: Array.from(store.onboardingByUserId.entries()),
          recoveryTokensByHash: Array.from(store.recoveryTokensByHash.entries()),
          auditEvents: store.auditEvents,
        },
        relationalRepos ? () => relationalRepos.saveAuthRelational(store) : null,
      );
    },

    loadProfileSnapshot() {
      const p = loadDomain("profile");
      if (!p) return null;
      return {
        profilesByUserId: new Map(p.profilesByUserId ?? []),
        blocksByUserId: new Map(p.blocksByUserId ?? []),
        reports: p.reports ?? [],
        questionnaireByUserId: new Map(p.questionnaireByUserId ?? []),
      };
    },
    saveProfileSnapshot(store) {
      return persistDomain(
        "profile",
        {
          profilesByUserId: Array.from(store.profilesByUserId.entries()),
          blocksByUserId: Array.from(store.blocksByUserId.entries()),
          reports: store.reports,
          questionnaireByUserId: Array.from(store.questionnaireByUserId.entries()),
        },
        relationalRepos ? () => relationalRepos.saveProfileRelational(store) : null,
      );
    },

    loadMatchingSnapshot() {
      const m = loadDomain("matching");
      if (!m) return null;
      return {
        requestsById: new Map(m.requestsById ?? []),
        connectionsById: new Map(m.connectionsById ?? []),
        blocksByUserId: new Map(m.blocksByUserId ?? []),
      };
    },
    saveMatchingSnapshot(store) {
      return persistDomain(
        "matching",
        {
          requestsById: Array.from(store.requestsById.entries()),
          connectionsById: Array.from(store.connectionsById.entries()),
          blocksByUserId: Array.from(store.blocksByUserId.entries()),
        },
        relationalRepos ? () => relationalRepos.saveMatchingRelational(store) : null,
      );
    },

    loadChatSnapshot() {
      const c = loadDomain("chat");
      if (!c) return null;
      return {
        messages: c.messages ?? [],
        seqByConv: new Map(c.seqByConv ?? []),
        firstContactsBySender: new Map(c.firstContactsBySender ?? []),
        conversationsById: new Map(c.conversationsById ?? []),
        preKeyBundlesByUserId: new Map(c.preKeyBundlesByUserId ?? []),
      };
    },
    saveChatSnapshot(store) {
      return persistDomain(
        "chat",
        {
          messages: store.messages,
          seqByConv: Array.from(store.seqByConv.entries()),
          firstContactsBySender: Array.from(store.firstContactsBySender.entries()),
          conversationsById: Array.from(store.conversationsById.entries()),
          preKeyBundlesByUserId: Array.from((store.preKeyBundlesByUserId ?? new Map()).entries()),
        },
        relationalRepos ? () => relationalRepos.saveChatRelational(store) : null,
      );
    },

    loadConnectionSnapshot() {
      const c = loadDomain("connections");
      if (!c) return null;
      return {
        proposalsByKey: new Map(
          (c.proposalsByKey ?? []).map(([k, v]) => [
            k,
            {
              confirmedBy: Array.isArray(v?.confirmedBy) ? v.confirmedBy : [],
              confirmExclusiveBy: Array.isArray(v?.confirmExclusiveBy) ? v.confirmExclusiveBy : [],
            },
          ]),
        ),
      };
    },
    saveConnectionSnapshot(store) {
      return persistDomain("connections", {
        proposalsByKey: Array.from((store.proposalsByKey ?? new Map()).entries()).map(([k, v]) => [
          k,
          {
            confirmedBy: Array.from(v?.confirmedBy ?? []),
            confirmExclusiveBy: Array.from(v?.confirmExclusiveBy ?? []),
          },
        ]),
      });
    },

    loadRealtimeSnapshot() {
      const r = loadDomain("realtime");
      if (!r) return null;
      return {
        events: r.events ?? [],
        seenEventIds: r.seenEventIds ?? [],
        seq: Number(r.seq ?? 0),
      };
    },
    saveRealtimeSnapshot(store) {
      return persistDomain("realtime", {
        events: (store.events ?? []).slice(-1000),
        seenEventIds: Array.from(store.seenEventIds ?? []),
        seq: Number(store.seq ?? 0),
      });
    },

    loadSafetySnapshot() {
      const s = loadDomain("safety");
      if (!s) return null;
      return {
        blocksByUserId: new Map(s.blocksByUserId ?? []),
        casesById: new Map(s.casesById ?? []),
        appealsByCaseId: new Map(s.appealsByCaseId ?? []),
        checkInsById: new Map(s.checkInsById ?? []),
        auditLogs: s.auditLogs ?? [],
      };
    },
    saveSafetySnapshot(store) {
      return persistDomain(
        "safety",
        {
          blocksByUserId: Array.from(store.blocksByUserId.entries()),
          casesById: Array.from(store.casesById.entries()),
          appealsByCaseId: Array.from(store.appealsByCaseId.entries()),
          checkInsById: Array.from((store.checkInsById ?? new Map()).entries()),
          auditLogs: store.auditLogs,
        },
        relationalRepos ? () => relationalRepos.saveSafetyRelational(store) : null,
      );
    },

    loadSocialSnapshot() {
      const s = loadDomain("social");
      if (!s) return null;
      return {
        postsById: new Map(s.postsById ?? []),
        commentsByPostId: new Map(s.commentsByPostId ?? []),
        storiesById: new Map(s.storiesById ?? []),
        groupsById: new Map(s.groupsById ?? []),
        groupPostsByGroupId: new Map(s.groupPostsByGroupId ?? []),
        savedPostsByUserId: new Map(s.savedPostsByUserId ?? []),
        followingByUserId: new Map(s.followingByUserId ?? []),
        reports: s.reports ?? [],
      };
    },
    saveSocialSnapshot(store) {
      return persistDomain(
        "social",
        {
          postsById: Array.from(store.postsById.entries()),
          commentsByPostId: Array.from(store.commentsByPostId.entries()),
          storiesById: Array.from(store.storiesById.entries()),
          groupsById: Array.from(store.groupsById.entries()),
          groupPostsByGroupId: Array.from(store.groupPostsByGroupId.entries()),
          savedPostsByUserId: Array.from((store.savedPostsByUserId ?? new Map()).entries()),
          followingByUserId: Array.from((store.followingByUserId ?? new Map()).entries()),
          reports: store.reports,
        },
        relationalRepos ? () => relationalRepos.saveSocialRelational(store) : null,
      );
    },

    loadExperienceSnapshot() {
      const e = loadDomain("experiences");
      if (!e) return null;
      return {
        proposalsById: new Map(e.proposalsById ?? []),
        celebrationsById: new Map(e.celebrationsById ?? []),
        giftsById: new Map(e.giftsById ?? []),
        sessionsById: new Map(e.sessionsById ?? []),
      };
    },
    saveExperienceSnapshot(store) {
      return persistDomain(
        "experiences",
        {
          proposalsById: Array.from(store.proposalsById.entries()),
          celebrationsById: Array.from(store.celebrationsById.entries()),
          giftsById: Array.from(store.giftsById.entries()),
          sessionsById: Array.from((store.sessionsById ?? new Map()).entries()),
        },
        relationalRepos ? () => relationalRepos.saveExperiencesRelational(store) : null,
      );
    },

    loadFinanceSnapshot() {
      const f = loadDomain("finance");
      if (!f) return null;
      return {
        expensesById: new Map(f.expensesById ?? []),
        expenseIdByIdemKey: new Map(f.expenseIdByIdemKey ?? []),
        auditRecords: f.auditRecords ?? [],
      };
    },
    saveFinanceSnapshot(store) {
      return persistDomain(
        "finance",
        {
          expensesById: Array.from(store.expensesById.entries()),
          expenseIdByIdemKey: Array.from(store.expenseIdByIdemKey.entries()),
          auditRecords: store.auditRecords,
        },
        relationalRepos ? () => relationalRepos.saveFinanceRelational(store) : null,
      );
    },

    loadFeaturesSnapshot() {
      const f = loadDomain("features");
      if (!f) return null;
      return {
        promisesById: new Map(f.promisesById ?? []),
        habitsByUserId: new Map(f.habitsByUserId ?? []),
        achievementsByUserId: new Map(f.achievementsByUserId ?? []),
        settingsByUserId: new Map(f.settingsByUserId ?? []),
      };
    },
    saveFeaturesSnapshot(store) {
      return persistDomain(
        "features",
        {
          promisesById: Array.from(store.promisesById.entries()),
          habitsByUserId: Array.from(store.habitsByUserId.entries()),
          achievementsByUserId: Array.from(store.achievementsByUserId.entries()),
          settingsByUserId: Array.from(store.settingsByUserId.entries()),
        },
        relationalRepos ? () => relationalRepos.saveFeaturesRelational(store) : null,
      );
    },

    loadMediaSnapshot() {
      const m = loadDomain("media");
      return m ? { objectsById: new Map(m.objectsById ?? []) } : null;
    },
    saveMediaSnapshot(store) {
      return persistDomain(
        "media",
        { objectsById: Array.from(store.objectsById.entries()) },
        relationalRepos ? () => relationalRepos.saveMediaRelational(store) : null,
      );
    },

    loadPlatformSnapshot() {
      const p = loadDomain("platform");
      if (!p) return null;
      return {
        devicesByUserId: new Map(p.devicesByUserId ?? []),
        dispatchedNotificationIds: p.dispatchedNotificationIds ?? [],
        subscriptionsByUserId: new Map(p.subscriptionsByUserId ?? []),
        purchaseTokensSeen: p.purchaseTokensSeen ?? [],
        purchaseHistoryByUserId: new Map(p.purchaseHistoryByUserId ?? []),
        locationByUserId: new Map(p.locationByUserId ?? []),
      };
    },
    savePlatformSnapshot(store) {
      return persistDomain(
        "platform",
        {
          devicesByUserId: Array.from(store.devicesByUserId.entries()),
          dispatchedNotificationIds: Array.from(store.dispatchedNotificationIds),
          subscriptionsByUserId: Array.from(store.subscriptionsByUserId.entries()),
          purchaseTokensSeen: Array.from(store.purchaseTokensSeen),
          purchaseHistoryByUserId: Array.from(store.purchaseHistoryByUserId.entries()),
          locationByUserId: Array.from(store.locationByUserId.entries()),
        },
        relationalRepos ? () => relationalRepos.savePlatformRelational(store) : null,
      );
    },

    loadAdminSnapshot() {
      const a = loadDomain("admin");
      if (!a) return null;
      return {
        staffById: new Map(a.staffById ?? []),
        staffIdByEmail: new Map(a.staffIdByEmail ?? []),
        revokedStaffIds: a.revokedStaffIds ?? [],
        modNotesByCaseId: new Map(a.modNotesByCaseId ?? []),
        legalHoldCaseIds: a.legalHoldCaseIds ?? [],
        evidenceAccessLogs: a.evidenceAccessLogs ?? [],
        chainedAuditLogs: a.chainedAuditLogs ?? [],
      };
    },
    saveAdminSnapshot(store) {
      return persistDomain(
        "admin",
        {
          staffById: Array.from(store.staffById.entries()),
          staffIdByEmail: Array.from(store.staffIdByEmail.entries()),
          revokedStaffIds: Array.from(store.revokedStaffIds),
          modNotesByCaseId: Array.from(store.modNotesByCaseId.entries()),
          legalHoldCaseIds: Array.from(store.legalHoldCaseIds),
          evidenceAccessLogs: store.evidenceAccessLogs,
          chainedAuditLogs: store.chainedAuditLogs,
        },
        relationalRepos ? () => relationalRepos.saveAdminRelational(store) : null,
      );
    },

    loadDsarSnapshot() {
      const d = loadDomain("dsar");
      return d ? { requestsById: new Map(d.requestsById ?? []) } : null;
    },
    saveDsarSnapshot(store) {
      return persistDomain(
        "dsar",
        { requestsById: Array.from(store.requestsById.entries()) },
        relationalRepos ? () => relationalRepos.saveDsarRelational(store) : null,
      );
    },
  };
}
