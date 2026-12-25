import http from "node:http";
import { gzipSync } from "node:zlib";
import { pathToFileURL } from "node:url";
import { randomUUID } from "node:crypto";
import { errorResponse, okResponse, SlidingWindowRateLimiter, withZeroTrustGuard } from "./middleware.mjs";
import { handleDiscoveryQuery } from "./discovery.mjs";
import { createChatRelay, createChatStore } from "./chat.mjs";
import { createFinanceService, createFinanceStore, handleBreakupSettlement } from "./finance.mjs";
import { createSafetyService, createSafetyStore, handleModerationDecision } from "./moderation.mjs";
import { createConnectionRankService, createConnectionStore } from "./connection.mjs";
import { createDsarService, createDsarStore } from "./dsar.mjs";
import { RedisRestRateLimiter } from "./rateLimiter.mjs";
import { createSupportService, createSupportStore } from "./support.mjs";
import { handleEvaluateEligibility } from "./eligibility.mjs";
import { createExperienceService, createExperienceStore, handleCreateExperienceSession } from "./experiences.mjs";
import { createFeaturesStore, createRemainingFeaturesService } from "./remaining_features.mjs";
import { createMediaService, createMediaStore } from "./media.mjs";
import { createRealtimeService, createRealtimeStore } from "./realtime.mjs";
import { createPlatformServices, createPlatformStore } from "./platform_services.mjs";
import { createAdminOpsService, createAdminStore } from "./admin_ops.mjs";
import { ADMIN_CONSOLE_HTML } from "./admin_console_html.mjs";
import { createMetricsRegistry, resolveEnvironmentConfig, validateDeploymentConfig } from "./observability_resilience.mjs";
import { createPersistenceRepository } from "./db.mjs";
import { TransactionalOutboxWorker } from "./outboxWorker.mjs";
import { createAuthService, createAuthStore } from "./auth.mjs";
import { createProfileService, createProfileStore } from "./profile.mjs";
import { createMatchingService, createMatchingStore } from "./matching.mjs";
import { createSocialService, createSocialStore } from "./social.mjs";

const MAX_BODY_BYTES = 1_048_576; // 1 MiB

function parseJsonBody(req) {
  return new Promise((resolve, reject) => {
    let total = 0;
    const chunks = [];
    req.on("data", (chunk) => {
      total += chunk.length;
      if (total > MAX_BODY_BYTES) {
        reject(new Error("PAYLOAD_TOO_LARGE"));
        req.destroy();
        return;
      }
      chunks.push(chunk);
    });
    req.on("end", () => {
      if (chunks.length === 0) return resolve({});
      try {
        resolve(JSON.parse(Buffer.concat(chunks).toString("utf8")));
      } catch {
        reject(new Error("INVALID_JSON"));
      }
    });
    req.on("error", reject);
  });
}

function sendJson(res, responseObj, corsOrigin, req = null) {
  const jsonText = responseObj.body === null ? "" : JSON.stringify(responseObj.body);
  const acceptEncoding = String(req?.headers?.["accept-encoding"] ?? "");
  const shouldGzip = jsonText.length >= 1024 && /\bgzip\b/i.test(acceptEncoding);
  const payload = shouldGzip ? gzipSync(Buffer.from(jsonText, "utf8")) : jsonText;
  const headers = {
    "Content-Type": "application/json; charset=utf-8",
    "Access-Control-Allow-Origin": corsOrigin,
    "Access-Control-Allow-Headers": "Authorization, Content-Type, X-Correlation-Id, Idempotency-Key",
    "Access-Control-Allow-Methods": "GET, POST, PUT, PATCH, DELETE, OPTIONS",
    "X-Content-Type-Options": "nosniff",
    "X-Frame-Options": "DENY",
    "Referrer-Policy": "no-referrer",
    "Cache-Control": "no-store",
    ...(shouldGzip ? { "Content-Encoding": "gzip", Vary: "Accept-Encoding" } : {}),
    ...(responseObj.headers ?? {}),
  };
  res.writeHead(responseObj.status, headers);
  res.end(payload);
}

/**
 * Production-structured HTTP server for /api/v1/* (REM-011).
 */
