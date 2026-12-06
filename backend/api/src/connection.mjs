import { errorResponse, okResponse } from "./middleware.mjs";

const EXCLUSIVE_RANKS = new Set([
  "PARTNER", "LOVE", "TRUE_LOVE", "PREMA", "ISHQ", "KADAL", "PARTNER_FOR_LIFE", "READY_TO_SETTLE",
]);

/**
 * /api/v1/connections/rank — Zero Client Trust: server enforces mutual confirmation
 * before promoting any rank or pausing external discovery (AGENTS.md Section 6).
 */
export function handleMutualRankTransition(req, { correlationId, user }) {
  const { connection, targetRank, bothConfirmed, confirmExclusive } = req.body ?? {};
  if (!connection || !targetRank) {
    return errorResponse(400, "VALIDATION_ERROR", "connection and targetRank required.", correlationId);
  }
  if (connection.userA !== user.userId && connection.userB !== user.userId) {
    return errorResponse(403, "FORBIDDEN", "Not a participant in this connection.", correlationId);
  }
  if (connection.status === "ARCHIVED_BREAKUP") {
    return errorResponse(409, "CONNECTION_ARCHIVED", "Archived breakup connections cannot be promoted.", correlationId);
  }
  if (!bothConfirmed) {
    return okResponse(202, { ...connection, pendingTargetRank: targetRank, status: "PENDING_MUTUAL_CONFIRMATION" }, correlationId);
  }

  const exclusive = Boolean(confirmExclusive && EXCLUSIVE_RANKS.has(targetRank));
  return okResponse(
    200,
    {
      ...connection,
      currentRank: targetRank,
      exclusiveConfirmed: exclusive,
      externalDiscoveryPaused: exclusive,
    },
    correlationId,
  );
}
