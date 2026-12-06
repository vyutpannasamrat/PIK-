import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("Global Search respects blocks/visibility and Safety Shield Check-Ins persist across restarts", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-cat-test-"));
  const jwtSecret = "pik-cat-test-secret-32bytes-key!";
  let server1;
  let server2;
  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    server1 = createPikHttpServer({ jwtSecret, repository: repo1, allowVerificationWebhook: true });
    await server1.ready();
    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const base1 = `http://127.0.0.1:${server1.address().port}`;

    async function regLogin(email, name) {
      const reg = await (await fetch(`${base1}/api/v1/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password: "Password123!", displayName: name, dateOfBirth: "1995-03-03" }),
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

    const alice = await regLogin("alice.cat@example.com", "Alice");
    const bob = await regLogin("bob.cat@example.com", "Bob");

    await fetch(`${base1}/api/v1/profiles/me`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ displayName: "Bob Trekker", interests: ["Trekking", "Photography"], visibility: "PUBLIC" }),
    });

    await fetch(`${base1}/api/v1/social/posts`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ body: "Himalayan trekking weekend!", hashtags: ["trekking"], mode: "FRIENDS", audience: "PUBLIC" }),
    });

    // Global Search finds Bob & Bob's post
    const search1 = await (await fetch(`${base1}/api/v1/search?q=trekking`, {
      headers: { Authorization: `Bearer ${alice.token}` },
    })).json();
    assert.equal(search1.data.people.length, 1);
    assert.equal(search1.data.posts.length, 1);

    // Alice blocks Bob -> Global Search excludes Bob & Bob's post
    await fetch(`${base1}/api/v1/safety/block`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ targetUserId: bob.userId }),
    });
    const searchBlocked = await (await fetch(`${base1}/api/v1/search?q=trekking`, {
      headers: { Authorization: `Bearer ${alice.token}` },
    })).json();
    assert.equal(searchBlocked.data.people.length, 0);
    assert.equal(searchBlocked.data.posts.length, 0);

    // Safety Shield Date Check-In
    const checkInRes = await (await fetch(`${base1}/api/v1/safety/check-ins`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({
        trustedContactName: "Priya",
        trustedContactPhoneOrId: "priya-1",
        expectedReturnAtIso: "2026-12-08T20:00:00Z",
        locationNote: "Indiranagar Cafe",
      }),
    })).json();
    assert.equal(checkInRes.data.status, "ACTIVE");
    assert.ok(checkInRes.data.disclaimer.includes("not a replacement for emergency services"));

    server1.closeAllConnections?.();
    await new Promise((resolve) => server1.close(resolve));

    // Restart server2 -> confirm check-in survives restart
    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    server2 = createPikHttpServer({ jwtSecret, repository: repo2, allowVerificationWebhook: true });
    await server2.ready();
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const base2 = `http://127.0.0.1:${server2.address().port}`;

    const confirmRes = await (await fetch(`${base2}/api/v1/safety/check-ins/confirm`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ checkInId: checkInRes.data.id }),
    })).json();
    assert.equal(confirmRes.data.status, "CONFIRMED_SAFE");
  } finally {
    server1?.closeAllConnections?.();
    server1?.close?.();
    server2?.closeAllConnections?.();
    server2?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});