export function createPikHttpServer({
  env = process.env,
  jwtSecret = env.SUPABASE_JWT_SECRET,
  corsOrigin = env.PIK_CORS_ORIGIN ?? "https://app.pik.internal",
  rateLimiter = env.REDIS_REST_URL && env.REDIS_REST_TOKEN
    ? new RedisRestRateLimiter({ restUrl: env.REDIS_REST_URL, restToken: env.REDIS_REST_TOKEN, maxRequests: 60, windowMs: 60_000 })
    : new SlidingWindowRateLimiter(60, 60_000),
  repository = createPersistenceRepository({ env }),
  allowVerificationWebhook = false,
  allowTestBillingWebhook = false,
  smsOtpProvider = undefined,
  kycProvider = undefined,
  s3Storage = undefined,
} = {}) {
  const envConfig = validateDeploymentConfig(env);
  const initialSafety = repository.loadSafetySnapshot?.() ?? null;
  const safetyStore = createSafetyStore(initialSafety ?? undefined);
  const safety = createSafetyService(safetyStore, {
    onPersist: (store) => repository.saveSafetySnapshot?.(store),
  });
  const initialChat = repository.loadChatSnapshot?.() ?? null;
  const chatStore = createChatStore(initialChat ?? undefined);
  const chatRelay = createChatRelay(chatStore, {
    onPersist: (store) => repository.saveChatSnapshot?.(store),
    isBlockedBetween: safety.isBlockedBetween,
  });
  const initialSocial = repository.loadSocialSnapshot?.() ?? null;
  const socialStore = createSocialStore(initialSocial ?? undefined);
  const social = createSocialService(socialStore, {
    onPersist: (store) => repository.saveSocialSnapshot?.(store),
    isBlockedBetween: safety.isBlockedBetween,
  });
  const initialExp = repository.loadExperienceSnapshot?.() ?? null;
  const experienceStore = createExperienceStore(initialExp ?? undefined);
  const experiences = createExperienceService(experienceStore, {
    onPersist: (store) => repository.saveExperienceSnapshot?.(store),
  });
  const initialFin = repository.loadFinanceSnapshot?.() ?? null;
  const financeStore = createFinanceStore(initialFin ?? undefined);
  const finance = createFinanceService(financeStore, {
    onPersist: (store) => repository.saveFinanceSnapshot?.(store),
  });
  const initialFeatures = repository.loadFeaturesSnapshot?.() ?? null;
  const featuresStore = createFeaturesStore(initialFeatures ?? undefined);
  const features = createRemainingFeaturesService(featuresStore, {
    onPersist: (store) => repository.saveFeaturesSnapshot?.(store),
  });
  const mediaStore = createMediaStore(repository.loadMediaSnapshot?.() ?? undefined);
  const media = createMediaService(mediaStore, {
    env,
    s3Storage,
    onPersist: (store) => repository.saveMediaSnapshot?.(store),
  });
  const realtimeStore = createRealtimeStore(repository.loadRealtimeSnapshot?.() ?? undefined);
  const realtime = createRealtimeService(realtimeStore, {
    onPersist: (store) => repository.saveRealtimeSnapshot?.(store),
  });
  const platformStore = createPlatformStore(repository.loadPlatformSnapshot?.() ?? undefined);
  const platform = createPlatformServices(platformStore, {
    allowTestBillingWebhook,
    isBlockedBetween: safety.isBlockedBetween,
    getNotificationMode: (uid) => featuresStore.settingsByUserId.get(uid)?.notificationMode ?? "INSTANT",
    onPersist: (store) => repository.savePlatformSnapshot?.(store),
  });
  const initialSupport = repository.loadSupportSnapshot();
  const supportStore = createSupportStore(initialSupport ?? undefined);
  const support = createSupportService(supportStore, {
    onPersist: (store) => repository.saveSupportSnapshot(store),
  });
  const adminStore = createAdminStore(repository.loadAdminSnapshot?.() ?? undefined);
  const adminOps = createAdminOpsService(adminStore, {
    safetyStore,
    supportStore,
    jwtSecret: jwtSecret || "pik-local-dev-jwt-secret-change-in-prod",
    onPersist: (store) => repository.saveAdminSnapshot?.(store),
    onPersistSafety: (store) => repository.saveSafetySnapshot?.(store),
    onPersistSupport: (store) => repository.saveSupportSnapshot?.(store),
  });
  const initialAuth = repository.loadAuthSnapshot?.() ?? null;
  const authStore = createAuthStore(initialAuth ?? undefined);
  const auth = createAuthService(authStore, {
    jwtSecret: jwtSecret || "pik-local-dev-jwt-secret-change-in-prod",
    env,
    allowVerificationWebhook,
    smsOtpProvider,
    kycProvider,
    onPersist: (store) => repository.saveAuthSnapshot?.(store),
  });
  const initialProfile = repository.loadProfileSnapshot?.() ?? null;
  const profileStore = createProfileStore(initialProfile ?? undefined);
  const profile = createProfileService(profileStore, {
    isBlockedBetween: safety.isBlockedBetween,
    onBlockUser: (blockerId, targetId, nowMs) => safety.recordBlock(blockerId, targetId, nowMs),
    onReportProfile: (report, nowMs) =>
      safety.recordReport(
        {
          reporterUserId: report.reporterUserId,
          targetUserId: report.targetUserId,
          category: report.reason,
          description: report.details,
        },
        nowMs,
      ),
    onPersist: (store) => repository.saveProfileSnapshot?.(store),
  });
  const initialMatching = repository.loadMatchingSnapshot?.() ?? null;
  const matchingStore = createMatchingStore(initialMatching ?? undefined);
  const matching = createMatchingService(matchingStore, {
    isBlockedBetween: safety.isBlockedBetween,
    onPersist: (store) => repository.saveMatchingSnapshot?.(store),
  });
  const connectionStore = createConnectionStore(repository.loadConnectionSnapshot?.() ?? undefined);
  const connectionRanks = createConnectionRankService(connectionStore, {
    onPersist: (store) => repository.saveConnectionSnapshot?.(store),
  });
  const dsarStore = createDsarStore(repository.loadDsarSnapshot?.() ?? undefined);
  const metrics = createMetricsRegistry();
  const outboxEvents = [];
  const outboxWorker = new TransactionalOutboxWorker({
    fetchPendingEvents: async (batchSize = 50) =>
      outboxEvents.filter((evt) => !evt.publishedAt).slice(0, batchSize),
    publishEvent: async (evt) => {
      realtime.handlePublishEvent(
        {
          body: {
            eventId: evt.id,
            channel: evt.channel ?? "system.outbox",
            type: evt.eventType,
            payload: evt.payload ?? {},
          },
        },
        { correlationId: evt.id, user: { userId: "system-outbox" } },
      );
    },
    markPublished: async (id) => {
      const entry = outboxEvents.find((e) => e.id === id);
      if (entry) entry.publishedAt = new Date().toISOString();
    },
    markFailed: async (id, reason) => {
      const entry = outboxEvents.find((e) => e.id === id);
      if (entry) {
        entry.attempts = (entry.attempts ?? 0) + 1;
        entry.lastError = reason;
      }
    },
  });
  function enqueueOutboxEvent({ eventType, channel = "system.outbox", payload = {} }) {
    const evt = {
      id: randomUUID(),
      eventType,
      channel,
      payload,
      createdAt: new Date().toISOString(),
      publishedAt: null,
      attempts: 0,
      lastError: null,
    };
    outboxEvents.push(evt);
    if (outboxEvents.length > 2000) outboxEvents.splice(0, outboxEvents.length - 2000);
    return evt;
  }
  const dsar = createDsarService(dsarStore, {
    authStore,
    profileStore,
    platformStore,
    mediaStore,
    socialStore,
    financeStore,
    featuresStore,
    matchingStore,
    connectionStore,
    onPersistDsar: (store) => repository.saveDsarSnapshot?.(store),
    onPersistAll: async () => {
      const saves = [
        repository.saveAuthSnapshot?.(authStore),
        repository.saveProfileSnapshot?.(profileStore),
        repository.savePlatformSnapshot?.(platformStore),
        repository.saveMediaSnapshot?.(mediaStore),
        repository.saveSocialSnapshot?.(socialStore),
        repository.saveFinanceSnapshot?.(financeStore),
        repository.saveFeaturesSnapshot?.(featuresStore),
        repository.saveMatchingSnapshot?.(matchingStore),
        repository.saveConnectionSnapshot?.(connectionStore),
      ].filter(Boolean);
      await Promise.all(saves);
    },
  });

  function mergeStoreSnapshot(target, snapshot) {
    if (!snapshot || !target) return;
    for (const [k, v] of Object.entries(snapshot)) {
      if (v instanceof Map && target[k] instanceof Map) {
        target[k].clear();
        for (const [mk, mv] of v.entries()) target[k].set(mk, mv);
      } else if (target[k] instanceof Set && (v instanceof Set || Array.isArray(v))) {
        target[k].clear();
        for (const item of v) target[k].add(item);
      } else if (Array.isArray(v) && Array.isArray(target[k])) {
        target[k].length = 0;
        target[k].push(...v);
      } else if (v !== undefined) {
        target[k] = v;
      }
    }
  }

  function hydrateStoresFromRepository() {
    mergeStoreSnapshot(safetyStore, repository.loadSafetySnapshot?.());
    mergeStoreSnapshot(chatStore, repository.loadChatSnapshot?.());
    mergeStoreSnapshot(socialStore, repository.loadSocialSnapshot?.());
    mergeStoreSnapshot(experienceStore, repository.loadExperienceSnapshot?.());
    mergeStoreSnapshot(financeStore, repository.loadFinanceSnapshot?.());
    mergeStoreSnapshot(featuresStore, repository.loadFeaturesSnapshot?.());
    mergeStoreSnapshot(mediaStore, repository.loadMediaSnapshot?.());
    mergeStoreSnapshot(platformStore, repository.loadPlatformSnapshot?.());
    mergeStoreSnapshot(supportStore, repository.loadSupportSnapshot?.());
    mergeStoreSnapshot(adminStore, repository.loadAdminSnapshot?.());
    mergeStoreSnapshot(authStore, repository.loadAuthSnapshot?.());
    mergeStoreSnapshot(profileStore, repository.loadProfileSnapshot?.());
    mergeStoreSnapshot(matchingStore, repository.loadMatchingSnapshot?.());
    mergeStoreSnapshot(connectionStore, repository.loadConnectionSnapshot?.());
    mergeStoreSnapshot(realtimeStore, repository.loadRealtimeSnapshot?.());
    mergeStoreSnapshot(dsarStore, repository.loadDsarSnapshot?.());
  }

  let hydrationError = null;
  const hydrationPromise = repository.hydrate
    ? repository.hydrate().then(
        (res) => {
          hydrateStoresFromRepository();
          return res;
        },
        (err) => {
          hydrationError = err;
          throw err;
        },
      )
    : Promise.resolve({ hydrated: true });

  function guardWithActiveSession(handler) {
    return withZeroTrustGuard(
      (req, ctx) => {
        const sid = ctx.user?.claims?.sid;
        if (sid && !auth.isSessionActive(sid)) {
          return errorResponse(401, "SESSION_REVOKED", "Session has been revoked or expired.", ctx.correlationId);
        }
        return handler(req, ctx);
      },
      { rateLimiter, jwtSecret },
    );
  }

  const routes = new Map([
    ["POST /api/v1/auth/register", (req) => auth.handleRegister(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["POST /api/v1/auth/login", (req) => auth.handleLogin(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["POST /api/v1/auth/otp/request", (req) => auth.handleRequestOtp(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["POST /api/v1/auth/otp/verify", (req) => auth.handleVerifyOtp(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["POST /api/v1/auth/refresh", (req) => auth.handleRefreshSession(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["POST /api/v1/auth/recovery/request", (req) => auth.handleRecoveryRequest(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["POST /api/v1/auth/verification/webhook", (req) => auth.handleVerificationWebhook(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["POST /api/v1/auth/logout", guardWithActiveSession(auth.handleLogout)],
    ["GET /api/v1/auth/sessions", guardWithActiveSession(auth.handleListSessions)],
    ["POST /api/v1/auth/sessions/revoke", guardWithActiveSession(auth.handleRevokeSessions)],
    ["POST /api/v1/auth/delete-account", guardWithActiveSession(auth.handleDeleteAccount)],
    ["POST /api/v1/auth/verification/start", guardWithActiveSession(auth.handleStartVerification)],
    ["GET /api/v1/auth/verification/status", guardWithActiveSession(auth.handleGetVerificationStatus)],
    ["POST /api/v1/consents", guardWithActiveSession(auth.handleRecordConsent)],
    ["GET /api/v1/consents", guardWithActiveSession(auth.handleGetConsents)],
    ["POST /api/v1/onboarding/submit", guardWithActiveSession(auth.handleSubmitOnboarding)],
    ["GET /api/v1/profiles/me", guardWithActiveSession(profile.handleGetOwnProfile)],
    ["PUT /api/v1/profiles/me", guardWithActiveSession(profile.handleUpsertOwnProfile)],
    ["GET /api/v1/profiles/view", guardWithActiveSession(profile.handleViewProfile)],
    ["POST /api/v1/profiles/me/photos", guardWithActiveSession(profile.handleAddPhoto)],
    ["POST /api/v1/profiles/me/photos/reorder", guardWithActiveSession(profile.handleReorderPhotos)],
    ["POST /api/v1/profiles/me/photos/delete", guardWithActiveSession(profile.handleDeletePhoto)],
    ["PUT /api/v1/profiles/me/modes", guardWithActiveSession(profile.handleConfigureMode)],
    ["GET /api/v1/questionnaire/next", guardWithActiveSession(profile.handleGetNextQuestion)],
    ["POST /api/v1/questionnaire/responses", guardWithActiveSession(profile.handleSubmitQuestionResponse)],
    ["POST /api/v1/profiles/block", guardWithActiveSession(profile.handleBlockUser)],
    ["POST /api/v1/profiles/report", guardWithActiveSession(profile.handleReportProfile)],
    ["POST /api/v1/matches/requests", guardWithActiveSession(matching.handleSendRequest)],
    ["POST /api/v1/matches/requests/respond", guardWithActiveSession(matching.handleRespondRequest)],
    ["POST /api/v1/matches/requests/cancel", guardWithActiveSession(matching.handleCancelRequest)],
    ["GET /api/v1/matches/requests", guardWithActiveSession(matching.handleListRequests)],
    ["GET /api/v1/matches", guardWithActiveSession(matching.handleListMatches)],
    [
      "POST /api/v1/discovery",
      guardWithActiveSession((req, ctx) => {
        const uid = ctx.user.userId;
        const viewerAccount = authStore.usersById.get(uid);
        const serverBlocked = new Set([
          ...(Array.isArray(req.blockedUserIds) ? req.blockedUserIds : []),
          ...(safetyStore.blocksByUserId.get(uid) ?? []),
        ]);
        for (const [blockerId, list] of safetyStore.blocksByUserId.entries()) {
          if (list.includes(uid)) serverBlocked.add(blockerId);
        }
        const serverConsents = { ...(req.consents ?? {}) };
        const recorded = authStore.consentsByUserId.get(uid) ?? [];
        for (const c of recorded) {
          if (c.consentType) serverConsents[c.consentType] = Boolean(c.granted);
        }
        const enrichedReq = {
          ...req,
          accountStatus: viewerAccount?.accountStatus ?? req.accountStatus,
          blockedUserIds: [...serverBlocked],
          consents: serverConsents,
        };
        return handleDiscoveryQuery(enrichedReq, ctx);
      }),
    ],
    ["POST /api/v1/chat/messages", guardWithActiveSession(chatRelay)],
    ["GET /api/v1/chat/conversations", guardWithActiveSession(chatRelay.handleListConversations)],
    ["GET /api/v1/chat/messages", guardWithActiveSession(chatRelay.handleGetMessages)],
    ["POST /api/v1/chat/messages/status", guardWithActiveSession(chatRelay.handleUpdateDeliveryState)],
    ["POST /api/v1/chat/messages/edit", guardWithActiveSession(chatRelay.handleEditMessage)],
    ["POST /api/v1/chat/messages/react", guardWithActiveSession(chatRelay.handleReactToMessage)],
    ["POST /api/v1/chat/messages/delete", guardWithActiveSession(chatRelay.handleDeleteMessage)],
    ["POST /api/v1/keys/prekeys", guardWithActiveSession(chatRelay.handleUploadPreKeyBundle)],
    ["GET /api/v1/keys/prekeys", guardWithActiveSession(chatRelay.handleFetchPreKeyBundle)],
    ["POST /api/v1/safety/block", guardWithActiveSession(safety.handleBlockUser)],
    ["POST /api/v1/safety/unblock", guardWithActiveSession(safety.handleUnblockUser)],
    ["GET /api/v1/safety/blocks", guardWithActiveSession(safety.handleListBlocks)],
    ["POST /api/v1/safety/reports", guardWithActiveSession(safety.handleCreateReport)],
    ["GET /api/v1/safety/moderation/cases", guardWithActiveSession(safety.handleListCases)],
    ["POST /api/v1/safety/moderation/assign", guardWithActiveSession(safety.handleAssignReviewer)],
    ["POST /api/v1/safety/moderation/decide", guardWithActiveSession(safety.handleDecideCase)],
    ["POST /api/v1/safety/moderation/appeal", guardWithActiveSession(safety.handleSubmitAppeal)],
    ["GET /api/v1/safety/moderation/audit-logs", guardWithActiveSession(safety.handleGetAuditLogs)],
    ["POST /api/v1/safety/check-ins", guardWithActiveSession(safety.handleCreateSafetyCheckIn)],
    ["POST /api/v1/safety/check-ins/confirm", guardWithActiveSession(safety.handleConfirmSafetyCheckIn)],
    ["GET /api/v1/safety/check-ins", guardWithActiveSession(safety.handleListSafetyCheckIns)],
    ["GET /api/v1/search", guardWithActiveSession((req, { correlationId, user }) => {
      const q = String(req.query?.q ?? "").trim().toLowerCase();
      const category = String(req.query?.category ?? "ALL").toUpperCase();
      if (!q) return okResponse(200, { query: q, people: [], posts: [], groups: [] }, correlationId);
      const people = (category === "ALL" || category === "PEOPLE")
        ? [...profileStore.profilesByUserId.values()].filter((p) =>
            p.visibility !== "HIDDEN" &&
            !safety.isBlockedBetween(user.userId, p.userId) &&
            (p.displayName?.toLowerCase().includes(q) ||
              p.username?.toLowerCase().includes(q) ||
              p.profession?.toLowerCase().includes(q) ||
              (p.interests ?? []).some((i) => String(i).toLowerCase().includes(q))),
          )
        : [];
      const posts = (category === "ALL" || category === "POSTS")
        ? [...socialStore.postsById.values()].filter((p) =>
            !p.tombstoned &&
            !safety.isBlockedBetween(user.userId, p.authorId) &&
            (p.body?.toLowerCase().includes(q) || (p.hashtags ?? []).some((h) => String(h).toLowerCase().includes(q))),
          )
        : [];
      const groups = (category === "ALL" || category === "GROUPS")
        ? [...socialStore.groupsById.values()].filter((g) =>
            g.visibility !== "PRIVATE" && (g.name?.toLowerCase().includes(q) || g.topic?.toLowerCase().includes(q)),
          )
        : [];
      return okResponse(200, { query: q, people, posts, groups }, correlationId);
    })],
    ["POST /api/v1/social/posts", guardWithActiveSession(social.handleCreatePost)],
    ["PUT /api/v1/social/posts", guardWithActiveSession(social.handleEditPost)],
    ["POST /api/v1/social/posts/delete", guardWithActiveSession(social.handleDeletePost)],
    ["GET /api/v1/social/feed", guardWithActiveSession(social.handleGetFeed)],
    ["POST /api/v1/social/posts/react", guardWithActiveSession(social.handleReactPost)],
    ["POST /api/v1/social/posts/comments", guardWithActiveSession(social.handleAddComment)],
    ["POST /api/v1/social/stories", guardWithActiveSession(social.handleCreateStory)],
    ["GET /api/v1/social/stories", guardWithActiveSession(social.handleListStories)],
    ["POST /api/v1/social/stories/view", guardWithActiveSession(social.handleViewStory)],
    ["POST /api/v1/social/stories/delete", guardWithActiveSession(social.handleDeleteStory)],
    ["POST /api/v1/social/groups", guardWithActiveSession(social.handleCreateGroup)],
    ["GET /api/v1/social/groups", guardWithActiveSession(social.handleListGroups)],
    ["POST /api/v1/social/groups/join", guardWithActiveSession(social.handleJoinGroup)],
    ["POST /api/v1/social/groups/leave", guardWithActiveSession(social.handleLeaveGroup)],
    ["POST /api/v1/social/groups/invite", guardWithActiveSession(social.handleInviteToGroup)],
    ["POST /api/v1/social/groups/posts", guardWithActiveSession(social.handleCreateGroupPost)],
    ["GET /api/v1/social/groups/posts", guardWithActiveSession(social.handleListGroupPosts)],
    ["POST /api/v1/social/groups/moderate", guardWithActiveSession(social.handleModerateGroup)],
    ["POST /api/v1/finance/breakup-settlement", withZeroTrustGuard(handleBreakupSettlement, { rateLimiter, jwtSecret })],
    ["POST /api/v1/finance/expenses", guardWithActiveSession(finance.handleCreateExpense)],
    ["PUT /api/v1/finance/expenses", guardWithActiveSession(finance.handleEditExpense)],
    ["POST /api/v1/finance/expenses/dispute", guardWithActiveSession(finance.handleDisputeExpense)],
    ["GET /api/v1/finance/expenses", guardWithActiveSession(finance.handleListExpenses)],
    ["GET /api/v1/finance/export", guardWithActiveSession(finance.handleExportLedger)],
    ["POST /api/v1/finance/settlements/confirm", guardWithActiveSession(finance.handleConfirmSettlement)],
    ["POST /api/v1/social/posts/save", guardWithActiveSession(social.handleSavePost)],
    ["GET /api/v1/social/saved", guardWithActiveSession(social.handleListSavedPosts)],
    ["POST /api/v1/social/follow", guardWithActiveSession(social.handleFollowUser)],
    ["GET /api/v1/social/following", guardWithActiveSession(social.handleListFollowing)],
    ["POST /api/v1/experiences/proposals", guardWithActiveSession(experiences.handleCreateProposal)],
    ["POST /api/v1/experiences/proposals/respond", guardWithActiveSession(experiences.handleRespondProposal)],
    ["GET /api/v1/experiences/proposals", guardWithActiveSession(experiences.handleListProposals)],
    ["POST /api/v1/experiences/sessions", guardWithActiveSession(experiences.handleCreateExperienceSession)],
    ["GET /api/v1/experiences/sessions", guardWithActiveSession(experiences.handleListExperienceSessions)],
    ["POST /api/v1/celebrations", guardWithActiveSession(experiences.handleCreateCelebration)],
    ["GET /api/v1/celebrations", guardWithActiveSession(experiences.handleListCelebrations)],
    ["POST /api/v1/celebrations/overlap", guardWithActiveSession(experiences.handleComputeCelebrationOverlap)],
    ["POST /api/v1/gifts", guardWithActiveSession(experiences.handleRecordGift)],
    ["GET /api/v1/gifts", guardWithActiveSession(experiences.handleListGifts)],
    ["GET /api/v1/analytics/insights", guardWithActiveSession(features.handleGetRelationshipInsights)],
    ["POST /api/v1/promises/create", guardWithActiveSession(features.handleCreatePersistentPromise)],
    ["POST /api/v1/promises/respond", guardWithActiveSession(features.handleRespondPromise)],
    ["GET /api/v1/promises", guardWithActiveSession(features.handleListPromises)],
    ["POST /api/v1/selfcare/habits", guardWithActiveSession(features.handleLogHabit)],
    ["GET /api/v1/selfcare", guardWithActiveSession(features.handleListSelfCareAndAchievements)],
    ["GET /api/v1/settings", guardWithActiveSession(features.handleGetSettings)],
    ["PUT /api/v1/settings", guardWithActiveSession(features.handleUpdateSettings)],
    ["GET /api/v1/privacy/dsar/export", guardWithActiveSession(features.handleExportDsarData)],
    ["POST /api/v1/media/upload-url", guardWithActiveSession(media.handleRequestUploadUrl)],
    ["POST /api/v1/media/blob", guardWithActiveSession(media.handleUploadBytes)],
    ["GET /api/v1/media/blob", guardWithActiveSession(media.handleDownloadBlob)],
    ["POST /api/v1/media/complete", guardWithActiveSession(media.handleCompleteUpload)],
    ["GET /api/v1/media/signed-url", guardWithActiveSession(media.handleGetSignedUrl)],
    ["POST /api/v1/media/delete", guardWithActiveSession(media.handleDeleteMedia)],
    ["POST /api/v1/media/cleanup-orphans", guardWithActiveSession(media.handleCleanupOrphans)],
    [
      "GET /api/v1/calls/config",
      guardWithActiveSession((_req, { correlationId }) =>
        okResponse(
          200,
          {
            callsAvailable: envConfig.turnConfigured,
            turnConfigured: envConfig.turnConfigured,
            turnStatus: envConfig.turnStatus,
            iceServers: envConfig.turnConfigured
              ? [{ urls: [env.TURN_SERVER_URL], hasCredentials: true }]
              : [],
            notice: envConfig.turnConfigured
              ? "TURN relay configured."
              : "Audio and video calling is deferred (TURN relay not configured).",
          },
          correlationId,
        ),
      ),
    ],
    ["POST /api/v1/realtime/events", guardWithActiveSession(realtime.handlePublishEvent)],
    ["GET /api/v1/realtime/poll", guardWithActiveSession(realtime.handlePollEvents)],
    ["POST /api/v1/notifications/devices", guardWithActiveSession(platform.handleRegisterDevice)],
    ["POST /api/v1/notifications/devices/revoke", guardWithActiveSession(platform.handleRevokeDevice)],
    ["POST /api/v1/notifications/dispatch", guardWithActiveSession(platform.handleDispatchNotification)],
    ["GET /api/v1/subscriptions/catalog", guardWithActiveSession(platform.handleGetSubscriptionCatalog)],
    ["POST /api/v1/subscriptions/verify-purchase", guardWithActiveSession(platform.handleVerifyPurchase)],
    ["POST /api/v1/subscriptions/manage", guardWithActiveSession(platform.handleManageSubscription)],
    ["PUT /api/v1/location", guardWithActiveSession(platform.handleUpdateLocation)],
    ["DELETE /api/v1/location", guardWithActiveSession(platform.handleDeleteLocation)],
    ["POST /api/v1/admin/auth/login", (req) => adminOps.handleStaffLogin(req, { correlationId: req.headers?.["x-correlation-id"] || randomUUID() })],
    ["GET /api/v1/admin/staff", guardWithActiveSession(adminOps.handleListStaff)],
    ["POST /api/v1/admin/staff/suspend", guardWithActiveSession(adminOps.handleSuspendStaff)],
    ["GET /api/v1/admin/moderation/cases", guardWithActiveSession(adminOps.handleListModerationQueue)],
    ["POST /api/v1/admin/moderation/notes", guardWithActiveSession(adminOps.handleAddModeratorNote)],
    ["GET /api/v1/admin/moderation/evidence", guardWithActiveSession(adminOps.handleAccessCaseEvidence)],
    ["POST /api/v1/admin/moderation/decide", guardWithActiveSession(adminOps.handleDecideModerationCase)],
    ["POST /api/v1/admin/moderation/legal-hold", guardWithActiveSession(adminOps.handleSetLegalHold)],
    ["GET /api/v1/admin/support/tickets", guardWithActiveSession(adminOps.handleListSupportQueue)],
    ["POST /api/v1/admin/support/assign", guardWithActiveSession(adminOps.handleAssignSupportTicket)],
    ["GET /api/v1/admin/dashboard", guardWithActiveSession(adminOps.handleGetOperationalDashboard)],
    ["GET /api/v1/admin/audit-logs", guardWithActiveSession(adminOps.handleGetAuditLogs)],
    [
      "POST /api/v1/admin/outbox/drain",
      guardWithActiveSession(async (req, { correlationId, user }) => {
        const authz = adminOps.requireStaffPermission(user, "outbox:manage", correlationId);
        if (authz.error) return authz.error;
        const batchSize = Math.max(1, Math.min(200, Number(req.body?.batchSize ?? 50)));
        const stats = await outboxWorker.runOnce(batchSize);
        adminOps.appendChainedAudit(authz.staffId, "OUTBOX_DRAIN", "outbox", stats);
        repository.saveAdminSnapshot?.(adminStore);
        return okResponse(200, { ...stats, remainingPending: outboxEvents.filter((e) => !e.publishedAt).length }, correlationId);
      }),
    ],
    ["POST /api/v1/moderation/decisions", withZeroTrustGuard(handleModerationDecision, { rateLimiter, jwtSecret })],
    ["POST /api/v1/connections/rank", guardWithActiveSession(connectionRanks.handleRankTransition)],
    ["DELETE /api/v1/privacy/dsar/delete", guardWithActiveSession(dsar.handleDeleteAccountDsar)],
    ["GET /api/v1/privacy/dsar/access", guardWithActiveSession(dsar.handleAccessAllData)],
    ["GET /api/v1/privacy/dsar/requests", guardWithActiveSession(dsar.handleListDsarRequests)],
    ["POST /api/v1/privacy/dsar/correction", guardWithActiveSession(dsar.handleCorrectionRequest)],
    ["POST /api/v1/privacy/dsar/restrict", guardWithActiveSession(dsar.handleRestrictProcessing)],
    ["POST /api/v1/privacy/dsar/retry", withZeroTrustGuard(dsar.handleRetryDsarRequest, { rateLimiter, jwtSecret })],
    ["POST /api/v1/promises", guardWithActiveSession(features.handleCreatePersistentPromise)],
    ["GET /api/v1/support/categories", withZeroTrustGuard(support.handleGetCategories, { rateLimiter, jwtSecret })],
    ["GET /api/v1/support/articles", withZeroTrustGuard(support.handleSearchArticles, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets", withZeroTrustGuard(support.handleCreateTicket, { rateLimiter, jwtSecret })],
    ["GET /api/v1/support/tickets", withZeroTrustGuard(support.handleListOwnTickets, { rateLimiter, jwtSecret })],
    ["GET /api/v1/support/ticket", withZeroTrustGuard(support.handleGetTicketDetail, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets/messages", withZeroTrustGuard(support.handleReplyTicket, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets/reopen", withZeroTrustGuard(support.handleReopenTicket, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets/escalate", withZeroTrustGuard(support.handleEscalateTicket, { rateLimiter, jwtSecret })],
    ["POST /api/v1/admin/support/notes", withZeroTrustGuard(support.handleStaffAddInternalNote, { rateLimiter, jwtSecret })],
    ["PATCH /api/v1/admin/support/status", withZeroTrustGuard(support.handleStaffUpdateStatus, { rateLimiter, jwtSecret })],
    ["POST /api/v1/beta/feedback", guardWithActiveSession(support.handleSubmitBetaFeedback)],
    ["GET /api/v1/admin/beta/feedback", withZeroTrustGuard(support.handleListBetaFeedback, { rateLimiter, jwtSecret })],
    ["POST /api/v1/eligibility/evaluate", withZeroTrustGuard(handleEvaluateEligibility, { rateLimiter, jwtSecret })],
    ["POST /api/v1/experiences", withZeroTrustGuard(handleCreateExperienceSession, { rateLimiter, jwtSecret })],
  ]);

  const server = http.createServer(async (req, res) => {
    const correlationId = req.headers["x-correlation-id"] || randomUUID();
    const url = new URL(req.url ?? "/", "http://127.0.0.1");

    if (req.method === "OPTIONS") {
      return sendJson(res, { status: 204, headers: { "X-Correlation-Id": correlationId }, body: null }, corsOrigin);
    }

    if (req.method === "GET" && url.pathname === "/admin") {
      res.writeHead(200, { "Content-Type": "text/html; charset=utf-8", "X-Content-Type-Options": "nosniff" });
      return res.end(ADMIN_CONSOLE_HTML);
    }

    if (req.method === "GET" && url.pathname === "/api/v1/health") {
      try {
        await hydrationPromise;
      } catch {
        // Report degraded health below
      }
      const dbHealth = await repository.checkHealthStatus();
      const ready = !hydrationError && dbHealth.connected !== false;
      const httpStatus = ready ? 200 : 503;
      return sendJson(
        res,
        okResponse(
          httpStatus,
          {
            status: ready ? dbHealth.status : "degraded",
            service: "pik-api",
            version: "v1",
            env: envConfig.appEnv,
            deploymentMode: envConfig.deploymentMode,
            smsOtpStatus: envConfig.smsOtpStatus,
            kycStatus: envConfig.kycStatus,
            s3Configured: envConfig.s3Configured,
            turnStatus: envConfig.turnStatus,
            hydrated: !hydrationError && (repository.isHydrated?.() ?? true),
            ...(hydrationError ? { hydrationError: hydrationError.message } : {}),
            ...dbHealth,
          },
          correlationId,
        ),
        corsOrigin,
      );
    }

    try {
      await hydrationPromise;
    } catch (err) {
      return sendJson(
        res,
        errorResponse(503, "SERVICE_NOT_HYDRATED", `Startup hydration failed: ${err?.message ?? "DB_UNAVAILABLE"}`, correlationId),
        corsOrigin,
      );
    }

    if (req.method === "GET" && url.pathname === "/api/v1/metrics") {
      if (envConfig.isProduction) {
        const authRes = withZeroTrustGuard((_r, ctx) => okResponse(200, metrics.snapshot(), ctx.correlationId), {
          rateLimiter,
          jwtSecret,
        })({ method: "GET", path: url.pathname, headers: req.headers });
        return sendJson(res, authRes, corsOrigin);
      }
      return sendJson(res, okResponse(200, metrics.snapshot(), correlationId), corsOrigin);
    }

    const handler = routes.get(`${req.method} ${url.pathname}`);
    if (!handler) {
      return sendJson(
        res,
        errorResponse(404, "NOT_FOUND", `Route ${req.method} ${url.pathname} not found.`, correlationId),
        corsOrigin,
      );
    }

    let payload;
    try {
      payload = await parseJsonBody(req);
    } catch (err) {
      const status = err.message === "PAYLOAD_TOO_LARGE" ? 413 : 400;
      return sendJson(res, errorResponse(status, err.message, "Malformed or oversized JSON body.", correlationId), corsOrigin);
    }

    const normalizedBody =
      payload.body && typeof payload.body === "object" && !Array.isArray(payload.body)
        ? payload.body
        : payload;
    const handlerReq = {
      method: req.method,
      path: url.pathname,
      headers: req.headers,
      query: Object.fromEntries(url.searchParams.entries()),
      ...payload,
      body: normalizedBody,
      conversationMembers: Array.isArray(payload.conversationMembers)
        ? new Set(payload.conversationMembers)
        : payload.conversationMembers,
    };

    const t0 = performance.now();
    try {
      const result = await handler(handlerReq);
      await repository.flushPendingWrites?.();
      metrics.recordRequest(performance.now() - t0, result.status);
      return sendJson(res, result, corsOrigin, req);
    } catch (err) {
      const isConflict = err?.code === "VERSION_CONFLICT";
      const isSchema = err?.code === "INVALID_DOMAIN_RECORD_SCHEMA";
      const status = isConflict ? 409 : isSchema ? 400 : 503;
      const code = err?.code || (isConflict ? "VERSION_CONFLICT" : "PERSISTENCE_FAILED");
      metrics.recordRequest(performance.now() - t0, status);
      const safeMessage = envConfig.isProduction
        ? "A persistence error occurred. Please retry with the correlation ID."
        : err?.message ?? "Persistence write failed.";
      return sendJson(
        res,
        errorResponse(status, code, safeMessage, correlationId),
        corsOrigin,
      );
    }
  });
  server.ready = () => hydrationPromise;
  server.adminOps = adminOps;
  server.enqueueOutboxEvent = enqueueOutboxEvent;
  server.drainOutbox = (batchSize = 50) => outboxWorker.runOnce(batchSize);
  server.shutdown = async (timeoutMs = 10_000) => {
    await new Promise((resolve) => {
      let done = false;
      const finish = () => {
        if (done) return;
        done = true;
        clearTimeout(timer);
        resolve();
      };
      const timer = setTimeout(() => {
        server.closeAllConnections?.();
        finish();
      }, timeoutMs);
      if (!server.listening) return finish();
      server.close(finish);
      server.closeIdleConnections?.();
    });
    await repository.flushPendingWrites?.();
  };
  return server;
}

if (import.meta.url === pathToFileURL(process.argv[1] ?? "").href) {
  const port = Number(process.env.PORT ?? 8080);
  const server = createPikHttpServer();
  let shuttingDown = false;
  const onSignal = (signal) => {
    if (shuttingDown) return;
    shuttingDown = true;
    console.log(`Received ${signal}; shutting down Pik API gracefully...`);
    server.shutdown().then(
      () => process.exit(0),
      (err) => {
        console.error("Graceful shutdown error:", err);
        process.exit(1);
      },
    );
  };
  process.on("SIGTERM", () => onSignal("SIGTERM"));
  process.on("SIGINT", () => onSignal("SIGINT"));
  server
    .ready()
    .then(() => {
      server.listen(port, () => {
        console.log(`Pik API v1 listening on port ${port}`);
      });
    })
    .catch((err) => {
      console.error("Failed startup hydration:", err);
      process.exit(1);
    });
}
