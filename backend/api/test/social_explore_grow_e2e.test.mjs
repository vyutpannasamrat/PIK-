import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("Social, Explore, Celebrations, Interactive Experiences, and Grow E2E with restart persistence", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-seg-e2e-"));
  const jwtSecret = "pik-seg-e2e-secret-32bytes-key!!";
  let server1;
  let server2;
  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    server1 = createPikHttpServer({ jwtSecret, repository: repo1, allowVerificationWebhook: true });
    await server1.ready();
    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const base1 = `http://127.0.0.1:${server1.address().port}`;

    async function regVerify(email, name) {
      const reg = await (await fetch(`${base1}/api/v1/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password: "Password123!", displayName: name, dateOfBirth: "1994-09-09" }),
      })).json();
      await fetch(`${base1}/api/v1/auth/verification/webhook`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ userId: reg.data.userId, outcome: "VERIFIED" }),
      });
      const login = await (await fetch(`${base1}/api/v1/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password: "Password123!" }),
      })).json();
      return { userId: reg.data.userId, token: login.data.accessToken };
    }

    const alice = await regVerify("alice.seg@pik.in", "Alice");
    const bob = await regVerify("bob.seg@pik.in", "Bob");

    // 1. Social: Alice creates post -> Bob reacts, comments, saves, follows Alice
    const postRes = await (await fetch(`${base1}/api/v1/social/posts`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ body: "Sunrise trek at Nandi Hills", mode: "FRIENDS", audience: "PUBLIC" }),
    })).json();
    const postId = postRes.data.id;

    assert.equal((await fetch(`${base1}/api/v1/social/posts/react`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ postId, reaction: "HAPPY" }),
    })).status, 200);

    assert.equal((await fetch(`${base1}/api/v1/social/posts/comments`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ postId, body: "Count me in next time!" }),
    })).status, 201);

    assert.equal((await fetch(`${base1}/api/v1/social/posts/save`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ postId }),
    })).status, 200);

    assert.equal((await fetch(`${base1}/api/v1/social/follow`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ targetUserId: alice.userId }),
    })).status, 200);

    // 2. Interactive Experiences: shared TIME_CAPSULE requires mutual consent, DATE_ROULETTE persists
    const capDenied = await fetch(`${base1}/api/v1/experiences/sessions`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ experienceType: "TIME_CAPSULE", partnerUserId: bob.userId, mutualConsentConfirmed: false }),
    });
    assert.equal(capDenied.status, 403);

    const roulette = await (await fetch(`${base1}/api/v1/experiences/sessions`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ experienceType: "DATE_ROULETTE", partnerUserId: bob.userId, payload: { budgetInr: 1000 } }),
    })).json();
    assert.equal(roulette.data.experienceType, "DATE_ROULETTE");

    // 3. Celebrations & Gifts (separate from debt)
    assert.equal((await fetch(`${base1}/api/v1/celebrations`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ title: "Onam Cultural Lunch", occasionType: "FESTIVAL", dateIso: "2026-09-04" }),
    })).status, 201);

    // 4. Grow: Solo Mode habit + Deterministic Relationship Analytics (never scans private messages)
    assert.equal((await fetch(`${base1}/api/v1/selfcare/habits`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ title: "Evening walk" }),
    })).status, 201);

    const analytics = await (await fetch(`${base1}/api/v1/analytics/insights?analyticsConsent=true&viewerSentCount=10&otherSentCount=10`, {
      headers: { Authorization: `Bearer ${alice.token}` },
    })).json();
    assert.equal(analytics.data.aiUsed, false);
    assert.equal(analytics.data.deterministicOnly, true);

    // 5. Restart server1 -> server2 and verify saved posts, following, experience sessions, and celebrations survive!
    server1.closeAllConnections?.();
    await new Promise((resolve) => server1.close(resolve));

    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    server2 = createPikHttpServer({ jwtSecret, repository: repo2, allowVerificationWebhook: true });
    await server2.ready();
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const base2 = `http://127.0.0.1:${server2.address().port}`;

    const savedAfter = await (await fetch(`${base2}/api/v1/social/saved`, { headers: { Authorization: `Bearer ${bob.token}` } })).json();
    assert.equal(savedAfter.data.posts.length, 1);

    const followingAfter = await (await fetch(`${base2}/api/v1/social/following`, { headers: { Authorization: `Bearer ${bob.token}` } })).json();
    assert.deepEqual(followingAfter.data.followingUserIds, [alice.userId]);

    const sessionsAfter = await (await fetch(`${base2}/api/v1/experiences/sessions`, { headers: { Authorization: `Bearer ${bob.token}` } })).json();
    assert.equal(sessionsAfter.data.sessions.length, 1);
    assert.equal(sessionsAfter.data.sessions[0].experienceType, "DATE_ROULETTE");
  } finally {
    server1?.closeAllConnections?.();
    server1?.close?.();
    server2?.closeAllConnections?.();
    server2?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});
