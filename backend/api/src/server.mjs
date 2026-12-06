import http from "node:http";
import { pathToFileURL } from "node:url";
import { randomUUID } from "node:crypto";
import { errorResponse, okResponse, SlidingWindowRateLimiter, withZeroTrustGuard } from "./middleware.mjs";
import { handleDiscoveryQuery } from "./discovery.mjs";
import { createChatRelay } from "./chat.mjs";
import { handleBreakupSettlement } from "./finance.mjs";
import { handleModerationDecision } from "./moderation.mjs";
import { handleMutualRankTransition } from "./connection.mjs";
import { handleDsarAccountDeletion } from "./dsar.mjs";
import { handleCreatePromise } from "./promises.mjs";
import { createSupportService } from "./support.mjs";
import { handleEvaluateEligibility } from "./eligibility.mjs";
import { handleCreateExperienceSession } from "./experiences.mjs";

const MAX_BODY_BYTES = 1_048_576; // 1 MiB

function parseJsonBody(req) {
  return new Promise((resolve, reject) => {
    let total = 0;
    const chunks = [];
    req.on("data", (chunk) => {
      total += chunk.length;
      if (total > MAX_BODY_BYTES) {
        reject(new Error("PAYLOAD_TOO_LARGE"));
        req.destroy();
        return;
      }
      chunks.push(chunk);
    });
    req.on("end", () => {
      if (chunks.length === 0) return resolve({});
      try {
        resolve(JSON.parse(Buffer.concat(chunks).toString("utf8")));
      } catch {
        reject(new Error("INVALID_JSON"));
      }
    });
    req.on("error", reject);
  });
}

function sendJson(res, responseObj, corsOrigin) {
  const headers = {
    "Content-Type": "application/json; charset=utf-8",
    "Access-Control-Allow-Origin": corsOrigin,
    "Access-Control-Allow-Headers": "Authorization, Content-Type, X-Correlation-Id",
    "Access-Control-Allow-Methods": "GET, POST, DELETE, OPTIONS",
    "X-Content-Type-Options": "nosniff",
    ...(responseObj.headers ?? {}),
  };
  res.writeHead(responseObj.status, headers);
  res.end(JSON.stringify(responseObj.body));
}

/**
 * Production-structured HTTP server for /api/v1/* (REM-011).
 */
export function createPikHttpServer({
  jwtSecret = process.env.SUPABASE_JWT_SECRET,
  corsOrigin = process.env.PIK_CORS_ORIGIN ?? "https://app.pik.internal",
  rateLimiter = new SlidingWindowRateLimiter(60, 60_000),
} = {}) {
  const chatRelay = createChatRelay();
  const support = createSupportService();
  const routes = new Map([
    ["POST /api/v1/discovery", withZeroTrustGuard(handleDiscoveryQuery, { rateLimiter, jwtSecret })],
    ["POST /api/v1/chat/messages", withZeroTrustGuard(chatRelay, { rateLimiter, jwtSecret })],
    ["POST /api/v1/finance/breakup-settlement", withZeroTrustGuard(handleBreakupSettlement, { rateLimiter, jwtSecret })],
    ["POST /api/v1/moderation/decisions", withZeroTrustGuard(handleModerationDecision, { rateLimiter, jwtSecret })],
    ["POST /api/v1/connections/rank", withZeroTrustGuard(handleMutualRankTransition, { rateLimiter, jwtSecret })],
    ["DELETE /api/v1/privacy/dsar/delete", withZeroTrustGuard(handleDsarAccountDeletion, { rateLimiter, jwtSecret })],
    ["POST /api/v1/promises", withZeroTrustGuard(handleCreatePromise, { rateLimiter, jwtSecret })],
    ["GET /api/v1/support/categories", withZeroTrustGuard(support.handleGetCategories, { rateLimiter, jwtSecret })],
    ["GET /api/v1/support/articles", withZeroTrustGuard(support.handleSearchArticles, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets", withZeroTrustGuard(support.handleCreateTicket, { rateLimiter, jwtSecret })],
    ["GET /api/v1/support/tickets", withZeroTrustGuard(support.handleListOwnTickets, { rateLimiter, jwtSecret })],
    ["GET /api/v1/support/ticket", withZeroTrustGuard(support.handleGetTicketDetail, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets/messages", withZeroTrustGuard(support.handleReplyTicket, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets/reopen", withZeroTrustGuard(support.handleReopenTicket, { rateLimiter, jwtSecret })],
    ["POST /api/v1/support/tickets/escalate", withZeroTrustGuard(support.handleEscalateTicket, { rateLimiter, jwtSecret })],
    ["POST /api/v1/admin/support/notes", withZeroTrustGuard(support.handleStaffAddInternalNote, { rateLimiter, jwtSecret })],
    ["PATCH /api/v1/admin/support/status", withZeroTrustGuard(support.handleStaffUpdateStatus, { rateLimiter, jwtSecret })],
    ["POST /api/v1/eligibility/evaluate", withZeroTrustGuard(handleEvaluateEligibility, { rateLimiter, jwtSecret })],
    ["POST /api/v1/experiences", withZeroTrustGuard(handleCreateExperienceSession, { rateLimiter, jwtSecret })],
  ]);

  return http.createServer(async (req, res) => {
    const correlationId = req.headers["x-correlation-id"] || randomUUID();
    const url = new URL(req.url ?? "/", "http://127.0.0.1");

    if (req.method === "OPTIONS") {
      return sendJson(res, { status: 204, headers: { "X-Correlation-Id": correlationId }, body: null }, corsOrigin);
    }

    if (req.method === "GET" && url.pathname === "/api/v1/health") {
      return sendJson(
        res,
        okResponse(200, { status: "ok", service: "pik-api", version: "v1" }, correlationId),
        corsOrigin,
      );
    }

    const handler = routes.get(`${req.method} ${url.pathname}`);
    if (!handler) {
      return sendJson(
        res,
        errorResponse(404, "NOT_FOUND", `Route ${req.method} ${url.pathname} not found.`, correlationId),
        corsOrigin,
      );
    }

    let payload;
    try {
      payload = await parseJsonBody(req);
    } catch (err) {
      const status = err.message === "PAYLOAD_TOO_LARGE" ? 413 : 400;
      return sendJson(res, errorResponse(status, err.message, "Malformed or oversized JSON body.", correlationId), corsOrigin);
    }

    const handlerReq = {
      headers: req.headers,
      query: Object.fromEntries(url.searchParams.entries()),
      ...payload,
      conversationMembers: Array.isArray(payload.conversationMembers)
        ? new Set(payload.conversationMembers)
        : payload.conversationMembers,
    };

    const result = handler(handlerReq);
    return sendJson(res, result, corsOrigin);
  });
}

if (import.meta.url === pathToFileURL(process.argv[1] ?? "").href) {
  const port = Number(process.env.PORT ?? 8080);
  const server = createPikHttpServer();
  server.listen(port, () => {
    console.log(`Pik API v1 listening on port ${port}`);
  });
}
