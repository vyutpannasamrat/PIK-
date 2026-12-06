import test from "node:test";
import assert from "node:assert/strict";
import { withZeroTrustGuard } from "../src/middleware.mjs";
import { createSupportService, createSupportStore, SUPPORT_CATEGORIES } from "../src/support.mjs";

test("F-28 Customer Support enforces 15 categories, IDOR protection, internal note isolation, and human-only replies", () => {
  const store = createSupportStore();
  const svc = createSupportService(store);

  const getCats = withZeroTrustGuard(svc.handleGetCategories);
  const catsRes = getCats({ authUser: { userId: "u1" } });
  assert.equal(catsRes.status, 200);
  assert.equal(catsRes.body.data.categories.length, 15);
  assert.equal(SUPPORT_CATEGORIES.length, 15);

  const createTicket = withZeroTrustGuard(svc.handleCreateTicket);
  const created = createTicket({
    authUser: { userId: "u1" },
    body: {
      categorySlug: "harassment-abuse-reports",
      subject: "Impersonation report",
      description: "Account is impersonating me.",
    },
  });
  assert.equal(created.status, 201);
  assert.equal(created.body.data.status, "SUBMITTED");
  assert.equal(created.body.data.priority, "URGENT");
  const ticketId = created.body.data.id;

  // IDOR check: another customer cannot view u1's ticket
  const getDetail = withZeroTrustGuard(svc.handleGetTicketDetail);
  const idorAttempt = getDetail({ authUser: { userId: "u2" }, params: { id: ticketId } });
  assert.equal(idorAttempt.status, 403);

  // Staff adds internal note
  const addNote = withZeroTrustGuard(svc.handleStaffAddInternalNote);
  const noteRes = addNote({
    authUser: { userId: "staff-u1", staffId: "st-1", staffRole: "SAFETY_SPECIALIST" },
    body: { ticketId, noteBody: "Escalate to Trust & Safety lead." },
  });
  assert.equal(noteRes.status, 201);

  // Customer view must NEVER see internalNotes
  const customerView = getDetail({ authUser: { userId: "u1" }, params: { id: ticketId } });
  assert.equal(customerView.status, 200);
  assert.equal("internalNotes" in customerView.body.data, false);

  // Staff view sees internalNotes and logs audit event
  const staffView = getDetail({
    authUser: { userId: "staff-u1", staffId: "st-1", staffRole: "SAFETY_SPECIALIST" },
    params: { id: ticketId },
  });
  assert.equal(staffView.status, 200);
  assert.equal(staffView.body.data.internalNotes.length, 1);
  assert.ok(store.auditEvents.some((e) => e.action === "VIEW_TICKET" && e.ticketId === ticketId));

  // AI-generated reply must be rejected
  const reply = withZeroTrustGuard(svc.handleReplyTicket);
  const aiAttempt = reply({
    authUser: { userId: "staff-u1", staffId: "st-1", staffRole: "SAFETY_SPECIALIST" },
    body: { ticketId, body: "Automated AI response", isAiGenerated: true },
  });
  assert.equal(aiAttempt.status, 400);
  assert.equal(aiAttempt.body.error.code, "AI_SUPPORT_FORBIDDEN");
});

test("F-28 Customer Support enforces valid ticket lifecycle transitions and 14-day reopen window", () => {
  const store = createSupportStore();
  const svc = createSupportService(store);
  const createTicket = withZeroTrustGuard(svc.handleCreateTicket);
  const updateStatus = withZeroTrustGuard(svc.handleStaffUpdateStatus);
  const reopen = withZeroTrustGuard(svc.handleReopenTicket);

  const created = createTicket({
    authUser: { userId: "u1" },
    nowMs: 1_000_000,
    body: { categorySlug: "account-login", subject: "Login issue", description: "Cannot sign in." },
  });
  const ticketId = created.body.data.id;
  const staffUser = { userId: "staff-u1", staffId: "st-1", staffRole: "SUPPORT_AGENT" };

  // Invalid jump SUBMITTED -> CLOSED
  const badJump = updateStatus({ authUser: staffUser, body: { ticketId, toStatus: "CLOSED" } });
  assert.equal(badJump.status, 409);

  // Valid lifecycle: SUBMITTED -> OPEN -> IN_PROGRESS -> RESOLVED
  assert.equal(updateStatus({ authUser: staffUser, body: { ticketId, toStatus: "OPEN" } }).status, 200);
  assert.equal(updateStatus({ authUser: staffUser, body: { ticketId, toStatus: "IN_PROGRESS" } }).status, 200);
  const resolved = updateStatus({
    authUser: staffUser,
    nowMs: 2_000_000,
    body: { ticketId, toStatus: "RESOLVED", reason: "Session reset verified" },
  });
  assert.equal(resolved.status, 200);

  // Reopen within 14 days succeeds
  const reopened = reopen({ authUser: { userId: "u1" }, nowMs: 3_000_000, body: { ticketId } });
  assert.equal(reopened.status, 200);
  assert.equal(reopened.body.data.status, "REOPENED");

  // Re-resolve and test expired 14-day reopen window
  updateStatus({ authUser: staffUser, body: { ticketId, toStatus: "IN_PROGRESS" } });
  updateStatus({ authUser: staffUser, nowMs: 4_000_000, body: { ticketId, toStatus: "RESOLVED", reason: "Fixed" } });
  const expired = reopen({
    authUser: { userId: "u1" },
    nowMs: 4_000_000 + 15 * 24 * 60 * 60 * 1000,
    body: { ticketId },
  });
  assert.equal(expired.status, 409);
  assert.equal(expired.body.error.code, "REOPEN_WINDOW_EXPIRED");
});
