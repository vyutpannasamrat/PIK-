import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

export const SUPPORT_CATEGORIES = [
  { slug: "account-login", name: "Account and Login", isSafetyUrgent: false },
  { slug: "profile-verification", name: "Profile and Verification", isSafetyUrgent: false },
  { slug: "discovery-modes", name: "Friends, Dating and Casual Discovery", isSafetyUrgent: false },
  { slug: "matching-connections", name: "Matching and Connections", isSafetyUrgent: false },
  { slug: "chat-messaging", name: "Chat and Messaging", isSafetyUrgent: false },
  { slug: "voice-video-calls", name: "Voice and Video Calls", isSafetyUrgent: false },
  { slug: "posts-stories-media", name: "Posts, Stories and Media", isSafetyUrgent: false },
  { slug: "payments-subscriptions", name: "Payments and Subscriptions", isSafetyUrgent: false },
  { slug: "duo-wallet-expenses", name: "DUO WALLET and Shared Expenses", isSafetyUrgent: false },
  { slug: "privacy-data-requests", name: "Privacy and Data Requests", isSafetyUrgent: false },
  { slug: "security-suspicious-activity", name: "Security and Suspicious Activity", isSafetyUrgent: true },
  { slug: "harassment-abuse-reports", name: "Harassment, Abuse and User Reports", isSafetyUrgent: true },
  { slug: "technical-problems", name: "Technical Problems", isSafetyUrgent: false },
  { slug: "bugs-feature-issues", name: "Bugs and Feature Issues", isSafetyUrgent: false },
  { slug: "other", name: "Other", isSafetyUrgent: false },
];

export const VALID_STAFF_ROLES = new Set([
  "SUPPORT_AGENT",
  "SENIOR_SUPPORT_AGENT",
  "SUPPORT_MANAGER",
  "SAFETY_SPECIALIST",
  "SYSTEM_ADMIN",
]);

export const VALID_TRANSITIONS = new Map([
  ["SUBMITTED", new Set(["OPEN", "ESCALATED"])],
  ["OPEN", new Set(["ASSIGNED", "IN_PROGRESS", "ESCALATED"])],
  ["ASSIGNED", new Set(["IN_PROGRESS", "WAITING_FOR_USER", "ESCALATED"])],
  ["IN_PROGRESS", new Set(["WAITING_FOR_USER", "RESOLVED", "ESCALATED"])],
  ["WAITING_FOR_USER", new Set(["IN_PROGRESS", "RESOLVED", "ESCALATED"])],
  ["RESOLVED", new Set(["CLOSED", "REOPENED"])],
  ["REOPENED", new Set(["ASSIGNED", "IN_PROGRESS", "ESCALATED"])],
  ["ESCALATED", new Set(["ASSIGNED", "IN_PROGRESS", "RESOLVED"])],
  ["CLOSED", new Set([])],
]);

const DEFAULT_ARTICLES = [
  {
    slug: "how-e2ee-works",
    categorySlug: "chat-messaging",
    title: "How End-to-End Encryption Protects Your Chats",
    body: "Private 1:1 chats are encrypted on your device. Pik Support staff cannot read encrypted messages.",
  },
  {
    slug: "report-harassment-safety",
    categorySlug: "harassment-abuse-reports",
    title: "Reporting Harassment, Impersonation, or Safety Risks",
    body: "Use Safety Support to submit voluntary screenshots and report abusive accounts for human Safety Specialist review.",
  },
  {
    slug: "dpdp-export-and-deletion",
    categorySlug: "privacy-data-requests",
    title: "Exporting Your Data or Deleting Your Account",
    body: "Manage consents, request a DSAR data export, or permanently delete your account from Settings.",
  },
];

const REOPEN_WINDOW_MS = 14 * 24 * 60 * 60 * 1000;

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  if (value && typeof value === "object") return new Map(Object.entries(value));
  return new Map();
}

export function createSupportStore(initial = {}) {
  return {
    tickets: toMap(initial.tickets),
    messagesByTicket: toMap(initial.messagesByTicket),
    internalNotesByTicket: toMap(initial.internalNotesByTicket),
    historyByTicket: toMap(initial.historyByTicket),
    auditEvents: Array.isArray(initial.auditEvents) ? [...initial.auditEvents] : [],
    articles: Array.isArray(initial.articles) && initial.articles.length > 0 ? [...initial.articles] : [...DEFAULT_ARTICLES],
    betaFeedback: Array.isArray(initial.betaFeedback) ? [...initial.betaFeedback] : [],
    ticketSeq: typeof initial.ticketSeq === "number" ? initial.ticketSeq : 1000,
  };
}

