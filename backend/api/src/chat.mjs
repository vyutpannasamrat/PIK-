import { errorResponse, okResponse } from "./middleware.mjs";

/**
 * /api/v1/chat/messages — Zero plaintext server access (ADR-018) + idempotency + monotonic sequence.
 */
export function createChatRelay(store = { messages: [], seqByConv: new Map() }) {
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

    const existing = store.messages.find(
      (m) => m.conversationId === conversationId && m.clientIdempotencyKey === clientIdempotencyKey,
    );
    if (existing) {
      return okResponse(200, existing, correlationId);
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
