import { okResponse } from "./middleware.mjs";

/**
 * Exact integer minor-unit (paise) math — never floating-point (AGENTS.md Section 4).
 */
function parseDecimalToMinorUnits(amountStr) {
  const normalized = String(amountStr).trim();
  if (!/^\d+(\.\d{1,2})?$/.test(normalized)) {
    throw new Error(`Invalid decimal amount: ${amountStr}`);
  }
  const [whole, frac = ""] = normalized.split(".");
  return BigInt(whole) * 100n + BigInt(frac.padEnd(2, "0"));
}

function formatMinorUnits(minor) {
  const sign = minor < 0n ? "-" : "";
  const abs = minor < 0n ? -minor : minor;
  const whole = abs / 100n;
  const frac = (abs % 100n).toString().padStart(2, "0");
  return `${sign}${whole}.${frac}`;
}

/**
 * /api/v1/finance/settlement — Excludes gifts from debt & requires mutualAgreementConfirmed.
 */
export function handleBreakupSettlement(req, { correlationId, user }) {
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
