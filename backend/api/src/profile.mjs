import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

const ALLOWED_PHOTO_MIMES = new Set(["image/jpeg", "image/png", "image/webp"]);
const MAX_PHOTO_BYTES = 10 * 1024 * 1024;
const MAX_PHOTOS = 6;
const VALID_MODES = new Set(["FRIENDS", "DATING", "CASUAL"]);
const VALID_VISIBILITIES = new Set(["PUBLIC", "CONNECTIONS_ONLY", "HIDDEN"]);

export const QUESTION_BANK_V1 = Object.freeze([
  {
    id: "q_comm_style_v1",
    version: 1,
    category: "communication",
    promptText: "How do you prefer to resolve misunderstandings?",
    answerType: "SINGLE_CHOICE",
    options: ["Talk immediately", "Cool off then talk", "Write it out first"],
    isPrivateOnly: false,
  },
  {
    id: "q_weekend_pace_v1",
    version: 1,
    category: "lifestyle",
    promptText: "What does an ideal weekend look like?",
    answerType: "MULTI_CHOICE",
    options: ["Outdoors & walks", "Cafes & books", "Quiet at home", "Live music & events"],
    isPrivateOnly: false,
  },
  {
    id: "q_social_energy_v1",
    version: 1,
    category: "lifestyle",
    promptText: "Social battery recharge preference",
    answerType: "SINGLE_CHOICE",
    options: ["1-on-1 hangouts", "Small groups (3-5)", "Big social gatherings"],
    isPrivateOnly: true,
  },
  {
    id: "q_values_honesty_v1",
    version: 1,
    category: "values",
    promptText: "What matters most in early conversations?",
    answerType: "SINGLE_CHOICE",
    options: ["Clarity of intent", "Shared humor", "Consistency over time"],
    isPrivateOnly: true,
  },
]);

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

function defaultModesState() {
  return {
    FRIENDS: {
      mode: "FRIENDS",
      enabled: true,
      consentGranted: true,
      visibility: "PUBLIC",
      preferences: { distanceKm: 25, sameProfessionOnly: false, openToCrossProfession: true },
    },
    DATING: {
      mode: "DATING",
      enabled: false,
      consentGranted: false,
      visibility: "HIDDEN",
      preferences: { distanceKm: 25, minAge: 18, maxAge: 35, sameProfessionOnly: false },
    },
    CASUAL: {
      mode: "CASUAL",
      enabled: false,
      consentGranted: false,
      visibility: "HIDDEN",
      preferences: { distanceKm: 15, minAge: 18, maxAge: 35 },
    },
  };
}

function computeCompletionPercent(profile) {
  let score = 0;
  if (profile.displayName?.trim()) score += 20;
  if (profile.bio?.trim()) score += 20;
  if (profile.city?.trim()) score += 15;
  if (profile.interests?.length > 0) score += 15;
  if (profile.photos?.length > 0) score += 15;
  if (profile.lifestyle && Object.keys(profile.lifestyle).length > 0) score += 15;
  return Math.min(100, score);
}

function computeQuestionnaireMetrics(history = [], preferenceChangesCount = 0) {
  const total = QUESTION_BANK_V1.length;
  const answered = history.filter((r) => !r.skipped).length;
  const completeness = Number((answered / total).toFixed(4));
  const confidence = Number(Math.min(1, answered / Math.max(1, total * 0.6)).toFixed(4));
  const stability = answered === 0 ? 0 : Number(Math.max(0, 1 - preferenceChangesCount / answered).toFixed(4));
  const freshness = history.length === 0 ? 0 : 1;
  return {
    profileCompleteness: completeness,
    evidenceConfidence: confidence,
    preferenceStability: stability,
    profileFreshness: freshness,
  };
}

export function createProfileStore(initial = {}) {
  return {
    profilesByUserId: toMap(initial.profilesByUserId),
    blocksByUserId: toMap(initial.blocksByUserId),
    reports: Array.isArray(initial.reports) ? [...initial.reports] : [],
    questionnaireByUserId: toMap(initial.questionnaireByUserId),
  };
}

