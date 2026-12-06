import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

const ALLOWED_RECURRENCE = new Set(["NONE", "WEEKLY", "EVERY_4_DAYS", "CUSTOM"]);
const ALLOWED_NOTIF_MODES = new Set(["INSTANT", "QUIET", "WHILE_USING_PIK", "SCHEDULED", "PRIORITY", "OFF"]);

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createFeaturesStore(initial = {}) {
  return {
    promisesById: toMap(initial.promisesById),
    habitsByUserId: toMap(initial.habitsByUserId),
    achievementsByUserId: toMap(initial.achievementsByUserId),
    settingsByUserId: toMap(initial.settingsByUserId),
  };
}

export function createRemainingFeaturesService(store = createFeaturesStore(), { onPersist } = {}) {
  function persist() {
    onPersist?.(store);
  }

  function getOrCreateSettings(userId) {
    let s = store.settingsByUserId.get(userId);
    if (!s) {
      s = {
        userId,
        notificationMode: "INSTANT",
        readReceiptsEnabled: true,
        discoverableInFriends: true,
        discoverableInDating: false,
        discoverableInCasual: false,
        accessibility: { highContrast: false, largeText: false, reduceMotion: false },
        updatedAt: new Date().toISOString(),
      };
      store.settingsByUserId.set(userId, s);
    }
    return s;
  }

  return {
    // F-14 Deterministic Relationship Analytics (Zero AI/LLM, Zero Chat Scanning)
    handleGetRelationshipInsights(req, { correlationId, user }) {
      if (req.query?.analyticsConsent !== "true") {
        return errorResponse(403, "CONSENT_REQUIRED", "ANALYTICS_INSIGHTS consent is required.", correlationId);
      }
      const sent = Number(req.query?.viewerSentCount ?? 0);
      const received = Number(req.query?.otherSentCount ?? 0);
      const privateBalanceHint =
        sent < received && received > 0
          ? `Private observation: ${sent} messages sent compared to ${received} received.`
          : null;

      return okResponse(
        200,
        {
          userId: user.userId,
          deterministicOnly: true,
          aiUsed: false,
          privateBalanceHint,
          disclaimer: "Deterministic user-controlled insights only; never diagnoses or predicts relationship success.",
        },
        correlationId,
      );
    },

    // F-15 Promises (create, accept/complete, list with privacy)
    handleCreatePersistentPromise(req, { correlationId, user }) {
      const { title, partnerUserId = null, recurrenceRule = "NONE", userTimezone = "Asia/Kolkata", isPrivate = false } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!String(title ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Promise title is required.", correlationId);
      }
      if (!ALLOWED_RECURRENCE.has(recurrenceRule)) {
        return errorResponse(400, "INVALID_RECURRENCE", "Unsupported recurrence rule.", correlationId);
      }
      const promise = {
        id: randomUUID(),
        creatorId: user.userId,
        partnerUserId,
        title: String(title).trim(),
        recurrenceRule,
        userTimezone,
        isPrivate: Boolean(isPrivate),
        status: partnerUserId ? "PROPOSED" : "ACTIVE",
        completed: false,
        createdAt: new Date(nowMs).toISOString(),
      };
      store.promisesById.set(promise.id, promise);
      persist();
      return okResponse(201, promise, correlationId);
    },

    handleRespondPromise(req, { correlationId, user }) {
      const { promiseId, action } = req.body ?? {};
      const promise = store.promisesById.get(promiseId);
      if (!promise) return errorResponse(404, "PROMISE_NOT_FOUND", "Promise not found.", correlationId);
      if (promise.creatorId !== user.userId && promise.partnerUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Not a participant in this promise.", correlationId);
      }
      if (action === "ACCEPT") {
        if (promise.partnerUserId && promise.partnerUserId !== user.userId) {
          return errorResponse(403, "FORBIDDEN", "Only invited partner can accept.", correlationId);
        }
        promise.status = "ACTIVE";
      } else if (action === "COMPLETE") {
        promise.status = "COMPLETED";
        promise.completed = true;
      } else {
        return errorResponse(400, "INVALID_ACTION", "action must be ACCEPT or COMPLETE.", correlationId);
      }
      persist();
      return okResponse(200, promise, correlationId);
    },

    handleListPromises(_req, { correlationId, user }) {
      const promises = [...store.promisesById.values()].filter(
        (p) => p.creatorId === user.userId || (!p.isPrivate && p.partnerUserId === user.userId),
      );
      return okResponse(200, { promises }, correlationId);
    },

    // F-15 Self-Care Solo Mode Habits & Achievements
    handleLogHabit(req, { correlationId, user }) {
      const { title } = req.body ?? {};
      if (!String(title ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Habit title is required.", correlationId);
      }
      const list = store.habitsByUserId.get(user.userId) ?? [];
      const habit = {
        id: randomUUID(),
        title: String(title).trim(),
        completedCount: 1,
        nonPunitiveNotice: "Solo Mode tracks gentle reflection without streak penalties.",
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      list.push(habit);
      store.habitsByUserId.set(user.userId, list);

      const badges = store.achievementsByUserId.get(user.userId) ?? [];
      if (!badges.some((b) => b.code === "FIRST_SELFCARE_STEP")) {
        badges.push({
          code: "FIRST_SELFCARE_STEP",
          title: "Mindful Beginning",
          earnedAt: new Date(req.nowMs ?? Date.now()).toISOString(),
        });
        store.achievementsByUserId.set(user.userId, badges);
      }
      persist();
      return okResponse(201, { habit, achievements: badges }, correlationId);
    },

    handleListSelfCareAndAchievements(_req, { correlationId, user }) {
      return okResponse(
        200,
        {
          habits: store.habitsByUserId.get(user.userId) ?? [],
          achievements: store.achievementsByUserId.get(user.userId) ?? [],
        },
        correlationId,
      );
    },

    // Settings, Accessibility & DSAR Data Export
    handleGetSettings(_req, { correlationId, user }) {
      return okResponse(200, getOrCreateSettings(user.userId), correlationId);
    },

    handleUpdateSettings(req, { correlationId, user }) {
      const body = req.body ?? {};
      const settings = getOrCreateSettings(user.userId);
      if (body.notificationMode !== undefined) {
        if (!ALLOWED_NOTIF_MODES.has(body.notificationMode)) {
          return errorResponse(400, "INVALID_NOTIFICATION_MODE", "Unsupported notificationMode.", correlationId);
        }
        settings.notificationMode = body.notificationMode;
      }
      if (body.readReceiptsEnabled !== undefined) settings.readReceiptsEnabled = Boolean(body.readReceiptsEnabled);
      if (body.discoverableInFriends !== undefined) settings.discoverableInFriends = Boolean(body.discoverableInFriends);
      if (body.discoverableInDating !== undefined) settings.discoverableInDating = Boolean(body.discoverableInDating);
      if (body.discoverableInCasual !== undefined) settings.discoverableInCasual = Boolean(body.discoverableInCasual);
      if (body.accessibility && typeof body.accessibility === "object") {
        settings.accessibility = { ...settings.accessibility, ...body.accessibility };
      }
      settings.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      persist();
      return okResponse(200, settings, correlationId);
    },

    handleExportDsarData(_req, { correlationId, user }) {
      return okResponse(
        200,
        {
          exportedAt: new Date().toISOString(),
          userId: user.userId,
          settings: getOrCreateSettings(user.userId),
          habits: store.habitsByUserId.get(user.userId) ?? [],
          achievements: store.achievementsByUserId.get(user.userId) ?? [],
          promises: [...store.promisesById.values()].filter((p) => p.creatorId === user.userId),
        },
        correlationId,
      );
    },
  };
}
