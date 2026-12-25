import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

export const EXPERIENCE_TYPES = new Set([
  "PARALLEL_UNIVERSE",
  "MYSTERY_MISSIONS",
  "TIME_CAPSULE",
  "DATE_ROULETTE",
  "HUMAN_BINGO",
  "DREAM_BOARD",
  "PERSONALITY_ARCADE",
  "CITY_SECRETS",
  "AR_CALENDAR",
  "HUMAN_MUSEUM",
]);

const PROPOSAL_CATEGORIES = new Set(["DATE", "FOOD", "MOVIE", "ACTIVITY", "SHARED_PLAN"]);
const OCCASION_TYPES = new Set(["BIRTHDAY", "ANNIVERSARY", "FESTIVAL", "IMPORTANT_DATE"]);

/**
 * MOD-0008: Jaccard preference overlap for Celebrations (Module Y).
 * Strictly operates on celebrationPreferences; personalBelief is NEVER used to filter or rank.
 */
export function computeCelebrationOverlap(prefsA = [], prefsB = []) {
  const setA = new Set(prefsA);
  const setB = new Set(prefsB);
  const union = new Set([...setA, ...setB]);
  if (union.size === 0) return 0;
  let intersection = 0;
  for (const item of setA) {
    if (setB.has(item)) intersection += 1;
  }
  return Number((intersection / union.size).toFixed(4));
}

export function handleCreateExperienceSession(req, { correlationId, user }) {
  const { experienceType, partnerUserId, mutualConsentConfirmed, locationOptIn, payload } = req.body ?? {};
  if (!EXPERIENCE_TYPES.has(experienceType)) {
    return errorResponse(400, "INVALID_EXPERIENCE_TYPE", "Unsupported experienceType.", correlationId);
  }
  if (experienceType === "TIME_CAPSULE" && partnerUserId && mutualConsentConfirmed !== true) {
    return errorResponse(403, "MUTUAL_CONSENT_REQUIRED", "Shared Time Capsules require mutual participant consent.", correlationId);
  }
  if ((experienceType === "MYSTERY_MISSIONS" || experienceType === "CITY_SECRETS") && payload?.isLocationBased !== false && locationOptIn !== true && (experienceType === "CITY_SECRETS" || payload?.isLocationBased)) {
    return errorResponse(403, "LOCATION_OPT_IN_REQUIRED", "Location-based Mystery Missions and City Secrets must be explicitly opt-in.", correlationId);
  }

  return okResponse(
    201,
    {
      id: randomUUID(),
      experienceType,
      creatorUserId: user.userId,
      partnerUserId: partnerUserId ?? null,
      entertainmentOnlyDisclaimer:
        experienceType === "PARALLEL_UNIVERSE" || experienceType === "PERSONALITY_ARCADE"
          ? "Entertainment only — not a psychological diagnosis or compatibility prediction."
          : null,
    },
    correlationId,
  );
}

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createExperienceStore(initial = {}) {
  return {
    proposalsById: toMap(initial.proposalsById),
    celebrationsById: toMap(initial.celebrationsById),
    giftsById: toMap(initial.giftsById),
    sessionsById: toMap(initial.sessionsById),
  };
}

const DETERMINISTIC_GIFT_SUGGESTIONS = Object.freeze({
  BIRTHDAY: ["Handwritten letter & polaroid album", "Artisanal coffee tasting set", "Personalised bookmark"],
  ANNIVERSARY: ["Time-capsule photo book", "Home-cooked tasting menu", "Custom playlist vinyl card"],
  FESTIVAL: ["Sweets & artisanal diyas box", "Handloom scarf", "Community potluck host kit"],
  IMPORTANT_DATE: ["Memory jar", "Framed city map of first meetup"],
});

