import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

const VALID_MODES = new Set(["FRIENDS", "DATING", "CASUAL"]);

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createMatchingStore(initial = {}) {
  return {
    requestsById: toMap(initial.requestsById),
    connectionsById: toMap(initial.connectionsById),
    blocksByUserId: toMap(initial.blocksByUserId),
  };
}

export function createMatchingService(store = createMatchingStore(), { onPersist, isBlockedBetween } = {}) {
  function persist() {
    onPersist?.(store);
  }

  function isBlocked(userA, userB) {
    const aBlocks = store.blocksByUserId.get(userA) ?? [];
    const bBlocks = store.blocksByUserId.get(userB) ?? [];
    return aBlocks.includes(userB) || bBlocks.includes(userA);
  }

  function findActiveConnection(userA, userB, mode) {
    for (const conn of store.connectionsById.values()) {
      if (conn.mode !== mode || conn.status !== "ACTIVE") continue;
      if (
        (conn.userA === userA && conn.userB === userB) ||
        (conn.userA === userB && conn.userB === userA)
      ) {
        return conn;
      }
    }
    return null;
  }

  return {
    handleSendRequest(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const targetUserId = String(body.targetUserId ?? "");
      const mode = String(body.mode ?? "FRIENDS");

      if (!user.ageEligible18Plus) {
        return errorResponse(403, "AGE_18_REQUIRED", "Verified 18+ eligibility required.", correlationId);
      }
      if (!targetUserId || targetUserId === user.userId || !VALID_MODES.has(mode)) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid targetUserId and mode are required.", correlationId);
      }
      if (
        isBlocked(user.userId, targetUserId) ||
        isBlockedBetween?.(user.userId, targetUserId) ||
        (Array.isArray(body.blockedUserIds) && body.blockedUserIds.includes(targetUserId))
      ) {
        return errorResponse(403, "USER_BLOCKED", "Cannot send request to a blocked user.", correlationId);
      }
      if (findActiveConnection(user.userId, targetUserId, mode)) {
        return errorResponse(409, "ALREADY_CONNECTED", "Users are already connected in this mode.", correlationId);
      }

      // Prevent duplicate pending outgoing request
      for (const r of store.requestsById.values()) {
        if (r.senderUserId === user.userId && r.targetUserId === targetUserId && r.mode === mode && r.status === "PENDING") {
          return errorResponse(409, "DUPLICATE_REQUEST", "Connection request already pending.", correlationId);
        }
      }

      // Check for reciprocal pending request -> mutual match!
      for (const r of store.requestsById.values()) {
        if (r.senderUserId === targetUserId && r.targetUserId === user.userId && r.mode === mode && r.status === "PENDING") {
          r.status = "ACCEPTED";
          r.updatedAt = new Date(nowMs).toISOString();
          const connection = {
            id: randomUUID(),
            userA: targetUserId,
            userB: user.userId,
            mode,
            status: "ACTIVE",
            createdAt: new Date(nowMs).toISOString(),
          };
          store.connectionsById.set(connection.id, connection);
          persist();
          return okResponse(201, { request: r, outcome: "MUTUAL_MATCH_CREATED", connection }, correlationId);
        }
      }

      const request = {
        id: randomUUID(),
        senderUserId: user.userId,
        targetUserId,
        mode,
        note: String(body.note ?? "").trim(),
        status: "PENDING",
        createdAt: new Date(nowMs).toISOString(),
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.requestsById.set(request.id, request);
      persist();
      return okResponse(201, { request, outcome: "PENDING_ONE_SIDED", connection: null }, correlationId);
    },

    handleRespondRequest(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const requestId = String(body.requestId ?? "");
      const decision = String(body.decision ?? "");
      const request = store.requestsById.get(requestId);
      if (!request) {
        return errorResponse(404, "REQUEST_NOT_FOUND", "Connection request not found.", correlationId);
      }
      if (request.targetUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Only the recipient can accept or reject a request.", correlationId);
      }
      if (request.status !== "PENDING") {
        return errorResponse(409, "INVALID_TRANSITION", "Request is no longer pending.", correlationId);
      }
      if (decision !== "ACCEPT" && decision !== "REJECT") {
        return errorResponse(400, "VALIDATION_ERROR", "decision must be ACCEPT or REJECT.", correlationId);
      }

      request.status = decision === "ACCEPT" ? "ACCEPTED" : "REJECTED";
      request.updatedAt = new Date(nowMs).toISOString();

      let connection = null;
      if (decision === "ACCEPT") {
        connection = {
          id: randomUUID(),
          userA: request.senderUserId,
          userB: request.targetUserId,
          mode: request.mode,
          status: "ACTIVE",
          createdAt: new Date(nowMs).toISOString(),
        };
        store.connectionsById.set(connection.id, connection);
      }
      persist();
      return okResponse(
        200,
        {
          request,
          outcome: decision === "ACCEPT" ? "MUTUAL_MATCH_CREATED" : "REJECTED",
          connection,
        },
        correlationId,
      );
    },

    handleCancelRequest(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const requestId = String(body.requestId ?? "");
      const request = store.requestsById.get(requestId);
      if (!request) {
        return errorResponse(404, "REQUEST_NOT_FOUND", "Connection request not found.", correlationId);
      }
      if (request.senderUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Only the sender can cancel a pending request.", correlationId);
      }
      if (request.status !== "PENDING") {
        return errorResponse(409, "INVALID_TRANSITION", "Only pending requests can be cancelled.", correlationId);
      }
      request.status = "CANCELLED";
      request.updatedAt = new Date(nowMs).toISOString();
      persist();
      return okResponse(200, { request }, correlationId);
    },

    handleListRequests(_req, { correlationId, user }) {
      const incoming = [];
      const outgoing = [];
      for (const r of store.requestsById.values()) {
        if (r.targetUserId === user.userId) incoming.push(r);
        if (r.senderUserId === user.userId) outgoing.push(r);
      }
      return okResponse(200, { incoming, outgoing }, correlationId);
    },

    handleListMatches(_req, { correlationId, user }) {
      const matches = [...store.connectionsById.values()].filter(
        (c) => c.status === "ACTIVE" && (c.userA === user.userId || c.userB === user.userId),
      );
      return okResponse(200, { matches }, correlationId);
    },
  };
}
