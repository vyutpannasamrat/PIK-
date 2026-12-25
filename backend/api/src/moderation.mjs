import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

const CONSEQUENTIAL = new Set(["TEMPORARY_RESTRICTION", "SUSPENDED"]);
const TRUSTED_STAFF_ROLES = new Set(["MODERATOR", "ADMIN", "SAFETY_SPECIALIST"]);

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createSafetyStore(initial = {}) {
  return {
    blocksByUserId: toMap(initial.blocksByUserId),
    casesById: toMap(initial.casesById),
    appealsByCaseId: toMap(initial.appealsByCaseId),
    checkInsById: toMap(initial.checkInsById),
    auditLogs: Array.isArray(initial.auditLogs) ? [...initial.auditLogs] : [],
  };
}

function isTrustedHumanStaff(user) {
  return TRUSTED_STAFF_ROLES.has(user?.role) && user?.claims?.staff_verified === true;
}

/**
 * Legacy-compatible stateless decision helper + full Trust & Safety / Moderation service.
 * NEVER trusts client-supplied `req.body.isHumanReviewer`.
 */
export function handleModerationDecision(req, { correlationId, user }) {
  if (!TRUSTED_STAFF_ROLES.has(user?.role)) {
    return errorResponse(403, "FORBIDDEN", "Moderator role required.", correlationId);
  }
  const { caseId, decision } = req.body ?? {};
  if (!caseId || !decision) {
    return errorResponse(400, "VALIDATION_ERROR", "caseId and decision required.", correlationId);
  }
  const humanVerified = isTrustedHumanStaff(user);
  if (CONSEQUENTIAL.has(decision) && !humanVerified) {
    return okResponse(202, { caseId, status: "IN_REVIEW", humanReviewRequired: true }, correlationId);
  }
  return okResponse(200, { caseId, status: "DECIDED", decision, humanReviewed: humanVerified }, correlationId);
}

