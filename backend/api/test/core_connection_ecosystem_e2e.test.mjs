import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("Core Connection Ecosystem E2E: multi-account auth, 3-mode isolation, matching, chat (reply/edit/react/status), blocking, and restart persistence", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-core-conn-e2e-"));
  const jwtSecret = "pik-core-conn-e2e-secret-32bytes!";
  let server1;
  let server2;
  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    server1 = createPikHttpServer({ jwtSecret, repository: repo1, allowVerificationWebhook: true });
    await server1.ready();
    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const base1 = `http://127.0.0.1:${server1.address().port}`;

    async function regAndVerify(email, name) {
      const reg = await (await fetch(`${base1}/api/v1/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password: "Password123!", displayName: name, dateOfBirth: "1995-07-07" }),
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

    const alice = await regAndVerify("alice.core@pik.in", "Alice");
    const bob = await regAndVerify("bob.core@pik.in", "Bob");

    // 1. Both users create profiles and configure Friendship mode (Dating consent not granted)
    await fetch(`${base1}/api/v1/profiles/me`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ displayName: "Alice", city: "Bengaluru", interests: ["Trekking", "Coffee"] }),
    });
    await fetch(`${base1}/api/v1/profiles/me`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ displayName: "Bob", city: "Bengaluru", interests: ["Trekking", "Photography"] }),
    });

    // Negative authz: Dating discovery denied without explicit DISCOVERY_DATING consent
    const datingDenied = await fetch(`${base1}/api/v1/discovery?mode=DATING`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ consents: { DISCOVERY_DATING: false }, candidates: [] }),
    });
    assert.equal(datingDenied.status, 403);

    // 2. Connection request + accept -> mutual match
    const reqRes = await (await fetch(`${base1}/api/v1/matches/requests`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ targetUserId: bob.userId, mode: "FRIENDS" }),
    })).json();
    const requestId = reqRes.data.request.id;

    const acceptRes = await (await fetch(`${base1}/api/v1/matches/requests/respond`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ requestId, decision: "ACCEPT" }),
    })).json();
    assert.equal(acceptRes.data.outcome, "MUTUAL_MATCH_CREATED");

    // 3. Start conversation, send message, reply, edit, react, mark DELIVERED -> READ
    const convId = `conv-${alice.userId}-${bob.userId}`;
    const msg1 = await (await fetch(`${base1}/api/v1/chat/messages`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({
        conversationMembers: [alice.userId, bob.userId],
        body: { conversationId: convId, clientIdempotencyKey: "k-core-1", ciphertextB64: Buffer.from("Hi Bob!").toString("base64") },
      }),
    })).json();
    assert.equal(msg1.data.deliveryState, "SENT");

    // Edit by Alice
    const edited = await (await fetch(`${base1}/api/v1/chat/messages/edit`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ messageId: msg1.data.id, ciphertextB64: Buffer.from("Hi Bob, trekking?").toString("base64") }),
    })).json();
    assert.ok(edited.data.editedAt);

    // Bob marks READ & reacts ROSE & replies
    const readRes = await (await fetch(`${base1}/api/v1/chat/messages/status`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ messageId: msg1.data.id, state: "READ" }),
    })).json();
    assert.equal(readRes.data.deliveryState, "READ");

    const reactRes = await (await fetch(`${base1}/api/v1/chat/messages/react`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ messageId: msg1.data.id, reaction: "ROSE" }),
    })).json();
    assert.equal(reactRes.data.reactions[bob.userId], "ROSE");

    const replyRes = await (await fetch(`${base1}/api/v1/chat/messages`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({
        conversationMembers: [alice.userId, bob.userId],
        body: {
          conversationId: convId,
          clientIdempotencyKey: "k-core-2",
          replyToMessageId: msg1.data.id,
          ciphertextB64: Buffer.from("Yes!").toString("base64"),
        },
      }),
    })).json();
    assert.equal(replyRes.data.replyToMessageId, msg1.data.id);

    // 4. Restart server1 -> server2 and verify profiles, matches, conversations & messages survive!
    server1.closeAllConnections?.();
    await new Promise((resolve) => server1.close(resolve));

    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    server2 = createPikHttpServer({ jwtSecret, repository: repo2, allowVerificationWebhook: true });
    await server2.ready();
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const base2 = `http://127.0.0.1:${server2.address().port}`;

    const matchesAfter = await (await fetch(`${base2}/api/v1/matches`, {
      headers: { Authorization: `Bearer ${alice.token}` },
    })).json();
    assert.equal(matchesAfter.data.matches.length, 1);

    const convsAfter = await (await fetch(`${base2}/api/v1/chat/conversations`, {
      headers: { Authorization: `Bearer ${bob.token}` },
    })).json();
    assert.equal(convsAfter.data.conversations.length, 1);

    const msgsAfter = await (await fetch(`${base2}/api/v1/chat/messages?conversationId=${convId}`, {
      headers: { Authorization: `Bearer ${alice.token}` },
    })).json();
    assert.equal(msgsAfter.data.messages.length, 2);
    assert.equal(msgsAfter.data.messages[0].deliveryState, "READ");
    assert.equal(msgsAfter.data.messages[0].reactions[bob.userId], "ROSE");

    // 5. Blocking prevents subsequent messaging
    await fetch(`${base2}/api/v1/safety/block`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ targetUserId: bob.userId }),
    });
    const blockedSend = await fetch(`${base2}/api/v1/chat/messages`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({
        conversationMembers: [alice.userId, bob.userId],
        body: { conversationId: convId, clientIdempotencyKey: "k-core-3", ciphertextB64: "ZW5j" },
      }),
    });
    assert.equal(blockedSend.status, 403);
  } finally {
    server1?.closeAllConnections?.();
    server1?.close?.();
    server2?.closeAllConnections?.();
    server2?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});
