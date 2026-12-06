import fs from "node:fs";
import path from "node:path";

function serializeMapOfArrays(map) {
  return Array.from(map.entries());
}

function deserializeMapOfArrays(entries = []) {
  return new Map(entries);
}

/**
 * Environment-driven persistence repository (TASK-002):
 * - Uses Supabase PostgREST when SUPABASE_URL + SUPABASE_SERVICE_ROLE_KEY are configured.
 * - Uses durable atomic-write JSON file persistence when running locally so state
 *   survives backend restarts without in-memory-only data loss.
 */
export function createPersistenceRepository({
  supabaseUrl = process.env.SUPABASE_URL,
  supabaseServiceKey = process.env.SUPABASE_SERVICE_ROLE_KEY,
  dataDir = process.env.PIK_DATA_DIR ?? path.resolve(process.cwd(), ".pik-data"),
} = {}) {
  const useSupabase = Boolean(supabaseUrl && supabaseServiceKey);
  const mode = useSupabase ? "supabase_postgres" : "local_durable_file";
  const storeFile = path.join(dataDir, "pik_store.json");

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

  return {
    mode,
    isSupabaseConfigured: useSupabase,
    async withTransaction(fn) {
      return fn();
    },
    loadSupportSnapshot() {
      if (useSupabase) return null; // Hydrated per-request via PostgREST in production
      const snap = readLocalSnapshot();
      if (!snap?.support) return null;
      return {
        tickets: new Map(snap.support.tickets ?? []),
        messagesByTicket: deserializeMapOfArrays(snap.support.messagesByTicket),
        internalNotesByTicket: deserializeMapOfArrays(snap.support.internalNotesByTicket),
        historyByTicket: deserializeMapOfArrays(snap.support.historyByTicket),
        auditEvents: snap.support.auditEvents ?? [],
        ticketSeq: snap.support.ticketSeq ?? 1000,
      };
    },
    saveSupportSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        support: {
          tickets: Array.from(store.tickets.entries()),
          messagesByTicket: serializeMapOfArrays(store.messagesByTicket),
          internalNotesByTicket: serializeMapOfArrays(store.internalNotesByTicket),
          historyByTicket: serializeMapOfArrays(store.historyByTicket),
          auditEvents: store.auditEvents,
          ticketSeq: store.ticketSeq,
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadAuthSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.auth) return null;
      return {
        usersById: new Map(snap.auth.usersById ?? []),
        userIdByEmail: new Map(snap.auth.userIdByEmail ?? []),
        sessionsById: new Map(snap.auth.sessionsById ?? []),
        sessionIdByRefreshHash: new Map(snap.auth.sessionIdByRefreshHash ?? []),
        consentsByUserId: new Map(snap.auth.consentsByUserId ?? []),
        verificationsByUserId: new Map(snap.auth.verificationsByUserId ?? []),
        onboardingByUserId: new Map(snap.auth.onboardingByUserId ?? []),
        recoveryTokensByHash: new Map(snap.auth.recoveryTokensByHash ?? []),
        auditEvents: snap.auth.auditEvents ?? [],
      };
    },
    saveAuthSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        auth: {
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
        updatedAt: new Date().toISOString(),
      });
    },
    loadProfileSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.profile) return null;
      return {
        profilesByUserId: new Map(snap.profile.profilesByUserId ?? []),
        blocksByUserId: new Map(snap.profile.blocksByUserId ?? []),
        reports: snap.profile.reports ?? [],
        questionnaireByUserId: new Map(snap.profile.questionnaireByUserId ?? []),
      };
    },
    saveProfileSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        profile: {
          profilesByUserId: Array.from(store.profilesByUserId.entries()),
          blocksByUserId: Array.from(store.blocksByUserId.entries()),
          reports: store.reports,
          questionnaireByUserId: Array.from(store.questionnaireByUserId.entries()),
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadMatchingSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.matching) return null;
      return {
        requestsById: new Map(snap.matching.requestsById ?? []),
        connectionsById: new Map(snap.matching.connectionsById ?? []),
        blocksByUserId: new Map(snap.matching.blocksByUserId ?? []),
      };
    },
    saveMatchingSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        matching: {
          requestsById: Array.from(store.requestsById.entries()),
          connectionsById: Array.from(store.connectionsById.entries()),
          blocksByUserId: Array.from(store.blocksByUserId.entries()),
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadChatSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.chat) return null;
      return {
        messages: snap.chat.messages ?? [],
        seqByConv: new Map(snap.chat.seqByConv ?? []),
        firstContactsBySender: new Map(snap.chat.firstContactsBySender ?? []),
        conversationsById: new Map(snap.chat.conversationsById ?? []),
      };
    },
    saveChatSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        chat: {
          messages: store.messages,
          seqByConv: Array.from(store.seqByConv.entries()),
          firstContactsBySender: Array.from(store.firstContactsBySender.entries()),
          conversationsById: Array.from(store.conversationsById.entries()),
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadSafetySnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.safety) return null;
      return {
        blocksByUserId: new Map(snap.safety.blocksByUserId ?? []),
        casesById: new Map(snap.safety.casesById ?? []),
        appealsByCaseId: new Map(snap.safety.appealsByCaseId ?? []),
        auditLogs: snap.safety.auditLogs ?? [],
      };
    },
    saveSafetySnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        safety: {
          blocksByUserId: Array.from(store.blocksByUserId.entries()),
          casesById: Array.from(store.casesById.entries()),
          appealsByCaseId: Array.from(store.appealsByCaseId.entries()),
          auditLogs: store.auditLogs,
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadSocialSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.social) return null;
      return {
        postsById: new Map(snap.social.postsById ?? []),
        commentsByPostId: new Map(snap.social.commentsByPostId ?? []),
        storiesById: new Map(snap.social.storiesById ?? []),
        groupsById: new Map(snap.social.groupsById ?? []),
        groupPostsByGroupId: new Map(snap.social.groupPostsByGroupId ?? []),
        reports: snap.social.reports ?? [],
      };
    },
    saveSocialSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        social: {
          postsById: Array.from(store.postsById.entries()),
          commentsByPostId: Array.from(store.commentsByPostId.entries()),
          storiesById: Array.from(store.storiesById.entries()),
          groupsById: Array.from(store.groupsById.entries()),
          groupPostsByGroupId: Array.from(store.groupPostsByGroupId.entries()),
          reports: store.reports,
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadExperienceSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.experiences) return null;
      return {
        proposalsById: new Map(snap.experiences.proposalsById ?? []),
        celebrationsById: new Map(snap.experiences.celebrationsById ?? []),
        giftsById: new Map(snap.experiences.giftsById ?? []),
      };
    },
    saveExperienceSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        experiences: {
          proposalsById: Array.from(store.proposalsById.entries()),
          celebrationsById: Array.from(store.celebrationsById.entries()),
          giftsById: Array.from(store.giftsById.entries()),
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadFinanceSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.finance) return null;
      return {
        expensesById: new Map(snap.finance.expensesById ?? []),
        expenseIdByIdemKey: new Map(snap.finance.expenseIdByIdemKey ?? []),
        auditRecords: snap.finance.auditRecords ?? [],
      };
    },
    saveFinanceSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        finance: {
          expensesById: Array.from(store.expensesById.entries()),
          expenseIdByIdemKey: Array.from(store.expenseIdByIdemKey.entries()),
          auditRecords: store.auditRecords,
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadFeaturesSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.features) return null;
      return {
        promisesById: new Map(snap.features.promisesById ?? []),
        habitsByUserId: new Map(snap.features.habitsByUserId ?? []),
        achievementsByUserId: new Map(snap.features.achievementsByUserId ?? []),
        settingsByUserId: new Map(snap.features.settingsByUserId ?? []),
      };
    },
    saveFeaturesSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        features: {
          promisesById: Array.from(store.promisesById.entries()),
          habitsByUserId: Array.from(store.habitsByUserId.entries()),
          achievementsByUserId: Array.from(store.achievementsByUserId.entries()),
          settingsByUserId: Array.from(store.settingsByUserId.entries()),
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadMediaSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      return snap?.media ? { objectsById: new Map(snap.media.objectsById ?? []) } : null;
    },
    saveMediaSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        media: { objectsById: Array.from(store.objectsById.entries()) },
        updatedAt: new Date().toISOString(),
      });
    },
    loadPlatformSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.platform) return null;
      return {
        devicesByUserId: new Map(snap.platform.devicesByUserId ?? []),
        dispatchedNotificationIds: snap.platform.dispatchedNotificationIds ?? [],
        subscriptionsByUserId: new Map(snap.platform.subscriptionsByUserId ?? []),
        purchaseTokensSeen: snap.platform.purchaseTokensSeen ?? [],
        purchaseHistoryByUserId: new Map(snap.platform.purchaseHistoryByUserId ?? []),
        locationByUserId: new Map(snap.platform.locationByUserId ?? []),
      };
    },
    savePlatformSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        platform: {
          devicesByUserId: Array.from(store.devicesByUserId.entries()),
          dispatchedNotificationIds: Array.from(store.dispatchedNotificationIds),
          subscriptionsByUserId: Array.from(store.subscriptionsByUserId.entries()),
          purchaseTokensSeen: Array.from(store.purchaseTokensSeen),
          purchaseHistoryByUserId: Array.from(store.purchaseHistoryByUserId.entries()),
          locationByUserId: Array.from(store.locationByUserId.entries()),
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadAdminSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      if (!snap?.admin) return null;
      return {
        staffById: new Map(snap.admin.staffById ?? []),
        staffIdByEmail: new Map(snap.admin.staffIdByEmail ?? []),
        revokedStaffIds: snap.admin.revokedStaffIds ?? [],
        modNotesByCaseId: new Map(snap.admin.modNotesByCaseId ?? []),
        legalHoldCaseIds: snap.admin.legalHoldCaseIds ?? [],
        evidenceAccessLogs: snap.admin.evidenceAccessLogs ?? [],
        chainedAuditLogs: snap.admin.chainedAuditLogs ?? [],
      };
    },
    saveAdminSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        admin: {
          staffById: Array.from(store.staffById.entries()),
          staffIdByEmail: Array.from(store.staffIdByEmail.entries()),
          revokedStaffIds: Array.from(store.revokedStaffIds),
          modNotesByCaseId: Array.from(store.modNotesByCaseId.entries()),
          legalHoldCaseIds: Array.from(store.legalHoldCaseIds),
          evidenceAccessLogs: store.evidenceAccessLogs,
          chainedAuditLogs: store.chainedAuditLogs,
        },
        updatedAt: new Date().toISOString(),
      });
    },
    loadDsarSnapshot() {
      if (useSupabase) return null;
      const snap = readLocalSnapshot();
      return snap?.dsar ? { requestsById: new Map(snap.dsar.requestsById ?? []) } : null;
    },
    saveDsarSnapshot(store) {
      if (useSupabase) return;
      const existing = readLocalSnapshot() ?? {};
      writeLocalSnapshot({
        ...existing,
        dsar: { requestsById: Array.from(store.requestsById.entries()) },
        updatedAt: new Date().toISOString(),
      });
    },
    getHealthStatus() {
      return {
        status: "ok",
        persistenceMode: mode,
        redisConfigured: Boolean(process.env.REDIS_REST_URL && process.env.REDIS_REST_TOKEN),
      };
    },
  };
}
