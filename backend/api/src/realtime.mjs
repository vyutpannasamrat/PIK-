import { errorResponse, okResponse } from "./middleware.mjs";

const ALLOWED_EVENT_TYPES = new Set([
  "MESSAGE_SENT",
  "MESSAGE_DELIVERED",
  "PRESENCE_UPDATE",
  "TYPING_INDICATOR",
  "CONNECTION_EVENT",
  "EXPERIENCE_UPDATE",
  "NOTIFICATION_EVENT",
]);

export function createRealtimeStore(initial = {}) {
  return {
    events: Array.isArray(initial.events) ? [...initial.events] : [],
    seenEventIds: new Set(initial.seenEventIds ?? []),
    seq: typeof initial.seq === "number" ? initial.seq : 0,
  };
}

export function createRealtimeService(store = createRealtimeStore(), { onPersist } = {}) {
  function persist() {
    onPersist?.(store);
  }

  return {
    handlePublishEvent(req, { correlationId, user }) {
      const { eventId, type, recipientUserIds = [], payload = {} } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!eventId || !ALLOWED_EVENT_TYPES.has(type)) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid eventId and type are required.", correlationId);
      }
      if (store.seenEventIds.has(eventId)) {
        const existing = store.events.find((e) => e.eventId === eventId);
        return okResponse(200, { deduplicated: true, event: existing }, correlationId);
      }
      store.seq += 1;
      const evt = {
        seq: store.seq,
        eventId,
        type,
        actorUserId: user.userId,
        recipientUserIds: Array.isArray(recipientUserIds) ? recipientUserIds.map(String) : [],
        payload,
        createdAt: new Date(nowMs).toISOString(),
      };
      store.seenEventIds.add(eventId);
      store.events.push(evt);
      persist();
      return okResponse(201, { deduplicated: false, event: evt }, correlationId);
    },

    handlePollEvents(req, { correlationId, user }) {
      const sinceSeq = Number(req.query?.sinceSeq ?? 0);
      const events = store.events.filter(
        (e) =>
          e.seq > sinceSeq &&
          (e.actorUserId === user.userId || e.recipientUserIds.includes(user.userId)),
      );
      return okResponse(200, { latestSeq: store.seq, events }, correlationId);
    },
  };
}