export function createProfileService(
  store = createProfileStore(),
  { onPersist, isBlockedBetween: externalIsBlockedBetween, onBlockUser, onReportProfile } = {},
) {
  function persist() {
    onPersist?.(store);
  }

  function getOrCreateProfile(userId, nowMs = Date.now()) {
    let profile = store.profilesByUserId.get(userId);
    if (!profile) {
      profile = {
        userId,
        displayName: "",
        bio: "",
        city: "",
        profession: null,
        interests: [],
        lifestyle: {},
        visibility: "PUBLIC",
        privateFields: { phone: null, exactAddress: null },
        photos: [],
        modes: defaultModesState(),
        verification: { age18PlusStatus: "PENDING", identityStatus: "UNVERIFIED", photoStatus: "UNVERIFIED" },
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.profilesByUserId.set(userId, profile);
    }
    return profile;
  }

  function isBlockedBetween(userA, userB) {
    const aBlocks = store.blocksByUserId.get(userA) ?? [];
    const bBlocks = store.blocksByUserId.get(userB) ?? [];
    return aBlocks.includes(userB) || bBlocks.includes(userA) || Boolean(externalIsBlockedBetween?.(userA, userB));
  }

  return {
    handleGetOwnProfile(req, { correlationId, user }) {
      const profile = getOrCreateProfile(user.userId, req.nowMs);
      return okResponse(
        200,
        {
          ...profile,
          completionPercent: computeCompletionPercent(profile),
        },
        correlationId,
      );
    },

    handleUpsertOwnProfile(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      if (body.targetUserId && body.targetUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Cannot modify another user's profile.", correlationId);
      }

      const profile = getOrCreateProfile(user.userId, nowMs);
      if (body.displayName !== undefined) profile.displayName = String(body.displayName).trim();
      if (body.bio !== undefined) profile.bio = String(body.bio).trim();
      if (body.city !== undefined) profile.city = String(body.city).trim();
      if (body.profession !== undefined) profile.profession = body.profession ? String(body.profession).trim() : null;
      if (Array.isArray(body.interests)) {
        profile.interests = body.interests.map((x) => String(x).trim()).filter(Boolean).slice(0, 15);
      }
      if (body.lifestyle && typeof body.lifestyle === "object") {
        profile.lifestyle = { ...profile.lifestyle, ...body.lifestyle };
      }
      if (body.visibility !== undefined) {
        if (!VALID_VISIBILITIES.has(body.visibility)) {
          return errorResponse(400, "INVALID_VISIBILITY", "Unsupported profile visibility.", correlationId);
        }
        profile.visibility = body.visibility;
      }
      if (body.privateFields && typeof body.privateFields === "object") {
        profile.privateFields = { ...profile.privateFields, ...body.privateFields };
      }
      profile.updatedAt = new Date(nowMs).toISOString();
      persist();
      return okResponse(200, { ...profile, completionPercent: computeCompletionPercent(profile) }, correlationId);
    },

    handleViewProfile(req, { correlationId, user }) {
      const targetUserId = req.query?.userId ?? req.userId;
      const mode = req.query?.mode ?? req.mode ?? "FRIENDS";
      if (!targetUserId || !VALID_MODES.has(mode)) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid userId and mode are required.", correlationId);
      }

      if (isBlockedBetween(user.userId, targetUserId)) {
        return errorResponse(403, "PROFILE_BLOCKED", "Profile is unavailable due to block settings.", correlationId);
      }

      const target = store.profilesByUserId.get(targetUserId);
      if (!target || target.visibility === "HIDDEN") {
        return errorResponse(404, "PROFILE_NOT_FOUND", "Profile not found.", correlationId);
      }

      const modeConfig = target.modes?.[mode];
      if (!modeConfig?.enabled || !modeConfig?.consentGranted || modeConfig.visibility === "HIDDEN") {
        return errorResponse(403, "MODE_NOT_ACTIVE", `User is not active in ${mode} mode.`, correlationId);
      }

      // Return only public/mode-scoped fields; never leak privateFields or other modes
      return okResponse(
        200,
        {
          userId: target.userId,
          displayName: target.displayName,
          bio: target.bio,
          city: target.city,
          profession: target.profession,
          interests: target.interests,
          lifestyle: target.lifestyle,
          photos: target.photos,
          activeMode: mode,
          modePreferences: modeConfig.preferences,
          verification: target.verification,
          completionPercent: computeCompletionPercent(target),
        },
        correlationId,
      );
    },

    handleAddPhoto(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const mimeType = String(body.mimeType ?? "");
      const sizeBytes = Number(body.sizeBytes ?? 0);
      const objectKey = String(body.objectKey ?? "").trim();

      if (!ALLOWED_PHOTO_MIMES.has(mimeType)) {
        return errorResponse(400, "INVALID_MEDIA_TYPE", "Only JPEG, PNG, and WebP photos are allowed.", correlationId);
      }
      if (!Number.isFinite(sizeBytes) || sizeBytes <= 0 || sizeBytes > MAX_PHOTO_BYTES) {
        return errorResponse(400, "INVALID_MEDIA_SIZE", "Photo must be between 1 byte and 10 MiB.", correlationId);
      }
      if (!objectKey) {
        return errorResponse(400, "VALIDATION_ERROR", "objectKey is required.", correlationId);
      }

      const profile = getOrCreateProfile(user.userId, nowMs);
      if (profile.photos.length >= MAX_PHOTOS) {
        return errorResponse(409, "MAX_PHOTOS_REACHED", "Maximum 6 profile photos allowed.", correlationId);
      }

      const photo = {
        id: randomUUID(),
        objectKey,
        mimeType,
        sizeBytes,
        position: profile.photos.length,
        createdAt: new Date(nowMs).toISOString(),
      };
      profile.photos.push(photo);
      profile.updatedAt = new Date(nowMs).toISOString();
      persist();
      return okResponse(201, { photo, photos: profile.photos }, correlationId);
    },

    handleReorderPhotos(req, { correlationId, user }) {
      const photoIds = req.body?.photoIds ?? req.photoIds;
      const nowMs = req.nowMs ?? Date.now();
      if (!Array.isArray(photoIds)) {
        return errorResponse(400, "VALIDATION_ERROR", "photoIds array is required.", correlationId);
      }
      const profile = getOrCreateProfile(user.userId, nowMs);
      const byId = new Map(profile.photos.map((p) => [p.id, p]));
      if (photoIds.length !== profile.photos.length || !photoIds.every((id) => byId.has(id))) {
        return errorResponse(400, "INVALID_PHOTO_ORDER", "photoIds must match existing profile photos.", correlationId);
      }
      profile.photos = photoIds.map((id, idx) => ({ ...byId.get(id), position: idx }));
      profile.updatedAt = new Date(nowMs).toISOString();
      persist();
      return okResponse(200, { photos: profile.photos }, correlationId);
    },

    handleDeletePhoto(req, { correlationId, user }) {
      const photoId = req.body?.photoId ?? req.photoId;
      const nowMs = req.nowMs ?? Date.now();
      const profile = getOrCreateProfile(user.userId, nowMs);
      const filtered = profile.photos.filter((p) => p.id !== photoId);
      if (filtered.length === profile.photos.length) {
        return errorResponse(404, "PHOTO_NOT_FOUND", "Photo not found.", correlationId);
      }
      profile.photos = filtered.map((p, idx) => ({ ...p, position: idx }));
      profile.updatedAt = new Date(nowMs).toISOString();
      persist();
      return okResponse(200, { photos: profile.photos }, correlationId);
    },

    handleConfigureMode(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const mode = String(body.mode ?? "");
      if (!VALID_MODES.has(mode)) {
        return errorResponse(400, "INVALID_MODE", "Mode must be FRIENDS, DATING, or CASUAL.", correlationId);
      }

      const profile = getOrCreateProfile(user.userId, nowMs);
      const existing = profile.modes[mode];
      const consentGranted = body.consentGranted !== undefined ? Boolean(body.consentGranted) : existing.consentGranted;
      const requestedEnabled = body.enabled !== undefined ? Boolean(body.enabled) : existing.enabled;

      if ((mode === "DATING" || mode === "CASUAL") && requestedEnabled && !user.ageEligible18Plus) {
        return errorResponse(403, "AGE_VERIFICATION_REQUIRED", "Verified 18+ status is required for Dating and Casual modes.", correlationId);
      }
      if (body.consentGranted !== false && requestedEnabled && !consentGranted) {
        return errorResponse(403, "MODE_CONSENT_REQUIRED", `Explicit consent is required to enable ${mode} mode.`, correlationId);
      }

      const nextVisibility = body.visibility ?? (requestedEnabled && consentGranted ? "PUBLIC" : "HIDDEN");
      if (!VALID_VISIBILITIES.has(nextVisibility)) {
        return errorResponse(400, "INVALID_VISIBILITY", "Invalid mode visibility.", correlationId);
      }

      // Update ONLY the requested mode; never silently activate other modes
      profile.modes[mode] = {
        ...existing,
        enabled: consentGranted ? requestedEnabled : false,
        consentGranted,
        visibility: consentGranted && requestedEnabled ? nextVisibility : "HIDDEN",
        preferences: body.preferences ? { ...existing.preferences, ...body.preferences } : existing.preferences,
        updatedAt: new Date(nowMs).toISOString(),
      };
      profile.updatedAt = new Date(nowMs).toISOString();
      persist();
      return okResponse(200, { mode: profile.modes[mode], modes: profile.modes }, correlationId);
    },

    handleGetNextQuestion(req, { correlationId, user }) {
      const category = req.query?.category ?? null;
      const record = store.questionnaireByUserId.get(user.userId) ?? { responses: [], preferenceChangesCount: 0 };
      const seenIds = new Set(record.responses.map((r) => r.questionId));
      const unseen = QUESTION_BANK_V1.filter((q) => !seenIds.has(q.id));
      const next = (category ? unseen.find((q) => q.category === category) : null) ?? unseen[0] ?? null;
      return okResponse(
        200,
        {
          question: next,
          metrics: computeQuestionnaireMetrics(record.responses, record.preferenceChangesCount),
        },
        correlationId,
      );
    },

    handleSubmitQuestionResponse(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const question = QUESTION_BANK_V1.find((q) => q.id === body.questionId);
      if (!question) {
        return errorResponse(404, "QUESTION_NOT_FOUND", "Unknown questionnaire item.", correlationId);
      }

      const record = store.questionnaireByUserId.get(user.userId) ?? { responses: [], preferenceChangesCount: 0 };
      const existingIdx = record.responses.findIndex((r) => r.questionId === question.id);
      if (existingIdx >= 0) {
        record.preferenceChangesCount += 1;
        record.responses.splice(existingIdx, 1);
      }
      record.responses.push({
        questionId: question.id,
        questionVersion: question.version,
        selectedValues: Array.isArray(body.selectedValues) ? body.selectedValues.map(String) : [],
        freeText: body.freeText ? String(body.freeText) : null,
        skipped: Boolean(body.skipped),
        isPrivate: body.isPrivate !== undefined ? Boolean(body.isPrivate) : question.isPrivateOnly,
        updatedAt: new Date(nowMs).toISOString(),
      });
      store.questionnaireByUserId.set(user.userId, record);
      persist();
      return okResponse(
        200,
        {
          responses: record.responses,
          metrics: computeQuestionnaireMetrics(record.responses, record.preferenceChangesCount),
        },
        correlationId,
      );
    },

    handleBlockUser(req, { correlationId, user }) {
      const targetUserId = String(req.body?.targetUserId ?? req.targetUserId ?? "");
      if (!targetUserId || targetUserId === user.userId) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid targetUserId is required.", correlationId);
      }
      const list = store.blocksByUserId.get(user.userId) ?? [];
      if (!list.includes(targetUserId)) {
        list.push(targetUserId);
      }
      store.blocksByUserId.set(user.userId, list);
      onBlockUser?.(user.userId, targetUserId, req.nowMs);
      persist();
      return okResponse(200, { blockedUserIds: list }, correlationId);
    },

    handleReportProfile(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const targetUserId = String(body.targetUserId ?? "");
      const reason = String(body.reason ?? "").trim();
      if (!targetUserId || !reason) {
        return errorResponse(400, "VALIDATION_ERROR", "targetUserId and reason are required.", correlationId);
      }
      const report = {
        id: randomUUID(),
        reporterUserId: user.userId,
        targetUserId,
        mode: VALID_MODES.has(body.mode) ? body.mode : "FRIENDS",
        reason,
        details: String(body.details ?? "").trim(),
        status: "SUBMITTED_FOR_HUMAN_REVIEW",
        createdAt: new Date(nowMs).toISOString(),
      };
      store.reports.push(report);
      onReportProfile?.(report, nowMs);
      persist();
      return okResponse(201, report, correlationId);
    },
  };
}
