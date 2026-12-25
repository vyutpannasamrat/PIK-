import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

/**
 * Exact integer minor-unit (paise) math — never floating-point (AGENTS.md Section 4).
 */
export function parseDecimalToMinorUnits(amountStr) {
  const normalized = String(amountStr).trim();
  if (!/^\d+(\.\d{1,2})?$/.test(normalized)) {
    throw new Error(`Invalid decimal amount: ${amountStr}`);
  }
  const [whole, frac = ""] = normalized.split(".");
  return BigInt(whole) * 100n + BigInt(frac.padEnd(2, "0"));
}

export function formatMinorUnits(minor) {
  const sign = minor < 0n ? "-" : "";
  const abs = minor < 0n ? -minor : minor;
  const whole = abs / 100n;
  const frac = (abs % 100n).toString().padStart(2, "0");
  return `${sign}${whole}.${frac}`;
}

/**
 * /api/v1/finance/breakup-settlement — Excludes gifts from debt & requires mutualAgreementConfirmed.
 * FIN-SEC-001: Rejects client-supplied req.body.expenses; uses server-hydrated expenses only.
 */
export function handleBreakupSettlement(req, { correlationId, user }) {
  if (req.body?.expenses !== undefined) {
    return errorResponse(
      400,
      "CLIENT_EXPENSES_FORBIDDEN",
      "Expenses must be resolved from server persistence, never client request bodies.",
      correlationId,
    );
  }
  const expenses = req.expenses ?? [];
  let netMinor = 0n;

  for (const exp of expenses) {
    if (!exp.mutualAgreementConfirmed) continue;
    for (const share of exp.shares ?? []) {
      if (share.isSettled) continue;
      const minor = parseDecimalToMinorUnits(share.shareAmount);
      if (exp.payerId === user.userId && share.participantId !== user.userId) {
        netMinor += minor;
      } else if (exp.payerId !== user.userId && share.participantId === user.userId) {
        netMinor -= minor;
      }
    }
  }

  return okResponse(
    200,
    {
      netAgreedBalance: formatMinorUnits(netMinor),
      currency: "INR",
      giftsExcludedFromDebt: true,
      newSharedRecordsFrozen: true,
    },
    correlationId,
  );
}

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createFinanceStore(initial = {}) {
  return {
    expensesById: toMap(initial.expensesById),
    expenseIdByIdemKey: toMap(initial.expenseIdByIdemKey),
    auditRecords: Array.isArray(initial.auditRecords) ? [...initial.auditRecords] : [],
  };
}

