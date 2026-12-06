import test from "node:test";
import assert from "node:assert/strict";
import { SlidingWindowRateLimiter, withZeroTrustGuard } from "../src/middleware.mjs";
import { handleDiscoveryQuery } from "../src/discovery.mjs";
import { createChatRelay } from "../src/chat.mjs";
import { handleBreakupSettlement } from "../src/finance.mjs";
import { handleModerationDecision } from "../src/moderation.mjs";

test("zero-trust guard rejects unauthenticated requests and enforces rate limits", () => {
  const limiter = new SlidingWindowRateLimiter(1, 60_000);
  const guarded = withZeroTrustGuard((_req, { correlationId }) => ({ status: 200, body: { correlationId } }), {
    rateLimiter: limiter,
  });

  const unauth = guarded({ headers: {} });
  assert.equal(unauth.status, 401);

  const first = guarded({ authUser: { userId: "u1" }, nowMs: 1000 });
  assert.equal(first.status, 200);

  const limited = guarded({ authUser: { userId: "u1" }, nowMs: 2000 });
  assert.equal(limited.status, 429);
});

test("discovery enforces 18+ gate, block exclusion, and Friends vs Dating isolation", () => {
  const guarded = withZeroTrustGuard(handleDiscoveryQuery);

  const underage = guarded({ authUser: { userId: "u1", ageEligible18Plus: false }, query: { mode: "DATING" } });
  assert.equal(underage.status, 403);

  const res = guarded({
    authUser: { userId: "u1", ageEligible18Plus: true },
    query: { mode: "FRIENDS" },
    blockedUserIds: ["uBlocked"],
    candidates: [
      { userId: "u2", ageEligible18Plus: true, friendsEnabled: true, datingEnabled: false },
      { userId: "u3", ageEligible18Plus: true, friendsEnabled: false, datingEnabled: true },
      { userId: "uBlocked", ageEligible18Plus: true, friendsEnabled: true, datingEnabled: true },
    ],
  });
  assert.equal(res.status, 200);
  assert.deepEqual(res.body.data.candidates.map((c) => c.userId), ["u2"]);
});

test("chat relay rejects plaintext, deduplicates idempotency keys, and assigns sequence numbers", () => {
  const guarded = withZeroTrustGuard(createChatRelay());
  const members = new Set(["u1", "u2"]);

  const plaintextReject = guarded({
    authUser: { userId: "u1" },
    conversationMembers: members,
    body: { conversationId: "c1", clientIdempotencyKey: "k1", plaintextBody: "hello" },
  });
  assert.equal(plaintextReject.status, 400);

  const sent = guarded({
    authUser: { userId: "u1" },
    conversationMembers: members,
    body: { conversationId: "c1", clientIdempotencyKey: "k1", ciphertextB64: "ZW5jcnlwdGVk" },
  });
  assert.equal(sent.status, 201);
  assert.equal(sent.body.data.sequenceNumber, 1);

  const replay = guarded({
    authUser: { userId: "u1" },
    conversationMembers: members,
    body: { conversationId: "c1", clientIdempotencyKey: "k1", ciphertextB64: "ZW5jcnlwdGVk" },
  });
  assert.equal(replay.status, 200);
  assert.equal(replay.body.data.sequenceNumber, 1);
});

test("breakup settlement uses exact decimal math and excludes unconfirmed expenses", () => {
  const guarded = withZeroTrustGuard(handleBreakupSettlement);
  const res = guarded({
    authUser: { userId: "u1" },
    expenses: [
      {
        payerId: "u1",
        mutualAgreementConfirmed: true,
        shares: [{ participantId: "u2", shareAmount: "150.25", isSettled: false }],
      },
      {
        payerId: "u1",
        mutualAgreementConfirmed: false,
        shares: [{ participantId: "u2", shareAmount: "999.99", isSettled: false }],
      },
    ],
  });
  assert.equal(res.status, 200);
  assert.equal(res.body.data.netAgreedBalance, "150.25");
  assert.equal(res.body.data.giftsExcludedFromDebt, true);
});

test("moderation requires human review for consequential suspension", () => {
  const guarded = withZeroTrustGuard(handleModerationDecision);
  const autoAttempt = guarded({
    authUser: { userId: "mod1", role: "MODERATOR" },
    body: { caseId: "m1", decision: "SUSPENDED", isHumanReviewer: false },
  });
  assert.equal(autoAttempt.status, 202);
  assert.equal(autoAttempt.body.data.status, "IN_REVIEW");
});

import { handleMutualRankTransition } from "../src/connection.mjs";
import { handleDsarAccountDeletion } from "../src/dsar.mjs";
import { handleCreatePromise } from "../src/promises.mjs";

test("connection rank transition requires mutual confirmation and pauses discovery on exclusive partner", () => {
  const guarded = withZeroTrustGuard(handleMutualRankTransition);
  const conn = { id: "c1", userA: "u1", userB: "u2", currentRank: "FRIEND", status: "ACTIVE" };

  const unilateral = guarded({
    authUser: { userId: "u1" },
    body: { connection: conn, targetRank: "PARTNER", bothConfirmed: false, confirmExclusive: true },
  });
  assert.equal(unilateral.status, 202);

  const mutual = guarded({
    authUser: { userId: "u1" },
    body: { connection: conn, targetRank: "PARTNER", bothConfirmed: true, confirmExclusive: true },
  });
  assert.equal(mutual.status, 200);
  assert.equal(mutual.body.data.currentRank, "PARTNER");
  assert.equal(mutual.body.data.externalDiscoveryPaused, true);
});

test("DSAR deletion uses Tombstone for shared memories and pseudonymises active financial ledgers", () => {
  const guarded = withZeroTrustGuard(handleDsarAccountDeletion);
  const res = guarded({ authUser: { userId: "u1" }, hasFinancialLedgerRecords: true });
  assert.equal(res.status, 200);
  assert.equal(res.body.data.sharedMemoryTombstoneLabel, "Deleted Account");
  assert.equal(res.body.data.financialLedgerAction, "PSEUDONYMISE_IMMUTABLE_LEDGER");
});

test("promises preserve Asia/Kolkata timezone and validate recurrence rules", () => {
  const guarded = withZeroTrustGuard(handleCreatePromise);
  const res = guarded({
    authUser: { userId: "u1" },
    body: { title: "Call family", recurrenceRule: "EVERY_4_DAYS", userTimezone: "Asia/Kolkata" },
  });
  assert.equal(res.status, 201);
  assert.equal(res.body.data.userTimezone, "Asia/Kolkata");
});