function isStaffUser(user) {
  const sid = user?.staffId ?? user?.claims?.staffId;
  const srole = user?.staffRole ?? user?.claims?.staffRole;
  return Boolean(sid && VALID_STAFF_ROLES.has(srole));
}

export function createSupportService(store = createSupportStore(), { onPersist } = {}) {
  const categoryBySlug = new Map(SUPPORT_CATEGORIES.map((c) => [c.slug, c]));

  function persist() {
    onPersist?.(store);
  }

  function recordAudit(staffId, action, ticketId, metadata = {}) {
    store.auditEvents.push({
      id: randomUUID(),
      ticketId,
      staffId,
      action,
      metadata,
      createdAt: new Date().toISOString(),
    });
  }

  return {
    handleGetCategories(_req, { correlationId }) {
      return okResponse(200, { categories: SUPPORT_CATEGORIES }, correlationId);
    },

    handleSearchArticles(req, { correlationId }) {
      const q = (req.query?.q ?? "").trim().toLowerCase();
      const cat = (req.query?.category ?? "").trim();
      const results = store.articles.filter((a) => {
        if (cat && a.categorySlug !== cat) return false;
        if (!q) return true;
        return a.title.toLowerCase().includes(q) || a.body.toLowerCase().includes(q);
      });
      return okResponse(200, { articles: results }, correlationId);
    },

    handleCreateTicket(req, { correlationId, user }) {
      const { categorySlug, subject, description } = req.body ?? {};
      const category = categoryBySlug.get(categorySlug);
      if (!category) {
        return errorResponse(400, "INVALID_CATEGORY", "Valid support categorySlug is required.", correlationId);
      }
      if (!subject?.trim() || !description?.trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "subject and description are required.", correlationId);
      }

      store.ticketSeq += 1;
      const nowIso = new Date(req.nowMs ?? Date.now()).toISOString();
      const id = randomUUID();
      const ticket = {
        id,
        ticketNumber: `PIK-SUP-${store.ticketSeq}`,
        requesterUserId: user.userId,
        categorySlug: category.slug,
        categoryName: category.name,
        subject: subject.trim(),
        description: description.trim(),
        status: "SUBMITTED",
        priority: category.isSafetyUrgent ? "URGENT" : "NORMAL",
        assignedStaffId: null,
        escalationLevel: 0,
        reopenCount: 0,
        resolvedAtMs: null,
        createdAt: nowIso,
        updatedAt: nowIso,
        expectedResponseNotice: category.isSafetyUrgent
          ? "Prioritized for human Safety Specialist review."
          : "Human support typically responds within 24-48 hours.",
      };

      store.tickets.set(id, ticket);
      store.messagesByTicket.set(id, []);
      store.internalNotesByTicket.set(id, []);
      store.historyByTicket.set(id, [
        { fromStatus: "NONE", toStatus: "SUBMITTED", actorUserId: user.userId, actorRole: "CUSTOMER", createdAt: nowIso },
      ]);
      persist();

      return okResponse(201, ticket, correlationId);
    },

    handleListOwnTickets(_req, { correlationId, user }) {
      const own = [...store.tickets.values()].filter((t) => t.requesterUserId === user.userId);
      return okResponse(200, { tickets: own }, correlationId);
    },

    handleGetTicketDetail(req, { correlationId, user }) {
      const ticketId = req.params?.id ?? req.query?.id;
      const ticket = store.tickets.get(ticketId);
      if (!ticket) {
        return errorResponse(404, "TICKET_NOT_FOUND", "Support ticket not found.", correlationId);
      }
      const staff = isStaffUser(user);
      if (!staff && ticket.requesterUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Cannot access another user's support ticket.", correlationId);
      }
      if (staff) {
        recordAudit(user.staffId, "VIEW_TICKET", ticket.id);
        persist();
      }
      const payload = {
        ticket,
        messages: store.messagesByTicket.get(ticket.id) ?? [],
        history: store.historyByTicket.get(ticket.id) ?? [],
        ...(staff ? { internalNotes: store.internalNotesByTicket.get(ticket.id) ?? [] } : {}),
      };
      return okResponse(200, payload, correlationId);
    },

    handleReplyTicket(req, { correlationId, user }) {
      const ticketId = req.params?.id ?? req.body?.ticketId;
      const ticket = store.tickets.get(ticketId);
      if (!ticket) {
        return errorResponse(404, "TICKET_NOT_FOUND", "Support ticket not found.", correlationId);
      }
      const { body, isAiGenerated } = req.body ?? {};
      if (isAiGenerated === true) {
        return errorResponse(400, "AI_SUPPORT_FORBIDDEN", "AI-generated replies are prohibited per ADR-039.", correlationId);
      }
      if (!body?.trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Reply body is required.", correlationId);
      }

      const staff = isStaffUser(user);
      if (!staff && ticket.requesterUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Not authorized to reply to this ticket.", correlationId);
      }

      const nowIso = new Date(req.nowMs ?? Date.now()).toISOString();
      const message = {
        id: randomUUID(),
        ticketId: ticket.id,
        senderType: staff ? "STAFF" : "CUSTOMER",
        senderUserId: user.userId,
        senderStaffId: staff ? user.staffId : null,
        senderDisplayName: staff ? user.staffDisplayName ?? "Pik Support Agent" : "You",
        isHumanAgent: staff,
        body: body.trim(),
        createdAt: nowIso,
      };
      store.messagesByTicket.get(ticket.id).push(message);
      ticket.status = staff ? "WAITING_FOR_USER" : "IN_PROGRESS";
      ticket.updatedAt = nowIso;
      if (staff) recordAudit(user.staffId, "HUMAN_REPLY", ticket.id);
      persist();

      return okResponse(201, message, correlationId);
    },

    handleReopenTicket(req, { correlationId, user }) {
      const ticketId = req.params?.id ?? req.body?.ticketId;
      const ticket = store.tickets.get(ticketId);
      if (!ticket) return errorResponse(404, "TICKET_NOT_FOUND", "Support ticket not found.", correlationId);
      if (ticket.requesterUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Only ticket owner can reopen.", correlationId);
      }
      if (ticket.status !== "RESOLVED") {
        return errorResponse(409, "INVALID_TRANSITION", "Only RESOLVED tickets can be reopened.", correlationId);
      }
      const nowMs = req.nowMs ?? Date.now();
      if (ticket.resolvedAtMs !== null && nowMs - ticket.resolvedAtMs > REOPEN_WINDOW_MS) {
        return errorResponse(409, "REOPEN_WINDOW_EXPIRED", "14-day reopen window has expired.", correlationId);
      }

      const nowIso = new Date(nowMs).toISOString();
      store.historyByTicket.get(ticket.id).push({
        fromStatus: ticket.status,
        toStatus: "REOPENED",
        actorUserId: user.userId,
        actorRole: "CUSTOMER",
        createdAt: nowIso,
      });
      ticket.status = "REOPENED";
      ticket.reopenCount += 1;
      ticket.updatedAt = nowIso;
      persist();
      return okResponse(200, ticket, correlationId);
    },

    handleEscalateTicket(req, { correlationId, user }) {
      const ticketId = req.params?.id ?? req.body?.ticketId;
      const ticket = store.tickets.get(ticketId);
      if (!ticket) return errorResponse(404, "TICKET_NOT_FOUND", "Support ticket not found.", correlationId);
      const staff = isStaffUser(user);
      if (!staff && ticket.requesterUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Not authorized to escalate this ticket.", correlationId);
      }
      const allowed = VALID_TRANSITIONS.get(ticket.status);
      if (!allowed?.has("ESCALATED")) {
        return errorResponse(409, "INVALID_TRANSITION", `Cannot escalate from ${ticket.status}.`, correlationId);
      }
      const nowIso = new Date(req.nowMs ?? Date.now()).toISOString();
      store.historyByTicket.get(ticket.id).push({
        fromStatus: ticket.status,
        toStatus: "ESCALATED",
        actorUserId: user.userId,
        actorRole: staff ? user.staffRole : "CUSTOMER",
        createdAt: nowIso,
      });
      ticket.status = "ESCALATED";
      ticket.escalationLevel += 1;
      ticket.priority = "URGENT";
      ticket.updatedAt = nowIso;
      if (staff) recordAudit(user.staffId, "ESCALATE_TICKET", ticket.id);
      persist();
      return okResponse(200, ticket, correlationId);
    },

    handleStaffUpdateStatus(req, { correlationId, user }) {
      if (!isStaffUser(user)) {
        return errorResponse(403, "STAFF_ROLE_REQUIRED", "Authenticated support staff role required.", correlationId);
      }
      const ticketId = req.params?.id ?? req.body?.ticketId;
      const { toStatus, reason = "" } = req.body ?? {};
      const ticket = store.tickets.get(ticketId);
      if (!ticket) return errorResponse(404, "TICKET_NOT_FOUND", "Support ticket not found.", correlationId);

      const allowed = VALID_TRANSITIONS.get(ticket.status);
      if (!allowed?.has(toStatus)) {
        return errorResponse(409, "INVALID_TRANSITION", `Invalid transition ${ticket.status} -> ${toStatus}.`, correlationId);
      }
      const nowMs = req.nowMs ?? Date.now();
      const nowIso = new Date(nowMs).toISOString();
      store.historyByTicket.get(ticket.id).push({
        fromStatus: ticket.status,
        toStatus,
        actorUserId: user.userId,
        actorRole: user.staffRole,
        note: reason,
        createdAt: nowIso,
      });
      ticket.status = toStatus;
      if (toStatus === "RESOLVED") {
        ticket.resolvedAtMs = nowMs;
        ticket.resolutionReason = reason;
      }
      ticket.updatedAt = nowIso;
      recordAudit(user.staffId, "STATUS_CHANGE", ticket.id, { toStatus });
      persist();
      return okResponse(200, ticket, correlationId);
    },

    handleStaffAddInternalNote(req, { correlationId, user }) {
      if (!isStaffUser(user)) {
        return errorResponse(403, "STAFF_ROLE_REQUIRED", "Authenticated support staff role required.", correlationId);
      }
      const ticketId = req.params?.id ?? req.body?.ticketId;
      const { noteBody } = req.body ?? {};
      const ticket = store.tickets.get(ticketId);
      if (!ticket) return errorResponse(404, "TICKET_NOT_FOUND", "Support ticket not found.", correlationId);
      if (!noteBody?.trim()) return errorResponse(400, "VALIDATION_ERROR", "noteBody required.", correlationId);

      const note = {
        id: randomUUID(),
        ticketId: ticket.id,
        authorStaffId: user.staffId,
        noteBody: noteBody.trim(),
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      store.internalNotesByTicket.get(ticket.id).push(note);
      recordAudit(user.staffId, "ADD_INTERNAL_NOTE", ticket.id);
      persist();
      return okResponse(201, note, correlationId);
    },

    handleSubmitBetaFeedback(req, { correlationId, user }) {
      const {
        betaConsentGranted,
        severity = "MEDIUM",
        category = "BUG",
        affectedFeature = "GENERAL",
        appVersion = "0.1.0-alpha",
        androidApiLevel = null,
        summary,
      } = req.body ?? {};
      if (betaConsentGranted !== true) {
        return errorResponse(403, "BETA_CONSENT_REQUIRED", "Informed beta-testing consent is required.", correlationId);
      }
      const VALID_SEVERITIES = new Set(["CRITICAL", "HIGH", "MEDIUM", "LOW"]);
      const VALID_CATEGORIES = new Set(["CRASH", "BUG", "UI", "PERFORMANCE", "WORKFLOW", "MISSING_FEATURE", "RECOMMENDATION", "MESSAGING", "NOTIFICATION", "SAFETY", "PRIVACY", "SUGGESTION"]);
      if (!VALID_SEVERITIES.has(severity) || !VALID_CATEGORIES.has(category) || !String(summary ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid severity, category, and non-empty summary required.", correlationId);
      }
      if (!Array.isArray(store.betaFeedback)) store.betaFeedback = [];
      const item = {
        id: randomUUID(),
        reporterUserId: user.userId,
        severity,
        category,
        affectedFeature: String(affectedFeature).trim(),
        appVersion: String(appVersion).trim(),
        androidApiLevel,
        summary: String(summary).trim(),
        status: "TRIAGE_OPEN",
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      store.betaFeedback.push(item);
      persist();
      return okResponse(201, item, correlationId);
    },

    handleListBetaFeedback(_req, { correlationId, user }) {
      if (!isStaffUser(user)) {
        return errorResponse(403, "STAFF_ROLE_REQUIRED", "Staff role required to review closed-beta feedback.", correlationId);
      }
      return okResponse(200, { feedback: store.betaFeedback ?? [] }, correlationId);
    },
  };
}