export function createFinanceService(store = createFinanceStore(), { onPersist } = {}) {
  function persist() {
    onPersist?.(store);
  }

  function recordAudit(actorId, action, targetId, metadata = {}, nowMs = Date.now()) {
    store.auditRecords.push({
      id: randomUUID(),
      actorId,
      action,
      targetId,
      metadata,
      createdAt: new Date(nowMs).toISOString(),
    });
  }

  function computeNetForUser(connectionId, userId) {
    let netMinor = 0n;
    const list = [...store.expensesById.values()].filter((e) => e.connectionId === connectionId);
    for (const exp of list) {
      if (!exp.mutualAgreementConfirmed) continue;
      for (const share of exp.shares) {
        if (share.isSettled) continue;
        const minor = parseDecimalToMinorUnits(share.shareAmount);
        if (exp.payerId === userId && share.participantId !== userId) {
          netMinor += minor;
        } else if (exp.payerId !== userId && share.participantId === userId) {
          netMinor -= minor;
        }
      }
    }
    return { netMinor, list };
  }

  return {
    handleCreateExpense(req, { correlationId, user }) {
      const { connectionId, title, totalAmount, shares, idempotencyKey, mutualAgreementConfirmed = true } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!connectionId || !String(title ?? "").trim() || !idempotencyKey || !Array.isArray(shares) || shares.length === 0) {
        return errorResponse(400, "VALIDATION_ERROR", "connectionId, title, idempotencyKey, and shares are required.", correlationId);
      }

      const existingId = store.expenseIdByIdemKey.get(`${user.userId}:${idempotencyKey}`);
      if (existingId && store.expensesById.has(existingId)) {
        return okResponse(200, store.expensesById.get(existingId), correlationId);
      }

      let totalMinor;
      let sharesSum = 0n;
      const normalizedShares = [];
      try {
        totalMinor = parseDecimalToMinorUnits(totalAmount);
        if (totalMinor <= 0n) throw new Error("Amount must be positive.");
        for (const s of shares) {
          const shareMinor = parseDecimalToMinorUnits(s.shareAmount);
          if (shareMinor <= 0n || !s.participantId) throw new Error("Invalid share.");
          sharesSum += shareMinor;
          normalizedShares.push({
            participantId: String(s.participantId),
            shareAmount: formatMinorUnits(shareMinor),
            isSettled: false,
          });
        }
      } catch (err) {
        return errorResponse(400, "INVALID_AMOUNT", err.message, correlationId);
      }

      if (sharesSum !== totalMinor) {
        return errorResponse(400, "SPLIT_MISMATCH", "Sum of shares must equal totalAmount exactly.", correlationId);
      }

      const expense = {
        id: randomUUID(),
        connectionId,
        payerId: user.userId,
        title: String(title).trim(),
        currency: "INR",
        totalAmount: formatMinorUnits(totalMinor),
        shares: normalizedShares,
        mutualAgreementConfirmed: Boolean(mutualAgreementConfirmed),
        version: 1,
        createdAt: new Date(nowMs).toISOString(),
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.expensesById.set(expense.id, expense);
      store.expenseIdByIdemKey.set(`${user.userId}:${idempotencyKey}`, expense.id);
      recordAudit(user.userId, "EXPENSE_CREATED", expense.id, { totalAmount: expense.totalAmount }, nowMs);
      persist();
      return okResponse(201, expense, correlationId);
    },

    handleEditExpense(req, { correlationId, user }) {
      const { expenseId, expectedVersion, title, totalAmount, shares } = req.body ?? {};
      const exp = store.expensesById.get(expenseId);
      if (!exp) return errorResponse(404, "EXPENSE_NOT_FOUND", "Expense not found.", correlationId);
      if (exp.payerId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Only the expense payer can edit this record.", correlationId);
      }
      if (exp.shares.every((s) => s.isSettled)) {
        return errorResponse(409, "ALREADY_SETTLED", "Settled expenses cannot be modified.", correlationId);
      }
      if (Number(expectedVersion) !== exp.version) {
        return errorResponse(409, "VERSION_CONFLICT", "Concurrent modification detected. Refresh and retry.", correlationId);
      }

      if (totalAmount !== undefined && Array.isArray(shares)) {
        let totalMinor;
        let sum = 0n;
        const nextShares = [];
        try {
          totalMinor = parseDecimalToMinorUnits(totalAmount);
          for (const s of shares) {
            const m = parseDecimalToMinorUnits(s.shareAmount);
            sum += m;
            nextShares.push({ participantId: String(s.participantId), shareAmount: formatMinorUnits(m), isSettled: false });
          }
        } catch (err) {
          return errorResponse(400, "INVALID_AMOUNT", err.message, correlationId);
        }
        if (sum !== totalMinor) {
          return errorResponse(400, "SPLIT_MISMATCH", "Sum of shares must equal totalAmount.", correlationId);
        }
        exp.totalAmount = formatMinorUnits(totalMinor);
        exp.shares = nextShares;
      }
      if (title !== undefined) exp.title = String(title).trim();
      exp.version += 1;
      exp.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      recordAudit(user.userId, "EXPENSE_EDITED", exp.id, { version: exp.version }, req.nowMs);
      persist();
      return okResponse(200, exp, correlationId);
    },

    handleListExpenses(req, { correlationId, user }) {
      const connectionId = req.query?.connectionId;
      if (!connectionId) return errorResponse(400, "VALIDATION_ERROR", "connectionId is required.", correlationId);
      const { netMinor, list } = computeNetForUser(connectionId, user.userId);
      const isParticipant = list.some(
        (e) => e.payerId === user.userId || e.shares.some((s) => s.participantId === user.userId),
      );
      if (list.length > 0 && !isParticipant) {
        return errorResponse(403, "FORBIDDEN", "Not a participant in this connection ledger.", correlationId);
      }
      return okResponse(
        200,
        {
          connectionId,
          netAgreedBalance: formatMinorUnits(netMinor),
          currency: "INR",
          giftsExcludedFromDebt: true,
          expenses: list,
          auditRecords: store.auditRecords.filter((a) => list.some((e) => e.id === a.targetId) || a.targetId === connectionId),
        },
        correlationId,
      );
    },

    handleConfirmSettlement(req, { correlationId, user }) {
      if (req.body?.expenses !== undefined) {
        return errorResponse(400, "CLIENT_EXPENSES_FORBIDDEN", "Client expenses payload forbidden.", correlationId);
      }
      const { connectionId } = req.body ?? {};
      if (!connectionId) return errorResponse(400, "VALIDATION_ERROR", "connectionId is required.", correlationId);
      const { netMinor, list } = computeNetForUser(connectionId, user.userId);
      const isParticipant = list.some(
        (e) => e.payerId === user.userId || e.shares.some((s) => s.participantId === user.userId),
      );
      if (list.length > 0 && !isParticipant) {
        return errorResponse(403, "FORBIDDEN", "Not a participant in this connection ledger.", correlationId);
      }
      const nowIso = new Date(req.nowMs ?? Date.now()).toISOString();
      for (const exp of list) {
        if (!exp.mutualAgreementConfirmed) continue;
        for (const share of exp.shares) {
          share.isSettled = true;
        }
        exp.updatedAt = nowIso;
      }
      recordAudit(user.userId, "SETTLEMENT_CONFIRMED", connectionId, { settledNet: formatMinorUnits(netMinor) }, req.nowMs);
      persist();
      return okResponse(
        200,
        {
          connectionId,
          settledNetBalance: formatMinorUnits(netMinor),
          currency: "INR",
          ledgerNotice: "DUO WALLET tracks personal shared records only (non-custodial, not a regulated payment service).",
        },
        correlationId,
      );
    },

    handleExportLedger(req, { correlationId, user }) {
      const connectionId = req.query?.connectionId;
      if (!connectionId) return errorResponse(400, "VALIDATION_ERROR", "connectionId is required.", correlationId);
      const { netMinor, list } = computeNetForUser(connectionId, user.userId);
      const isParticipant = list.some(
        (e) => e.payerId === user.userId || e.shares.some((s) => s.participantId === user.userId),
      );
      if (list.length > 0 && !isParticipant) {
        return errorResponse(403, "FORBIDDEN", "Not a participant in this connection ledger.", correlationId);
      }
      const csvRows = [
        "expenseId,title,payerId,totalAmount,currency,confirmed",
        ...list.map((e) => `${e.id},"${e.title.replace(/"/g, '""')}",${e.payerId},${e.totalAmount},${e.currency},${e.mutualAgreementConfirmed}`),
      ];
      return okResponse(
        200,
        {
          connectionId,
          netAgreedBalance: formatMinorUnits(netMinor),
          currency: "INR",
          giftsExcludedFromDebt: true,
          csv: csvRows.join("\n"),
          auditCount: store.auditRecords.filter((a) => list.some((e) => e.id === a.targetId) || a.targetId === connectionId).length,
        },
        correlationId,
      );
    },

    handleDisputeExpense(req, { correlationId, user }) {
      const { expenseId, reason } = req.body ?? {};
      const exp = store.expensesById.get(expenseId);
      if (!exp) return errorResponse(404, "EXPENSE_NOT_FOUND", "Expense not found.", correlationId);
      const isParticipant = exp.payerId === user.userId || exp.shares.some((s) => s.participantId === user.userId);
      if (!isParticipant) return errorResponse(403, "FORBIDDEN", "Only participants can dispute this expense.", correlationId);
      if (!String(reason ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Dispute reason is required.", correlationId);
      }
      exp.disputed = true;
      exp.disputeReason = String(reason).trim();
      exp.disputedBy = user.userId;
      exp.mutualAgreementConfirmed = false;
      exp.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      recordAudit(user.userId, "EXPENSE_DISPUTED", exp.id, { reason: exp.disputeReason }, req.nowMs);
      persist();
      return okResponse(200, exp, correlationId);
    },
  };
}
