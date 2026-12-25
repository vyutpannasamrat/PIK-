import { errorResponse, okResponse } from "./middleware.mjs";

const EXCLUSIVE_RANKS = new Set([
  "PARTNER", "LOVE", "TRUE_LOVE", "PREMA", "ISHQ", "KADAL", "PARTNER_FOR_LIFE", "READY_TO_SETTLE",
]);

/**
 * Pure transition helper preserved for direct contract testing.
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

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createConnectionStore(initial = {}) {
  const proposalsByKey = new Map();
  for (const [key, val] of toMap(initial.proposalsByKey).entries()) {
    proposalsByKey.set(key, {
      confirmedBy: new Set(val?.confirmedBy ?? []),
      confirmExclusiveBy: new Set(val?.confirmExclusiveBy ?? []),
    });
  }
  return { proposalsByKey };
}

/**
 * Server-authoritative mutual rank transition service (Zero Client Trust — AGENTS.md Section 6).
 * Ignores client-supplied bothConfirmed=true; requires BOTH distinct authenticated participants
 * to submit confirmation before promoting a rank or pausing external discovery.
 * Persists pending proposals across restarts via onPersist.
 */
export function createConnectionRankService(
  store = createConnectionStore(),
  { onPersist } = {},
) {
  if (!store.proposalsByKey) store.proposalsByKey = new Map();

  function persist() {
    onPersist?.(store);
  }

  return {
    handleRankTransition(req, { correlationId, user }) {
      const { connection, targetRank, confirmExclusive } = req.body ?? {};
      if (!connection?.id || !connection?.userA || !connection?.userB || !targetRank) {
        return errorResponse(400, "VALIDATION_ERROR", "connection (id, userA, userB) and targetRank required.", correlationId);
      }
      if (connection.userA === connection.userB) {
        return errorResponse(400, "VALIDATION_ERROR", "Connection participants must be distinct users.", correlationId);
      }
      if (connection.userA !== user.userId && connection.userB !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Not a participant in this connection.", correlationId);
      }
      if (connection.status === "ARCHIVED_BREAKUP") {
        return errorResponse(409, "CONNECTION_ARCHIVED", "Archived breakup connections cannot be promoted.", correlationId);
      }

      const key = `${connection.id}:${String(targetRank)}`;
      const proposal = store.proposalsByKey.get(key) ?? {
        confirmedBy: new Set(),
        confirmExclusiveBy: new Set(),
      };
      proposal.confirmedBy.add(user.userId);
      if (confirmExclusive) proposal.confirmExclusiveBy.add(user.userId);
      store.proposalsByKey.set(key, proposal);

      const mutuallyConfirmed =
        proposal.confirmedBy.has(connection.userA) && proposal.confirmedBy.has(connection.userB);
      if (!mutuallyConfirmed) {
        persist();
        return okResponse(
          202,
          {
            ...connection,
            pendingTargetRank: targetRank,
            status: "PENDING_MUTUAL_CONFIRMATION",
            confirmedBy: Array.from(proposal.confirmedBy),
          },
          correlationId,
        );
      }

      const bothExclusive =
        proposal.confirmExclusiveBy.has(connection.userA) &&
        proposal.confirmExclusiveBy.has(connection.userB);
      const exclusive = Boolean(bothExclusive && EXCLUSIVE_RANKS.has(targetRank));
      store.proposalsByKey.delete(key);
      persist();
      return okResponse(
        200,
        {
          ...connection,
          currentRank: targetRank,
          exclusiveConfirmed: exclusive,
          externalDiscoveryPaused: exclusive,
          status: "ACTIVE",
        },
        correlationId,
      );
    },
  };
}