export function createSafetyService(store = createSafetyStore(), { onPersist } = {}) {
  function persist() {
    onPersist?.(store);
  }

  function recordAudit(actorId, action, targetId, metadata = {}, nowMs = Date.now()) {
    store.auditLogs.push({
      id: randomUUID(),
      actorId,
      action,
      targetId,
      metadata,
      createdAt: new Date(nowMs).toISOString(),
    });
  }

  function isBlockedBetween(userA, userB) {
    const aBlocks = store.blocksByUserId.get(userA) ?? [];
    const bBlocks = store.blocksByUserId.get(userB) ?? [];
    return aBlocks.includes(userB) || bBlocks.includes(userA);
  }

  return {
    isBlockedBetween,

    recordBlock(blockerId, targetUserId, nowMs = Date.now()) {
      const list = store.blocksByUserId.get(blockerId) ?? [];
      if (!list.includes(targetUserId)) list.push(targetUserId);
      store.blocksByUserId.set(blockerId, list);
      recordAudit(blockerId, "BLOCK_USER_SYNCED", targetUserId, {}, nowMs);
      persist();
      return list;
    },

    recordReport({ reporterUserId, targetUserId, targetContentId = null, category, description = "" }, nowMs = Date.now()) {
      const modCase = {
        id: randomUUID(),
        reporterUserId,
        targetUserId,
        targetContentId,
        category,
        description: String(description).trim(),
        evidenceRefs: [],
        status: "OPEN",
        assignedReviewerId: null,
        decision: null,
        escalationLevel: 0,
        createdAt: new Date(nowMs).toISOString(),
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.casesById.set(modCase.id, modCase);
      recordAudit(reporterUserId, "REPORT_CREATED_SYNCED", modCase.id, { targetUserId, category }, nowMs);
      persist();
      return modCase;
    },

    handleBlockUser(req, { correlationId, user }) {
      const targetUserId = String(req.body?.targetUserId ?? "");
      if (!targetUserId || targetUserId === user.userId) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid targetUserId is required.", correlationId);
      }
      const list = store.blocksByUserId.get(user.userId) ?? [];
      if (!list.includes(targetUserId)) list.push(targetUserId);
      store.blocksByUserId.set(user.userId, list);
      recordAudit(user.userId, "BLOCK_USER", targetUserId, {}, req.nowMs);
      persist();
      return okResponse(200, { blockedUserIds: list }, correlationId);
    },

    handleUnblockUser(req, { correlationId, user }) {
      const targetUserId = String(req.body?.targetUserId ?? "");
      const list = (store.blocksByUserId.get(user.userId) ?? []).filter((id) => id !== targetUserId);
      store.blocksByUserId.set(user.userId, list);
      recordAudit(user.userId, "UNBLOCK_USER", targetUserId, {}, req.nowMs);
      persist();
      return okResponse(200, { blockedUserIds: list }, correlationId);
    },

    handleListBlocks(_req, { correlationId, user }) {
      return okResponse(200, { blockedUserIds: store.blocksByUserId.get(user.userId) ?? [] }, correlationId);
    },

    handleCreateReport(req, { correlationId, user }) {
      const { targetUserId, targetContentId = null, category, description = "", evidenceRefs = [] } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!targetUserId || !category) {
        return errorResponse(400, "VALIDATION_ERROR", "targetUserId and category are required.", correlationId);
      }
      const modCase = {
        id: randomUUID(),
        reporterUserId: user.userId,
        targetUserId,
        targetContentId,
        category,
        description: String(description).trim(),
        evidenceRefs: Array.isArray(evidenceRefs) ? evidenceRefs : [],
        status: "OPEN",
        assignedReviewerId: null,
        decision: null,
        escalationLevel: 0,
        createdAt: new Date(nowMs).toISOString(),
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.casesById.set(modCase.id, modCase);
      recordAudit(user.userId, "REPORT_CREATED", modCase.id, { targetUserId, category }, nowMs);
      persist();
      return okResponse(201, modCase, correlationId);
    },

    handleListCases(_req, { correlationId, user }) {
      if (!isTrustedHumanStaff(user)) {
        return errorResponse(403, "STAFF_ROLE_REQUIRED", "Verified human moderation staff required.", correlationId);
      }
      return okResponse(200, { cases: [...store.casesById.values()] }, correlationId);
    },

    handleAssignReviewer(req, { correlationId, user }) {
      if (!isTrustedHumanStaff(user)) {
        return errorResponse(403, "STAFF_ROLE_REQUIRED", "Verified human moderation staff required.", correlationId);
      }
      const { caseId, reviewerStaffId = user.userId } = req.body ?? {};
      const modCase = store.casesById.get(caseId);
      if (!modCase) return errorResponse(404, "CASE_NOT_FOUND", "Moderation case not found.", correlationId);
      modCase.assignedReviewerId = reviewerStaffId;
      modCase.status = "IN_REVIEW";
      modCase.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      recordAudit(user.userId, "CASE_ASSIGNED", caseId, { reviewerStaffId }, req.nowMs);
      persist();
      return okResponse(200, modCase, correlationId);
    },

    handleDecideCase(req, { correlationId, user }) {
      if (!TRUSTED_STAFF_ROLES.has(user?.role)) {
        return errorResponse(403, "FORBIDDEN", "Moderator role required.", correlationId);
      }
      const { caseId, decision, rationale = "" } = req.body ?? {};
      const modCase = store.casesById.get(caseId);
      if (!modCase) return errorResponse(404, "CASE_NOT_FOUND", "Moderation case not found.", correlationId);
      if (!decision) return errorResponse(400, "VALIDATION_ERROR", "decision is required.", correlationId);

      // Server-side trusted staff verification only — never client-supplied boolean
      if (CONSEQUENTIAL.has(decision) && !isTrustedHumanStaff(user)) {
        modCase.status = "IN_REVIEW";
        recordAudit(user.userId, "CONSEQUENTIAL_DECISION_HELD_FOR_HUMAN", caseId, { decision }, req.nowMs);
        persist();
        return okResponse(202, { caseId, status: "IN_REVIEW", humanReviewRequired: true }, correlationId);
      }

      modCase.status = "DECIDED";
      modCase.decision = decision;
      modCase.rationale = String(rationale).trim();
      modCase.decidedByStaffId = user.userId;
      modCase.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      recordAudit(user.userId, "MODERATION_DECISION", caseId, { decision, rationale: modCase.rationale }, req.nowMs);
      persist();
      return okResponse(200, modCase, correlationId);
    },

    handleSubmitAppeal(req, { correlationId, user }) {
      const { caseId, reason } = req.body ?? {};
      const modCase = store.casesById.get(caseId);
      if (!modCase) return errorResponse(404, "CASE_NOT_FOUND", "Moderation case not found.", correlationId);
      if (modCase.targetUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Only the affected user can appeal this decision.", correlationId);
      }
      if (!String(reason ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Appeal reason is required.", correlationId);
      }
      const appeal = {
        id: randomUUID(),
        caseId,
        appellantUserId: user.userId,
        reason: String(reason).trim(),
        status: "APPEAL_PENDING",
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      store.appealsByCaseId.set(caseId, appeal);
      modCase.status = "APPEALED";
      recordAudit(user.userId, "APPEAL_SUBMITTED", caseId, {}, req.nowMs);
      persist();
      return okResponse(201, appeal, correlationId);
    },

    handleGetAuditLogs(_req, { correlationId, user }) {
      if (!isTrustedHumanStaff(user)) {
        return errorResponse(403, "STAFF_ROLE_REQUIRED", "Verified human moderation staff required.", correlationId);
      }
      return okResponse(200, { auditLogs: store.auditLogs }, correlationId);
    },

    handleCreateSafetyCheckIn(req, { correlationId, user }) {
      const { trustedContactName, trustedContactPhoneOrId, expectedReturnAtIso, locationNote = "" } = req.body ?? {};
      if (!trustedContactName || !trustedContactPhoneOrId || !expectedReturnAtIso) {
        return errorResponse(400, "VALIDATION_ERROR", "trustedContactName, trustedContactPhoneOrId, and expectedReturnAtIso required.", correlationId);
      }
      if (!store.checkInsById) store.checkInsById = new Map();
      const checkIn = {
        id: randomUUID(),
        userId: user.userId,
        trustedContactName: String(trustedContactName).trim(),
        trustedContactPhoneOrId: String(trustedContactPhoneOrId).trim(),
        expectedReturnAtIso: String(expectedReturnAtIso),
        locationNote: String(locationNote).trim(),
        status: "ACTIVE",
        disclaimer: "Safety Shield check-in only — not a replacement for emergency services.",
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
        confirmedAt: null,
      };
      store.checkInsById.set(checkIn.id, checkIn);
      recordAudit(user.userId, "SAFETY_CHECK_IN_CREATED", checkIn.id, {}, req.nowMs);
      persist();
      return okResponse(201, checkIn, correlationId);
    },

    handleConfirmSafetyCheckIn(req, { correlationId, user }) {
      const { checkInId } = req.body ?? {};
      const checkIn = store.checkInsById?.get(checkInId);
      if (!checkIn) return errorResponse(404, "CHECK_IN_NOT_FOUND", "Safety check-in not found.", correlationId);
      if (checkIn.userId !== user.userId) return errorResponse(403, "FORBIDDEN", "Not check-in owner.", correlationId);
      checkIn.status = "CONFIRMED_SAFE";
      checkIn.confirmedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      recordAudit(user.userId, "SAFETY_CHECK_IN_CONFIRMED", checkIn.id, {}, req.nowMs);
      persist();
      return okResponse(200, checkIn, correlationId);
    },

    handleListSafetyCheckIns(_req, { correlationId, user }) {
      const checkIns = [...(store.checkInsById?.values() ?? [])].filter((c) => c.userId === user.userId);
      return okResponse(200, { checkIns }, correlationId);
    },
  };
}
