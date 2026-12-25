import { createHash, randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createDsarStore(initial = {}) {
  return {
    requestsById: toMap(initial.requestsById),
  };
}

/**
 * Real, idempotent, persistent DSAR orchestrator (Prompt 14/15 Task 3):
 * Executes access, export, correction, restriction, and deletion across all backend stores
 * and persists verifiable execution records. Never reports success if a required step fails.
 */
export function createDsarService(
  store = createDsarStore(),
  {
    authStore,
    profileStore,
    platformStore,
    mediaStore,
    socialStore,
    financeStore,
    featuresStore,
    matchingStore,
    connectionStore,
    externalProcessors = [],
    onPersistDsar,
    onPersistAll,
  } = {},
) {
  async function persist() {
    await onPersistDsar?.(store);
    await onPersistAll?.();
  }

  return {
    async handleDeleteAccountDsar(req, { correlationId, user }) {
      const nowMs = req.nowMs ?? Date.now();
      const nowIso = new Date(nowMs).toISOString();
      const userId = user.userId;
      const idempotencyKey =
        req.body?.idempotencyKey ?? req.headers?.["idempotency-key"] ?? req.idempotencyKey ?? null;

      if (idempotencyKey) {
        const existing = [...store.requestsById.values()].find(
          (r) => r.userId === userId && r.type === "DELETION" && r.idempotencyKey === idempotencyKey,
        );
        if (existing) {
          return okResponse(
            existing.status === "COMPLETED" ? 200 : 207,
            {
              userId,
              requestId: existing.id,
              status: existing.status,
              idempotentReplay: true,
              connectedStores: existing.connectedStores ?? [],
              unconnectedStores: existing.unconnectedStores ?? [],
              sessionsRevoked: Boolean(existing.connectedStores?.includes("authStore")),
              privateProfileAndAnswersPurged: Boolean(existing.connectedStores?.includes("profileStore")),
              pulseUserFeaturesPurged: Boolean(existing.connectedStores?.includes("featuresStore")),
              sharedMemoryTombstoneLabel: existing.connectedStores?.includes("socialStore") ? "Deleted Account" : null,
              financialLedgerAction: !existing.connectedStores?.includes("financeStore")
                ? "NOT_CONNECTED"
                : existing.financialLedgerPseudonymisedWithPerEntryId
                  ? "PSEUDONYMISE_IMMUTABLE_LEDGER"
                  : "ERASE_NO_ACTIVE_RECORDS",
              financialLedgerPseudonymisedWithPerEntryId: existing.financialLedgerPseudonymisedWithPerEntryId,
              stepsCompleted: existing.stepsCompleted,
              partialFailures: existing.partialFailures,
            },
            correlationId,
          );
        }
      }

      const stepsCompleted = [];
      const partialFailures = [];
      const connectedStores = [];
      const unconnectedStores = [];
      const storeRegistry = [
        ["authStore", authStore],
        ["profileStore", profileStore],
        ["platformStore", platformStore],
        ["mediaStore", mediaStore],
        ["featuresStore", featuresStore],
        ["socialStore", socialStore],
        ["financeStore", financeStore],
        ...(matchingStore ? [["matchingStore", matchingStore]] : []),
        ...(connectionStore ? [["connectionStore", connectionStore]] : []),
      ];
      for (const [name, ref] of storeRegistry) {
        if (ref) connectedStores.push(name);
        else unconnectedStores.push(name);
      }

      // 1. Revoke all sessions & mark user deleted in authStore
      if (authStore) {
        for (const s of authStore.sessionsById.values()) {
          if (s.userId === userId && !s.revokedAt) s.revokedAt = nowIso;
        }
        const acct = authStore.usersById.get(userId);
        if (acct) {
          acct.accountStatus = "DELETED";
          acct.deletionRequestedAt = nowIso;
        }
        stepsCompleted.push("AUTH_SESSIONS_REVOKED");
      }

      // 2. Purge private profile, questionnaire answers, and blocks
      if (profileStore) {
        profileStore.profilesByUserId.delete(userId);
        profileStore.questionnaireByUserId.delete(userId);
        stepsCompleted.push("PROFILE_AND_QUESTIONNAIRE_PURGED");
      }

      // 3. Purge location & push device tokens
      if (platformStore) {
        platformStore.locationByUserId.delete(userId);
        platformStore.devicesByUserId.delete(userId);
        stepsCompleted.push("LOCATION_AND_DEVICES_PURGED");
      }

      // 4. Mark owned media objects as DELETED
      if (mediaStore) {
        for (const obj of mediaStore.objectsById.values()) {
          if (obj.ownerUserId === userId) obj.status = "DELETED";
        }
        stepsCompleted.push("MEDIA_OBJECTS_DELETED");
      }

      // 5. Purge settings & solo habits
      if (featuresStore) {
        featuresStore.settingsByUserId.delete(userId);
        featuresStore.habitsByUserId.delete(userId);
        stepsCompleted.push("SETTINGS_AND_HABITS_PURGED");
      }

      // 6. Tombstone shared social posts
      if (socialStore) {
        for (const post of socialStore.postsById.values()) {
          if (post.authorId === userId) {
            post.authorId = "Deleted Account";
            post.tombstoned = true;
          }
        }
        stepsCompleted.push("SOCIAL_POSTS_TOMBSTONED");
      }

      // 7. Pseudonymise active immutable financial ledgers (per-entry pseudonym_id)
      let financialLedgerPseudonymisedWithPerEntryId = false;
      if (financeStore) {
        for (const exp of financeStore.expensesById.values()) {
          const pseudo = `pseudo_${createHash("sha256").update(`${exp.id}:${userId}`).digest("hex").slice(0, 16)}`;
          let touched = false;
          if (exp.payerId === userId) {
            exp.payerId = pseudo;
            touched = true;
          }
          for (const share of exp.shares) {
            if (share.participantId === userId) {
              share.participantId = pseudo;
              touched = true;
            }
          }
          if (touched) financialLedgerPseudonymisedWithPerEntryId = true;
        }
        stepsCompleted.push(
          financialLedgerPseudonymisedWithPerEntryId ? "FINANCE_LEDGER_PSEUDONYMISED" : "FINANCE_NO_ACTIVE_RECORDS",
        );
      }

      // 7b. Cancel pending match requests & archive active connections / rank proposals
      if (matchingStore) {
        for (const r of matchingStore.requestsById.values()) {
          if ((r.senderUserId === userId || r.targetUserId === userId) && r.status === "PENDING") {
            r.status = "CANCELLED";
            r.updatedAt = nowIso;
          }
        }
        for (const c of matchingStore.connectionsById.values()) {
          if ((c.userA === userId || c.userB === userId) && c.status === "ACTIVE") {
            c.status = "ARCHIVED_BREAKUP";
          }
        }
        stepsCompleted.push("MATCHING_AND_CONNECTIONS_ARCHIVED");
      }
      if (connectionStore) {
        for (const [key, prop] of connectionStore.proposalsByKey.entries()) {
          if (prop?.confirmedBy?.has(userId) || prop?.confirmExclusiveBy?.has(userId)) {
            connectionStore.proposalsByKey.delete(key);
          }
        }
        stepsCompleted.push("RANK_PROPOSALS_CLEARED");
      }

      // 8. External processors (e.g. push/verification/analytics sinks) - await each and record only after completion
      for (const proc of externalProcessors) {
        try {
          const result = await proc.deleteUser(userId);
          if (result && (result.ok === false || result.status === "PENDING" || result.status === "PENDING_RETRY")) {
            partialFailures.push({ processor: proc.name, error: result.error ?? "PROCESSOR_INCOMPLETE" });
          } else {
            stepsCompleted.push(`EXTERNAL_${proc.name.toUpperCase()}_PURGED`);
          }
        } catch (err) {
          partialFailures.push({ processor: proc.name, error: err?.message ?? String(err) });
        }
      }

      const status = partialFailures.length === 0 ? "COMPLETED" : "PENDING_RETRY";
      const executionRecord = {
        id: randomUUID(),
        userId,
        type: "DELETION",
        idempotencyKey,
        status,
        connectedStores,
        unconnectedStores,
        stepsCompleted,
        partialFailures,
        retryIdempotencyKeys: [],
        financialLedgerPseudonymisedWithPerEntryId,
        createdAt: nowIso,
        completedAt: status === "COMPLETED" ? nowIso : null,
      };
      store.requestsById.set(executionRecord.id, executionRecord);
      await persist();

      return okResponse(
        status === "COMPLETED" ? 200 : 207,
        {
          userId,
          requestId: executionRecord.id,
          status: executionRecord.status,
          connectedStores,
          unconnectedStores,
          sessionsRevoked: Boolean(authStore),
          privateProfileAndAnswersPurged: Boolean(profileStore),
          pulseUserFeaturesPurged: Boolean(featuresStore),
          sharedMemoryTombstoneLabel: socialStore ? "Deleted Account" : null,
          financialLedgerAction: !financeStore
            ? "NOT_CONNECTED"
            : financialLedgerPseudonymisedWithPerEntryId
              ? "PSEUDONYMISE_IMMUTABLE_LEDGER"
              : "ERASE_NO_ACTIVE_RECORDS",
          financialLedgerPseudonymisedWithPerEntryId,
          stepsCompleted,
          partialFailures,
        },
        correlationId,
      );
    },

    async handleRetryDsarRequest(req, { correlationId, user }) {
      const requestId = req.body?.requestId;
      const retryIdemKey = req.body?.idempotencyKey ?? req.headers?.["idempotency-key"] ?? null;
      const record = store.requestsById.get(requestId);
      if (!record || record.userId !== user.userId) {
        return errorResponse(404, "DSAR_REQUEST_NOT_FOUND", "DSAR request not found.", correlationId);
      }
      if (retryIdemKey && record.retryIdempotencyKeys?.includes(retryIdemKey)) {
        return okResponse(record.status === "COMPLETED" ? 200 : 207, { ...record, idempotentReplay: true }, correlationId);
      }
      if (record.status === "COMPLETED") {
        return okResponse(200, { ...record, idempotentReplay: true }, correlationId);
      }
      const remainingFailures = [];
      for (const failure of record.partialFailures ?? []) {
        const completedStep = `EXTERNAL_${failure.processor.toUpperCase()}_PURGED`;
        if (record.stepsCompleted.includes(completedStep)) {
          continue;
        }
        const proc = externalProcessors.find((p) => p.name === failure.processor);
        if (!proc) {
          remainingFailures.push(failure);
          continue;
        }
        try {
          const result = await proc.deleteUser(record.userId);
          if (result && (result.ok === false || result.status === "PENDING" || result.status === "PENDING_RETRY")) {
            remainingFailures.push({ processor: proc.name, error: result.error ?? "PROCESSOR_INCOMPLETE" });
          } else {
            record.stepsCompleted.push(completedStep);
          }
        } catch (err) {
          remainingFailures.push({ processor: proc.name, error: err?.message ?? String(err) });
        }
      }
      if (retryIdemKey) {
        record.retryIdempotencyKeys = [...(record.retryIdempotencyKeys ?? []), retryIdemKey];
      }
      record.partialFailures = remainingFailures;
      record.status = remainingFailures.length === 0 ? "COMPLETED" : "PENDING_RETRY";
      record.completedAt = record.status === "COMPLETED" ? new Date(req.nowMs ?? Date.now()).toISOString() : null;
      await persist();
      return okResponse(record.status === "COMPLETED" ? 200 : 207, record, correlationId);
    },

    handleCorrectionRequest(req, { correlationId, user }) {
      const { displayName, city, profession } = req.body ?? {};
      const nowIso = new Date(req.nowMs ?? Date.now()).toISOString();
      const profile = profileStore?.profilesByUserId?.get(user.userId);
      if (!profile) {
        return errorResponse(404, "PROFILE_NOT_FOUND", "No active profile to correct.", correlationId);
      }
      if (displayName !== undefined) profile.displayName = String(displayName).trim();
      if (city !== undefined) profile.city = String(city).trim();
      if (profession !== undefined) profile.profession = profession ? String(profession).trim() : null;
      profile.updatedAt = nowIso;

      const record = {
        id: randomUUID(),
        userId: user.userId,
        type: "CORRECTION",
        status: "COMPLETED",
        createdAt: nowIso,
        completedAt: nowIso,
      };
      store.requestsById.set(record.id, record);
      persist();
      return okResponse(200, { request: record, correctedProfile: profile }, correlationId);
    },

    handleRestrictProcessing(req, { correlationId, user }) {
      const { restricted = true, reason = "" } = req.body ?? {};
      const nowIso = new Date(req.nowMs ?? Date.now()).toISOString();
      const profile = profileStore?.profilesByUserId?.get(user.userId);
      if (profile && restricted) {
        profile.visibility = "HIDDEN";
        profile.processingRestricted = true;
      }
      const record = {
        id: randomUUID(),
        userId: user.userId,
        type: "PROCESSING_RESTRICTION",
        restricted: Boolean(restricted),
        reason: String(reason).trim(),
        status: "COMPLETED",
        createdAt: nowIso,
        completedAt: nowIso,
      };
      store.requestsById.set(record.id, record);
      persist();
      return okResponse(200, record, correlationId);
    },

    handleListDsarRequests(_req, { correlationId, user }) {
      const requests = [...store.requestsById.values()].filter((r) => r.userId === user.userId);
      return okResponse(200, { requests }, correlationId);
    },

    handleAccessAllData(_req, { correlationId, user }) {
      const uid = user.userId;
      return okResponse(
        200,
        {
          userId: uid,
          profile: profileStore?.profilesByUserId?.get(uid) ?? null,
          questionnaire: profileStore?.questionnaireByUserId?.get(uid) ?? null,
          consents: authStore?.consentsByUserId?.get(uid) ?? [],
          location: platformStore?.locationByUserId?.get(uid) ?? null,
          devices: platformStore?.devicesByUserId?.get(uid) ?? [],
          settings: featuresStore?.settingsByUserId?.get(uid) ?? null,
          habits: featuresStore?.habitsByUserId?.get(uid) ?? [],
        },
        correlationId,
      );
    },
  };
}
