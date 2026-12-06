import { errorResponse, okResponse } from "./middleware.mjs";

/**
 * /api/v1/chat/messages — Zero plaintext server access (ADR-018), block enforcement (REM-025),
 * first-message anti-spam cap (REM-052), idempotency, and monotonic sequence numbers.
 */
export function createChatRelay(
  store = { messages: [], seqByConv: new Map(), firstContactsBySender: new Map() },
) {
  if (!store.firstContactsBySender) {
    store.firstContactsBySender = new Map();
  }

  return function handleSendMessage(req, { correlationId, user }) {
    const { conversationId, clientIdempotencyKey, ciphertextB64, plaintextBody } = req.body ?? {};
    if (plaintextBody !== undefined) {
      return errorResponse(400, "PLAINTEXT_FORBIDDEN", "Private messages must be E2EE ciphertext.", correlationId);
    }
    if (!conversationId || !clientIdempotencyKey || !ciphertextB64) {
      return errorResponse(400, "VALIDATION_ERROR", "conversationId, clientIdempotencyKey, and ciphertextB64 required.", correlationId);
    }
    const members = req.conversationMembers ?? new Set();
    if (!members.has(user.userId)) {
      return errorResponse(403, "FORBIDDEN", "Not a member of this conversation.", correlationId);
    }
    if (req.isBlocked === true || req.blockedByRecipient === true) {
      return errorResponse(403, "USER_BLOCKED", "Messaging is blocked between these participants.", correlationId);
    }

    const existing = store.messages.find(
      (m) => m.conversationId === conversationId && m.clientIdempotencyKey === clientIdempotencyKey,
    );
    if (existing) {
      return okResponse(200, existing, correlationId);
    }

    const isColdFirstContact =
      req.isFirstContact === true ||
      (store.seqByConv.get(conversationId) === undefined &&
        typeof req.senderAccountAgeDays === "number" &&
        req.senderAccountAgeDays < 30);

    if (isColdFirstContact) {
      const maxColdIntrosPerDay = req.maxColdIntrosPerDay ?? 10;
      const currentCount = store.firstContactsBySender.get(user.userId) ?? 0;
      if (currentCount >= maxColdIntrosPerDay) {
        return errorResponse(
          429,
          "FIRST_MESSAGE_RATE_LIMITED",
          "Daily first-message limit reached for new accounts.",
          correlationId,
        );
      }
      store.firstContactsBySender.set(user.userId, currentCount + 1);
    }

    const nextSeq = (store.seqByConv.get(conversationId) ?? 0) + 1;
    store.seqByConv.set(conversationId, nextSeq);
    const saved = {
      conversationId,
      senderId: user.userId,
      clientIdempotencyKey,
      sequenceNumber: nextSeq,
      ciphertextB64,
      deliveryState: "SENT",
    };
    store.messages.push(saved);
    return okResponse(201, saved, correlationId);
  };
}
