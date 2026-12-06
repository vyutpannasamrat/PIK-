import { errorResponse, okResponse } from "./middleware.mjs";

const CONSEQUENTIAL = new Set(["TEMPORARY_RESTRICTION", "SUSPENDED"]);

/**
 * /api/v1/safety/moderation/decide — Enforces human review for consequential bans (AGENTS.md Section 7).
 */
export function handleModerationDecision(req, { correlationId, user }) {
  if (user.role !== "MODERATOR" && user.role !== "ADMIN") {
    return errorResponse(403, "FORBIDDEN", "Moderator role required.", correlationId);
  }
  const { caseId, decision, isHumanReviewer } = req.body ?? {};
  if (!caseId || !decision) {
    return errorResponse(400, "VALIDATION_ERROR", "caseId and decision required.", correlationId);
  }
  if (CONSEQUENTIAL.has(decision) && !isHumanReviewer) {
    return okResponse(202, { caseId, status: "IN_REVIEW", humanReviewRequired: true }, correlationId);
  }
  return okResponse(200, { caseId, status: "DECIDED", decision, humanReviewed: Boolean(isHumanReviewer) }, correlationId);
}
