import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createChatStore(initial = {}) {
  return {
    messages: Array.isArray(initial.messages) ? [...initial.messages] : [],
    seqByConv: toMap(initial.seqByConv),
    firstContactsBySender: toMap(initial.firstContactsBySender),
    conversationsById: toMap(initial.conversationsById),
    preKeyBundlesByUserId: toMap(initial.preKeyBundlesByUserId),
  };
}

/**
 * /api/v1/chat/* — Persistent messaging relay with zero plaintext server analysis,
 * block enforcement (REM-025), first-message anti-spam cap (REM-052), idempotency,
 * monotonic sequence numbers, delivery/read states, and deletion tombstones.
 */
export function createChatRelay(
  store = createChatStore(),
  { onPersist, isBlockedBetween } = {},
) {
  if (!store.firstContactsBySender) store.firstContactsBySender = new Map();
  if (!store.conversationsById) store.conversationsById = new Map();
  if (!store.preKeyBundlesByUserId) store.preKeyBundlesByUserId = new Map();

  function persist() {
    onPersist?.(store);
  }

  function handleSendMessage(req, { correlationId, user }) {
    const {
      conversationId,
      clientIdempotencyKey,
      ciphertextB64,
      plaintextBody,
      mediaRef = null,
      recipientUserId = null,
      replyToMessageId = null,
    } = req.body ?? {};

    if (plaintextBody !== undefined) {
      return errorResponse(400, "PLAINTEXT_FORBIDDEN", "Private messages must be E2EE ciphertext.", correlationId);
    }
    if (!conversationId || !clientIdempotencyKey || !ciphertextB64) {
      return errorResponse(400, "VALIDATION_ERROR", "conversationId, clientIdempotencyKey, and ciphertextB64 required.", correlationId);
    }

    const existingConv = store.conversationsById.get(conversationId);
    const members = req.conversationMembers instanceof Set && req.conversationMembers.size > 0
      ? req.conversationMembers
      : new Set(existingConv?.members ?? []);

    if (!members.has(user.userId)) {
      return errorResponse(403, "FORBIDDEN", "Not a member of this conversation.", correlationId);
    }

    const otherMembers = [...members].filter((m) => m !== user.userId);
    const blockedBySafety = otherMembers.some((other) => isBlockedBetween?.(user.userId, other));
    if (req.isBlocked === true || req.blockedByRecipient === true || blockedBySafety) {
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

    const nowIso = new Date(req.nowMs ?? Date.now()).toISOString();
    if (!existingConv) {
      store.conversationsById.set(conversationId, {
        id: conversationId,
        members: [...members],
        createdAt: nowIso,
        updatedAt: nowIso,
      });
    } else {
      existingConv.updatedAt = nowIso;
    }

    const nextSeq = (store.seqByConv.get(conversationId) ?? 0) + 1;
    store.seqByConv.set(conversationId, nextSeq);
    const saved = {
      id: randomUUID(),
      conversationId,
      senderId: user.userId,
      recipientUserId,
      replyToMessageId,
      clientIdempotencyKey,
      sequenceNumber: nextSeq,
      ciphertextB64,
      mediaRef,
      reactions: {},
      deliveryState: "SENT",
      deletedForAll: false,
      editedAt: null,
      createdAt: nowIso,
    };
    store.messages.push(saved);
    persist();
    return okResponse(201, saved, correlationId);
  }

  handleSendMessage.handleListConversations = (_req, { correlationId, user }) => {
    const conversations = [...store.conversationsById.values()].filter((c) =>
      c.members.includes(user.userId),
    );
    return okResponse(200, { conversations }, correlationId);
  };

  handleSendMessage.handleGetMessages = (req, { correlationId, user }) => {
    const conversationId = req.query?.conversationId;
    if (!conversationId) {
      return errorResponse(400, "VALIDATION_ERROR", "conversationId is required.", correlationId);
    }
    const conv = store.conversationsById.get(conversationId);
    if (!conv) {
      return errorResponse(404, "CONVERSATION_NOT_FOUND", "Conversation not found.", correlationId);
    }
    if (!conv.members.includes(user.userId)) {
      return errorResponse(403, "FORBIDDEN", "Not a member of this conversation.", correlationId);
    }
    const beforeSeq = req.query?.beforeSeq ? Number(req.query.beforeSeq) : null;
    const limit = Math.min(Math.max(Number(req.query?.limit ?? 50), 1), 100);
    const allSorted = store.messages
      .filter((m) => m.conversationId === conversationId && (beforeSeq === null || m.sequenceNumber < beforeSeq))
      .sort((a, b) => a.sequenceNumber - b.sequenceNumber);
    const messages = allSorted.slice(-limit);
    return okResponse(200, { conversationId, messages, hasMore: allSorted.length > messages.length }, correlationId);
  };

  handleSendMessage.handleUpdateDeliveryState = (req, { correlationId, user }) => {
    const { messageId, state } = req.body ?? {};
    if (state !== "DELIVERED" && state !== "READ") {
      return errorResponse(400, "INVALID_STATE", "state must be DELIVERED or READ.", correlationId);
    }
    const msg = store.messages.find((m) => m.id === messageId);
    if (!msg) return errorResponse(404, "MESSAGE_NOT_FOUND", "Message not found.", correlationId);
    const conv = store.conversationsById.get(msg.conversationId);
    if (!conv || !conv.members.includes(user.userId)) {
      return errorResponse(403, "FORBIDDEN", "Not a member of this conversation.", correlationId);
    }
    if (msg.senderId === user.userId) {
      return errorResponse(403, "FORBIDDEN", "Sender cannot mark own message as DELIVERED/READ.", correlationId);
    }
    msg.deliveryState = state;
    persist();
    return okResponse(200, msg, correlationId);
  };

  handleSendMessage.handleDeleteMessage = (req, { correlationId, user }) => {
    const { messageId } = req.body ?? {};
    const msg = store.messages.find((m) => m.id === messageId);
    if (!msg) return errorResponse(404, "MESSAGE_NOT_FOUND", "Message not found.", correlationId);
    if (msg.senderId !== user.userId) {
      return errorResponse(403, "FORBIDDEN", "Only the sender can delete this message.", correlationId);
    }
    msg.deletedForAll = true;
    msg.ciphertextB64 = "";
    msg.mediaRef = null;
    persist();
    return okResponse(200, msg, correlationId);
  };

  handleSendMessage.handleEditMessage = (req, { correlationId, user }) => {
    const { messageId, ciphertextB64, plaintextBody } = req.body ?? {};
    if (plaintextBody !== undefined) {
      return errorResponse(400, "PLAINTEXT_FORBIDDEN", "Edited messages must be E2EE ciphertext.", correlationId);
    }
    if (!messageId || !ciphertextB64) {
      return errorResponse(400, "VALIDATION_ERROR", "messageId and ciphertextB64 required.", correlationId);
    }
    const msg = store.messages.find((m) => m.id === messageId);
    if (!msg) return errorResponse(404, "MESSAGE_NOT_FOUND", "Message not found.", correlationId);
    if (msg.senderId !== user.userId) {
      return errorResponse(403, "FORBIDDEN", "Only the sender can edit this message.", correlationId);
    }
    if (msg.deletedForAll) {
      return errorResponse(400, "MESSAGE_DELETED", "Cannot edit a deleted message.", correlationId);
    }
    msg.ciphertextB64 = ciphertextB64;
    msg.editedAt = new Date(req.nowMs ?? Date.now()).toISOString();
    persist();
    return okResponse(200, msg, correlationId);
  };

  const PRIMARY_REACTIONS = new Set(["HAPPY", "SAD", "ROSE", "ANGRY"]);
  handleSendMessage.handleReactToMessage = (req, { correlationId, user }) => {
    const { messageId, reaction } = req.body ?? {};
    if (!PRIMARY_REACTIONS.has(reaction)) {
      return errorResponse(400, "INVALID_REACTION", "Reaction must be HAPPY, SAD, ROSE, or ANGRY.", correlationId);
    }
    const msg = store.messages.find((m) => m.id === messageId);
    if (!msg) return errorResponse(404, "MESSAGE_NOT_FOUND", "Message not found.", correlationId);
    const conv = store.conversationsById.get(msg.conversationId);
    if (!conv || !conv.members.includes(user.userId)) {
      return errorResponse(403, "FORBIDDEN", "Not a member of this conversation.", correlationId);
    }
    msg.reactions = { ...(msg.reactions ?? {}), [user.userId]: reaction };
    persist();
    return okResponse(200, msg, correlationId);
  };

  handleSendMessage.handleUploadPreKeyBundle = (req, { correlationId, user }) => {
    const { identityKeyPublicB64, signedPreKeyPublicB64, signedPreKeySignatureB64, oneTimePreKeys = [] } = req.body ?? {};
    if (!identityKeyPublicB64 || !signedPreKeyPublicB64 || !signedPreKeySignatureB64) {
      return errorResponse(400, "VALIDATION_ERROR", "identityKeyPublicB64, signedPreKeyPublicB64, and signedPreKeySignatureB64 required.", correlationId);
    }
    const existing = store.preKeyBundlesByUserId.get(user.userId);
    const mergedOpks = [
      ...(existing?.oneTimePreKeys ?? []),
      ...(Array.isArray(oneTimePreKeys) ? oneTimePreKeys.map((k) => String(k)) : []),
    ];
    store.preKeyBundlesByUserId.set(user.userId, {
      userId: user.userId,
      identityKeyPublicB64: String(identityKeyPublicB64),
      signedPreKeyPublicB64: String(signedPreKeyPublicB64),
      signedPreKeySignatureB64: String(signedPreKeySignatureB64),
      oneTimePreKeys: mergedOpks,
      updatedAt: new Date(req.nowMs ?? Date.now()).toISOString(),
    });
    persist();
    return okResponse(201, { uploaded: true, availableOneTimePreKeys: mergedOpks.length }, correlationId);
  };

  handleSendMessage.handleFetchPreKeyBundle = (req, { correlationId }) => {
    const targetUserId = req.query?.userId;
    if (!targetUserId) {
      return errorResponse(400, "VALIDATION_ERROR", "userId query parameter is required.", correlationId);
    }
    const bundle = store.preKeyBundlesByUserId.get(targetUserId);
    if (!bundle) {
      return errorResponse(404, "PREKEY_BUNDLE_NOT_FOUND", "No prekey bundle registered for user.", correlationId);
    }
    const oneTimePreKey = bundle.oneTimePreKeys.length > 0 ? bundle.oneTimePreKeys.shift() : null;
    persist();
    return okResponse(
      200,
      {
        userId: bundle.userId,
        identityKeyPublicB64: bundle.identityKeyPublicB64,
        signedPreKeyPublicB64: bundle.signedPreKeyPublicB64,
        signedPreKeySignatureB64: bundle.signedPreKeySignatureB64,
        oneTimePreKey,
      },
      correlationId,
    );
  };

  return handleSendMessage;
}
