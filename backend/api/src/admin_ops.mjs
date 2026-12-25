import { createHash, createHmac, randomBytes, randomUUID, scryptSync, timingSafeEqual } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

export const STAFF_ROLE_PERMISSIONS = Object.freeze({
  SUPPORT_AGENT: new Set(["support:read", "support:reply", "support:assign", "dashboard:read"]),
  MODERATOR: new Set(["moderation:read", "moderation:decide_minor", "moderation:evidence_read", "dashboard:read"]),
  SENIOR_MODERATOR: new Set([
    "moderation:read",
    "moderation:decide_minor",
    "moderation:decide_consequential",
    "moderation:evidence_read",
    "dashboard:read",
  ]),
  TRUST_SAFETY_ADMIN: new Set([
    "moderation:read",
    "moderation:decide_minor",
    "moderation:decide_consequential",
    "moderation:evidence_read",
    "moderation:legal_hold",
    "audit:read",
    "dashboard:read",
    "outbox:manage",
  ]),
  OPS_ADMIN: new Set(["support:read", "support:reply", "support:assign", "dashboard:read", "audit:read", "outbox:manage"]),
  SECURITY_ADMIN: new Set(["staff:manage", "audit:read", "dashboard:read", "outbox:manage"]),
});

function hashPassword(password, salt = randomBytes(16).toString("hex")) {
  return `${salt}:${scryptSync(password, salt, 64).toString("hex")}`;
}

function verifyPassword(password, stored) {
  const [salt, expectedHex] = String(stored ?? "").split(":");
  if (!salt || !expectedHex) return false;
  const actual = scryptSync(password, salt, 64);
  const expected = Buffer.from(expectedHex, "hex");
  return actual.length === expected.length && timingSafeEqual(actual, expected);
}

function sha256(input) {
  return createHash("sha256").update(String(input)).digest("hex");
}

