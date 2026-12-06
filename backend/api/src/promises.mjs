import { errorResponse, okResponse } from "./middleware.mjs";

const ALLOWED_RECURRENCE = new Set(["NONE", "WEEKLY", "EVERY_4_DAYS", "CUSTOM"]);

/**
 * /api/v1/promises — Preserves user timezone for scheduling (AGENTS.md Section 4).
 */
export function handleCreatePromise(req, { correlationId, user }) {
  const { title, recurrenceRule = "NONE", userTimezone = "Asia/Kolkata" } = req.body ?? {};
  if (!title || String(title).trim().length === 0) {
    return errorResponse(400, "VALIDATION_ERROR", "Promise title is required.", correlationId);
  }
  if (!ALLOWED_RECURRENCE.has(recurrenceRule)) {
    return errorResponse(400, "INVALID_RECURRENCE", "Unsupported recurrence rule.", correlationId);
  }
  return okResponse(
    201,
    {
      creatorId: user.userId,
      title: String(title).trim(),
      recurrenceRule,
      userTimezone,
      completed: false,
    },
    correlationId,
  );
}
