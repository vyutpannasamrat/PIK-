import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("Part B E2E: all 20 journeys across multiple independent accounts with latency measurement", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-e2e-20-"));
  const jwtSecret = "pik-e2e-20-journeys-secret-key-32";
  const repo = createPersistenceRepository({ env: {}, dataDir });
  const server = createPikHttpServer({ jwtSecret, repository: repo, allowVerificationWebhook: true });
  await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
  const baseUrl = `http://127.0.0.1:${server.address().port}`;

  const timingsMs = [];
  async function api(path, { method = "GET", token = null, body = null } = {}) {
    const t0 = performance.now();
    const res = await fetch(`${baseUrl}${path}`, {
      method,
      headers: {
        ...(body ? { "Content-Type": "application/json" } : {}),
        ...(token ? { Authorization: `Bearer ${token}` } : {}),
      },
      ...(body ? { body: JSON.stringify(body) } : {}),
    });
    const elapsed = performance.now() - t0;
    timingsMs.push(elapsed);
    const json = await res.json();
    return { status: res.status, json };
  }

  try {
    // 1. Registration & 2. Age verification (Alice & Bob)
    const regA = await api("/api/v1/auth/register", {
      method: "POST",
      body: { email: "alice.e2e@example.com", password: "Password123!", displayName: "Alice", dateOfBirth: "1999-04-10" },
    });
    assert.equal(regA.status, 201);
    const aliceId = regA.json.data.userId;

    const regB = await api("/api/v1/auth/register", {
      method: "POST",
      body: { email: "bob.e2e@example.com", password: "Password123!", displayName: "Bob", dateOfBirth: "1998-08-22" },
    });
    assert.equal(regB.status, 201);
    const bobId = regB.json.data.userId;

    await api("/api/v1/auth/verification/webhook", { method: "POST", body: { userId: aliceId, outcome: "VERIFIED" } });
    await api("/api/v1/auth/verification/webhook", { method: "POST", body: { userId: bobId, outcome: "VERIFIED" } });

    // Re-login to get JWT with ageEligible18Plus = true
    const aliceToken = (await api("/api/v1/auth/login", { method: "POST", body: { email: "alice.e2e@example.com", password: "Password123!" } })).json.data.accessToken;
    const bobToken = (await api("/api/v1/auth/login", { method: "POST", body: { email: "bob.e2e@example.com", password: "Password123!" } })).json.data.accessToken;

    // Consents + Onboarding
    for (const tok of [aliceToken, bobToken]) {
      await api("/api/v1/consents", { method: "POST", token: tok, body: { consentType: "TERMS_OF_SERVICE", granted: true } });
      await api("/api/v1/consents", { method: "POST", token: tok, body: { consentType: "PRIVACY_POLICY", granted: true } });
      assert.equal((await api("/api/v1/onboarding/submit", { method: "POST", token: tok, body: { selectedModes: ["FRIENDS", "DATING"] } })).status, 200);
    }

    // 3. Profile creation & 4. Mode activation
    assert.equal((await api("/api/v1/profiles/me", { method: "PUT", token: aliceToken, body: { displayName: "Alice", bio: "Hiker", city: "Bengaluru", interests: ["Coffee"] } })).status, 200);
    assert.equal((await api("/api/v1/profiles/me/modes", { method: "PUT", token: aliceToken, body: { mode: "DATING", enabled: true, consentGranted: true } })).status, 200);

    // 5. Discovery, 6. Matching, 7. Connection requests
    const disc = await api("/api/v1/discovery?mode=DATING", {
      method: "POST",
      token: aliceToken,
      body: {
        consents: { DISCOVERY_DATING: true },
        candidates: [{ userId: bobId, displayName: "Bob", city: "Bengaluru", sharedInterests: ["Coffee"], ageEligible18Plus: true, friendsEnabled: true, datingEnabled: true, casualEnabled: false }],
      },
    });
    assert.equal(disc.status, 200);
    assert.equal(disc.json.data.candidates.length, 1);

    const reqMatch = await api("/api/v1/matches/requests", { method: "POST", token: aliceToken, body: { targetUserId: bobId, mode: "DATING" } });
    assert.equal(reqMatch.status, 201);
    const acceptMatch = await api("/api/v1/matches/requests/respond", { method: "POST", token: bobToken, body: { requestId: reqMatch.json.data.request.id, decision: "ACCEPT" } });
    assert.equal(acceptMatch.json.data.outcome, "MUTUAL_MATCH_CREATED");

    // 8. Messaging
    const msg = await api("/api/v1/chat/messages", {
      method: "POST",
      token: aliceToken,
      body: { conversationId: "e2e-conv", conversationMembers: [aliceId, bobId], clientIdempotencyKey: "k-e2e-1", ciphertextB64: "ZW5jcnlwdGVk" },
    });
    assert.equal(msg.status, 201);

    // 9. Blocking & reporting
    assert.equal((await api("/api/v1/safety/reports", { method: "POST", token: bobToken, body: { targetUserId: aliceId, category: "SPAM", description: "Test report" } })).status, 201);
    assert.equal((await api("/api/v1/safety/block", { method: "POST", token: bobToken, body: { targetUserId: aliceId } })).status, 200);
    assert.equal((await api("/api/v1/chat/messages", { method: "POST", token: aliceToken, body: { conversationId: "e2e-conv", clientIdempotencyKey: "k-e2e-2", ciphertextB64: "ZW5jcnlwdGVk" } })).status, 403);
    await api("/api/v1/safety/unblock", { method: "POST", token: bobToken, body: { targetUserId: aliceId } });

    // 10. Social feed, 11. Stories, 12. Communities
    assert.equal((await api("/api/v1/social/posts", { method: "POST", token: aliceToken, body: { body: "Hello Pik", mode: "FRIENDS", audience: "PUBLIC" } })).status, 201);
    assert.equal((await api("/api/v1/social/stories", { method: "POST", token: aliceToken, body: { mediaKey: "s.jpg", caption: "Morning" } })).status, 201);
    const grp = await api("/api/v1/social/groups", { method: "POST", token: aliceToken, body: { name: "Coffee Club", privacy: "PUBLIC", mode: "FRIENDS" } });
    assert.equal(grp.status, 201);

    // 13. Experience proposals, 14. Gifts, 15. DUO WALLET
    const prop = await api("/api/v1/experiences/proposals", { method: "POST", token: aliceToken, body: { title: "Coffee", category: "FOOD", partnerUserId: bobId } });
    assert.equal(prop.status, 201);
    assert.equal((await api("/api/v1/experiences/proposals/respond", { method: "POST", token: bobToken, body: { proposalId: prop.json.data.id, action: "CONFIRM" } })).status, 200);
    assert.equal((await api("/api/v1/gifts", { method: "POST", token: aliceToken, body: { recipientUserId: bobId, occasion: "BIRTHDAY", title: "Mug" } })).json.data.isDebt, false);
    assert.equal((await api("/api/v1/finance/expenses", { method: "POST", token: aliceToken, body: { connectionId: "e2e-conn", title: "Coffee", totalAmount: "100.00", idempotencyKey: "fin-1", shares: [{ participantId: aliceId, shareAmount: "50.00" }, { participantId: bobId, shareAmount: "50.00" }] } })).status, 201);
    assert.equal((await api("/api/v1/finance/settlements/confirm", { method: "POST", token: aliceToken, body: { connectionId: "e2e-conn" } })).json.data.settledNetBalance, "50.00");

    // 16. Relationship Analytics, 17. Customer support, 18. Privacy controls, 19. Data export, 20. Account deletion
    assert.equal((await api("/api/v1/analytics/insights?analyticsConsent=true&viewerSentCount=1&otherSentCount=4", { token: aliceToken })).json.data.aiUsed, false);
    assert.equal((await api("/api/v1/support/tickets", { method: "POST", token: aliceToken, body: { categorySlug: "bugs-feature-issues", subject: "E2E", description: "Check" } })).status, 201);
    assert.equal((await api("/api/v1/settings", { method: "PUT", token: aliceToken, body: { notificationMode: "QUIET", accessibility: { highContrast: true } } })).status, 200);
    assert.equal((await api("/api/v1/privacy/dsar/export", { token: aliceToken })).status, 200);
    assert.equal((await api("/api/v1/auth/delete-account", { method: "POST", token: aliceToken })).status, 202);
    assert.equal((await api("/api/v1/settings", { token: aliceToken })).status, 401); // Session revoked immediately

    const avgMs = timingsMs.reduce((a, b) => a + b, 0) / timingsMs.length;
    const maxMs = Math.max(...timingsMs);
    console.log(`E2E 20-journey metrics: requests=${timingsMs.length}, avgMs=${avgMs.toFixed(2)}, maxMs=${maxMs.toFixed(2)}`);
  } finally {
    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
    rmSync(dataDir, { recursive: true, force: true });
  }
});