function signStaffJwt(payload, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const body = Buffer.from(JSON.stringify(payload)).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${body}`).digest("base64url");
  return `${header}.${body}.${sig}`;
}

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createAdminStore(initial = {}) {
  return {
    staffById: toMap(initial.staffById),
    staffIdByEmail: toMap(initial.staffIdByEmail),
    revokedStaffIds: new Set(initial.revokedStaffIds ?? []),
    modNotesByCaseId: toMap(initial.modNotesByCaseId),
    legalHoldCaseIds: new Set(initial.legalHoldCaseIds ?? []),
    evidenceAccessLogs: Array.isArray(initial.evidenceAccessLogs) ? [...initial.evidenceAccessLogs] : [],
    chainedAuditLogs: Array.isArray(initial.chainedAuditLogs) ? [...initial.chainedAuditLogs] : [],
  };
}

export function createAdminOpsService(
  store = createAdminStore(),
  {
    safetyStore,
    supportStore,
    jwtSecret = process.env.SUPABASE_JWT_SECRET || "pik-local-dev-jwt-secret-change-in-prod",
    onPersist,
    onPersistSafety,
    onPersistSupport,
  } = {},
) {
  function persist() {
    onPersist?.(store);
  }

  function appendChainedAudit(staffId, action, targetId, metadata = {}, nowMs = Date.now()) {
    const prevHash = store.chainedAuditLogs.length > 0
      ? store.chainedAuditLogs[store.chainedAuditLogs.length - 1].entryHash
      : "GENESIS";
    const createdAt = new Date(nowMs).toISOString();
    const entryCore = { id: randomUUID(), prevHash, staffId, action, targetId, metadata, createdAt };
    const entryHash = sha256(JSON.stringify(entryCore));
    const entry = { ...entryCore, entryHash };
    store.chainedAuditLogs.push(entry);
    return entry;
  }

  function requireStaffPermission(user, permission, correlationId) {
    if (!user?.claims?.staff_verified || !user?.claims?.staffRole) {
      return { error: errorResponse(403, "STAFF_AUTH_REQUIRED", "Verified staff authentication required.", correlationId) };
    }
    const staffId = user.claims.staffId ?? user.userId;
    if (store.revokedStaffIds.has(staffId)) {
      return { error: errorResponse(401, "STAFF_SUSPENDED", "Staff account is suspended or revoked.", correlationId) };
    }
    const role = user.claims.staffRole;
    const perms = STAFF_ROLE_PERMISSIONS[role];
    if (!perms || !perms.has(permission)) {
      return { error: errorResponse(403, "INSUFFICIENT_PERMISSION", `Role ${role} lacks ${permission}.`, correlationId) };
    }
    return { staffId, role };
  }

  return {
    // Seed or provision staff account programmatically in tests/bootstrap
    provisionStaff({ staffId = randomUUID(), email, displayName, role, password }) {
      if (!STAFF_ROLE_PERMISSIONS[role]) throw new Error(`Invalid staff role: ${role}`);
      const normEmail = email.trim().toLowerCase();
      const staff = {
        staffId,
        email: normEmail,
        displayName,
        role,
        passwordHash: hashPassword(password),
        status: "ACTIVE",
        createdAt: new Date().toISOString(),
      };
      store.staffById.set(staffId, staff);
      store.staffIdByEmail.set(normEmail, staffId);
      persist();
      return staff;
    },

    handleStaffLogin(req, { correlationId }) {
      const { email, password } = req.body ?? {};
      const normEmail = String(email ?? "").trim().toLowerCase();
      const staffId = store.staffIdByEmail.get(normEmail);
      const staff = staffId ? store.staffById.get(staffId) : null;
      if (!staff || !verifyPassword(String(password ?? ""), staff.passwordHash)) {
        return errorResponse(401, "INVALID_STAFF_CREDENTIALS", "Invalid staff credentials.", correlationId);
      }
      if (staff.status !== "ACTIVE" || store.revokedStaffIds.has(staff.staffId)) {
        return errorResponse(403, "STAFF_SUSPENDED", "Staff account is suspended or revoked.", correlationId);
      }
      const nowSec = Math.floor((req.nowMs ?? Date.now()) / 1000);
      const token = signStaffJwt(
        {
          sub: staff.staffId,
          staffId: staff.staffId,
          staffRole: staff.role,
          role: staff.role === "SENIOR_MODERATOR" || staff.role === "TRUST_SAFETY_ADMIN" ? "MODERATOR" : staff.role,
          staff_verified: true,
          iat: nowSec,
          exp: nowSec + 3600,
        },
        jwtSecret,
      );
      appendChainedAudit(staff.staffId, "STAFF_LOGIN", staff.staffId, { role: staff.role }, req.nowMs);
      persist();
      return okResponse(
        200,
        {
          staffId: staff.staffId,
          displayName: staff.displayName,
          role: staff.role,
          permissions: [...STAFF_ROLE_PERMISSIONS[staff.role]],
          accessToken: token,
        },
        correlationId,
      );
    },

    handleListStaff(_req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "staff:manage", correlationId);
      if (authz.error) return authz.error;
      const staff = [...store.staffById.values()].map(({ staffId, email, displayName, role, status }) => ({
        staffId,
        email,
        displayName,
        role,
        status,
      }));
      return okResponse(200, { staff }, correlationId);
    },

    handleSuspendStaff(req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "staff:manage", correlationId);
      if (authz.error) return authz.error;
      const { targetStaffId } = req.body ?? {};
      const target = store.staffById.get(targetStaffId);
      if (!target) return errorResponse(404, "STAFF_NOT_FOUND", "Staff member not found.", correlationId);
      target.status = "SUSPENDED";
      store.revokedStaffIds.add(targetStaffId);
      appendChainedAudit(authz.staffId, "STAFF_SUSPENDED", targetStaffId, {}, req.nowMs);
      persist();
      return okResponse(200, { staffId: targetStaffId, status: "SUSPENDED" }, correlationId);
    },

    handleListModerationQueue(req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "moderation:read", correlationId);
      if (authz.error) return authz.error;
      const statusFilter = req.query?.status ?? null;
      const cases = [...(safetyStore?.casesById?.values() ?? [])].filter(
        (c) => !statusFilter || c.status === statusFilter,
      );
      return okResponse(200, { cases }, correlationId);
    },

    handleAddModeratorNote(req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "moderation:read", correlationId);
      if (authz.error) return authz.error;
      const { caseId, noteBody } = req.body ?? {};
      const modCase = safetyStore?.casesById?.get(caseId);
      if (!modCase) return errorResponse(404, "CASE_NOT_FOUND", "Case not found.", correlationId);
      if (!String(noteBody ?? "").trim()) return errorResponse(400, "VALIDATION_ERROR", "noteBody required.", correlationId);
      const note = {
        id: randomUUID(),
        caseId,
        staffId: authz.staffId,
        noteBody: String(noteBody).trim(),
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      const list = store.modNotesByCaseId.get(caseId) ?? [];
      list.push(note);
      store.modNotesByCaseId.set(caseId, list);
      appendChainedAudit(authz.staffId, "MODERATOR_NOTE_ADDED", caseId, {}, req.nowMs);
      persist();
      return okResponse(201, note, correlationId);
    },

    handleAccessCaseEvidence(req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "moderation:evidence_read", correlationId);
      if (authz.error) return authz.error;
      const caseId = req.query?.caseId;
      const modCase = safetyStore?.casesById?.get(caseId);
      if (!modCase) return errorResponse(404, "CASE_NOT_FOUND", "Case not found.", correlationId);
      const evidencePayload = {
        caseId: modCase.id,
        category: modCase.category,
        evidenceRefs: modCase.evidenceRefs ?? [],
        integritySha256: sha256(JSON.stringify(modCase.evidenceRefs ?? [])),
        legalHold: store.legalHoldCaseIds.has(caseId),
      };
      store.evidenceAccessLogs.push({
        id: randomUUID(),
        caseId,
        staffId: authz.staffId,
        accessedAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      });
      appendChainedAudit(authz.staffId, "EVIDENCE_ACCESSED", caseId, { integritySha256: evidencePayload.integritySha256 }, req.nowMs);
      persist();
      return okResponse(200, evidencePayload, correlationId);
    },

    handleDecideModerationCase(req, { correlationId, user }) {
      const { caseId, decision, rationale = "" } = req.body ?? {};
      const isConsequential = decision === "TEMPORARY_RESTRICTION" || decision === "SUSPENDED";
      const perm = isConsequential ? "moderation:decide_consequential" : "moderation:decide_minor";
      const authz = requireStaffPermission(user, perm, correlationId);
      if (authz.error) return authz.error;

      const modCase = safetyStore?.casesById?.get(caseId);
      if (!modCase) return errorResponse(404, "CASE_NOT_FOUND", "Case not found.", correlationId);
      if (!decision) return errorResponse(400, "VALIDATION_ERROR", "decision is required.", correlationId);

      modCase.status = "DECIDED";
      modCase.decision = decision;
      modCase.rationale = String(rationale).trim();
      modCase.decidedByStaffId = authz.staffId;
      modCase.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      onPersistSafety?.(safetyStore);

      const audit = appendChainedAudit(authz.staffId, "MODERATION_DECISION", caseId, { decision, rationale: modCase.rationale }, req.nowMs);
      persist();
      return okResponse(200, { case: modCase, auditEntry: audit }, correlationId);
    },

    handleSetLegalHold(req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "moderation:legal_hold", correlationId);
      if (authz.error) return authz.error;
      const { caseId, hold = true } = req.body ?? {};
      if (!safetyStore?.casesById?.has(caseId)) return errorResponse(404, "CASE_NOT_FOUND", "Case not found.", correlationId);
      if (hold) store.legalHoldCaseIds.add(caseId);
      else store.legalHoldCaseIds.delete(caseId);
      appendChainedAudit(authz.staffId, hold ? "LEGAL_HOLD_SET" : "LEGAL_HOLD_RELEASED", caseId, {}, req.nowMs);
      persist();
      return okResponse(200, { caseId, legalHold: Boolean(hold) }, correlationId);
    },

    handleListSupportQueue(req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "support:read", correlationId);
      if (authz.error) return authz.error;
      const tickets = [...(supportStore?.tickets?.values() ?? [])];
      return okResponse(200, { tickets }, correlationId);
    },

    handleAssignSupportTicket(req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "support:assign", correlationId);
      if (authz.error) return authz.error;
      const { ticketId, assignedStaffId = authz.staffId } = req.body ?? {};
      const ticket = supportStore?.tickets?.get(ticketId);
      if (!ticket) return errorResponse(404, "TICKET_NOT_FOUND", "Support ticket not found.", correlationId);
      ticket.assignedStaffId = assignedStaffId;
      if (ticket.status === "SUBMITTED" || ticket.status === "OPEN") {
        ticket.status = "ASSIGNED";
      }
      ticket.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      onPersistSupport?.(supportStore);
      appendChainedAudit(authz.staffId, "SUPPORT_TICKET_ASSIGNED", ticketId, { assignedStaffId }, req.nowMs);
      persist();
      return okResponse(200, ticket, correlationId);
    },

    handleGetOperationalDashboard(_req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "dashboard:read", correlationId);
      if (authz.error) return authz.error;
      const cases = [...(safetyStore?.casesById?.values() ?? [])];
      const tickets = [...(supportStore?.tickets?.values() ?? [])];
      return okResponse(
        200,
        {
          openModerationCases: cases.filter((c) => c.status === "OPEN" || c.status === "IN_REVIEW").length,
          escalatedIncidents: tickets.filter((t) => t.status === "ESCALATED").length,
          pendingSupportTickets: tickets.filter((t) => t.status !== "RESOLVED" && t.status !== "CLOSED").length,
          totalAuditEntries: store.chainedAuditLogs.length,
          piiExposed: false,
        },
        correlationId,
      );
    },

    handleGetAuditLogs(_req, { correlationId, user }) {
      const authz = requireStaffPermission(user, "audit:read", correlationId);
      if (authz.error) return authz.error;
      return okResponse(200, { auditLogs: store.chainedAuditLogs }, correlationId);
    },

    requireStaffPermission,
    appendChainedAudit,
  };
}