export function createExperienceService(store = createExperienceStore(), { onPersist } = {}) {
  function persist() {
    onPersist?.(store);
  }

  return {
    handleCreateProposal(req, { correlationId, user }) {
      const { title, category = "DATE", partnerUserId, scheduledAtIso = null, locationOptIn = false, locationLabel = null } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!String(title ?? "").trim() || !partnerUserId || !PROPOSAL_CATEGORIES.has(category)) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid title, category, and partnerUserId required.", correlationId);
      }
      if (locationLabel && !locationOptIn) {
        return errorResponse(403, "LOCATION_OPT_IN_REQUIRED", "Location sharing requires explicit opt-in.", correlationId);
      }
      const proposal = {
        id: randomUUID(),
        creatorUserId: user.userId,
        partnerUserId,
        title: String(title).trim(),
        category,
        scheduledAtIso,
        locationLabel: locationOptIn ? locationLabel : null,
        status: "PROPOSED",
        createdAt: new Date(nowMs).toISOString(),
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.proposalsById.set(proposal.id, proposal);
      persist();
      return okResponse(201, proposal, correlationId);
    },

    handleRespondProposal(req, { correlationId, user }) {
      const { proposalId, action } = req.body ?? {};
      const proposal = store.proposalsById.get(proposalId);
      if (!proposal) return errorResponse(404, "PROPOSAL_NOT_FOUND", "Experience proposal not found.", correlationId);
      if (proposal.creatorUserId !== user.userId && proposal.partnerUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Not a participant in this proposal.", correlationId);
      }
      if (action === "CONFIRM") {
        if (proposal.partnerUserId !== user.userId) {
          return errorResponse(403, "FORBIDDEN", "Only the invited partner can confirm.", correlationId);
        }
        proposal.status = "CONFIRMED";
      } else if (action === "CANCEL") {
        proposal.status = "CANCELLED";
      } else {
        return errorResponse(400, "INVALID_ACTION", "action must be CONFIRM or CANCEL.", correlationId);
      }
      proposal.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      persist();
      return okResponse(200, proposal, correlationId);
    },

    handleListProposals(_req, { correlationId, user }) {
      const proposals = [...store.proposalsById.values()].filter(
        (p) => p.creatorUserId === user.userId || p.partnerUserId === user.userId,
      );
      return okResponse(200, { proposals }, correlationId);
    },

    handleCreateCelebration(req, { correlationId, user }) {
      const { title, occasionType = "BIRTHDAY", dateIso, partnerUserId = null, reminderDaysBefore = 3, memoryNote = "" } = req.body ?? {};
      if (!String(title ?? "").trim() || !dateIso || !OCCASION_TYPES.has(occasionType)) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid title, occasionType, and dateIso required.", correlationId);
      }
      const celebration = {
        id: randomUUID(),
        ownerUserId: user.userId,
        partnerUserId,
        title: String(title).trim(),
        occasionType,
        dateIso,
        reminderDaysBefore: Number(reminderDaysBefore),
        memoryNote: String(memoryNote).trim(),
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      store.celebrationsById.set(celebration.id, celebration);
      persist();
      return okResponse(201, celebration, correlationId);
    },

    handleListCelebrations(_req, { correlationId, user }) {
      const celebrations = [...store.celebrationsById.values()].filter(
        (c) => c.ownerUserId === user.userId || c.partnerUserId === user.userId,
      );
      return okResponse(200, { celebrations }, correlationId);
    },

    // MOD-0008: Jaccard preference overlap strictly on celebrationPreferences; never uses personalBelief.
    handleComputeCelebrationOverlap(req, { correlationId }) {
      const { prefsA = [], prefsB = [] } = req.body ?? {};
      if (!Array.isArray(prefsA) || !Array.isArray(prefsB)) {
        return errorResponse(400, "VALIDATION_ERROR", "prefsA and prefsB must be string arrays.", correlationId);
      }
      const overlap = computeCelebrationOverlap(
        prefsA.map((s) => String(s).trim().toLowerCase()).filter(Boolean),
        prefsB.map((s) => String(s).trim().toLowerCase()).filter(Boolean),
      );
      return okResponse(
        200,
        {
          overlapScore: overlap,
          modelId: "MOD-0008",
          personalBeliefUsed: false,
          disclaimer: "Computed strictly from opt-in celebration preferences; religious belief is never inferred or ranked.",
        },
        correlationId,
      );
    },

    handleRecordGift(req, { correlationId, user }) {
      const { recipientUserId, occasion = "BIRTHDAY", title, note = "", isPrivate = true } = req.body ?? {};
      if (!recipientUserId || !String(title ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "recipientUserId and gift title required.", correlationId);
      }
      const gift = {
        id: randomUUID(),
        giverUserId: user.userId,
        recipientUserId,
        occasion,
        title: String(title).trim(),
        note: String(note).trim(),
        isPrivate: Boolean(isPrivate),
        isDebt: false, // Gifts NEVER count as financial debt
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      store.giftsById.set(gift.id, gift);
      persist();
      return okResponse(201, gift, correlationId);
    },

    handleListGifts(req, { correlationId, user }) {
      const occasion = req.query?.occasion ?? "BIRTHDAY";
      const gifts = [...store.giftsById.values()].filter(
        (g) => g.giverUserId === user.userId || (!g.isPrivate && g.recipientUserId === user.userId),
      );
      const suggestions = DETERMINISTIC_GIFT_SUGGESTIONS[occasion] ?? DETERMINISTIC_GIFT_SUGGESTIONS.BIRTHDAY;
      return okResponse(200, { gifts, suggestions }, correlationId);
    },

    handleCreateExperienceSession(req, { correlationId, user }) {
      const res = handleCreateExperienceSession(req, { correlationId, user });
      if (res.status !== 201) return res;
      if (!store.sessionsById) store.sessionsById = new Map();
      const session = { ...res.body.data, payload: req.body?.payload ?? {}, createdAt: new Date(req.nowMs ?? Date.now()).toISOString() };
      store.sessionsById.set(session.id, session);
      persist();
      return okResponse(201, session, correlationId);
    },

    handleListExperienceSessions(_req, { correlationId, user }) {
      const sessions = [...(store.sessionsById?.values() ?? [])].filter(
        (s) => s.creatorUserId === user.userId || s.partnerUserId === user.userId,
      );
      return okResponse(200, { sessions }, correlationId);
    },
  };
}
