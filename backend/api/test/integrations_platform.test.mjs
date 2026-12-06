import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signJwt(sub, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus: true }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

async function withServer(fn, opts = {}) {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-plat-test-"));
  const jwtSecret = "pik-plat-test-secret-32bytes-key";
  const repo = createPersistenceRepository({ env: {}, dataDir });
  const server = createPikHttpServer({ jwtSecret, repository: repo, ...opts });
  await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
  const baseUrl = `http://127.0.0.1:${server.address().port}`;
  try {
    await fn(baseUrl, jwtSecret);
  } finally {
    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
    rmSync(dataDir, { recursive: true, force: true });
  }
}

test("media signed URLs, realtime deduplication, push, billing failure/test mode, and location opt-in", async () => {
  // 1. Verify unconfigured billing fails honestly with 503
  await withServer(async (baseUrl, jwtSecret) => {
    const alice = signJwt("alice-1", jwtSecret);
    const failBill = await fetch(`${baseUrl}/api/v1/subscriptions/verify-purchase`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ planId: "PIK_PLUS", purchaseToken: "tok-1" }),
    });
    assert.equal(failBill.status, 503);
    assert.equal((await failBill.json()).error.code, "BILLING_PROVIDER_NOT_CONFIGURED");
  });

  // 2. Full integration test with test billing webhook enabled
  await withServer(
    async (baseUrl, jwtSecret) => {
      const alice = signJwt("alice-1", jwtSecret);
      const bob = signJwt("bob-2", jwtSecret);

      // Media upload URL, completion, signed URL authorization
      const up = await fetch(`${baseUrl}/api/v1/media/upload-url`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ purpose: "CHAT_ATTACHMENT", mimeType: "image/jpeg", sizeBytes: 4096, visibility: "PRIVATE" }),
      });
      assert.equal(up.status, 201);
      const mediaId = (await up.json()).data.mediaId;

      const complete = await fetch(`${baseUrl}/api/v1/media/complete`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ mediaId }),
      });
      assert.equal((await complete.json()).data.malwareScanStatus, "NOT_CONFIGURED");

      const bobSigned = await fetch(`${baseUrl}/api/v1/media/signed-url?mediaId=${mediaId}`, {
        headers: { Authorization: `Bearer ${bob}` },
      });
      assert.equal(bobSigned.status, 403);

      const aliceSigned = await fetch(`${baseUrl}/api/v1/media/signed-url?mediaId=${mediaId}`, {
        headers: { Authorization: `Bearer ${alice}` },
      });
      assert.equal(aliceSigned.status, 200);
      assert.equal((await aliceSigned.json()).data.isPermanentPublicUrl, false);

      // Realtime deduplication & ordered polling
      const evt1 = await fetch(`${baseUrl}/api/v1/realtime/events`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ eventId: "evt-1", type: "MESSAGE_SENT", recipientUserIds: ["bob-2"] }),
      });
      assert.equal(evt1.status, 201);
      const evtDup = await fetch(`${baseUrl}/api/v1/realtime/events`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ eventId: "evt-1", type: "MESSAGE_SENT", recipientUserIds: ["bob-2"] }),
      });
      assert.equal((await evtDup.json()).data.deduplicated, true);

      const poll = await fetch(`${baseUrl}/api/v1/realtime/poll?sinceSeq=0`, {
        headers: { Authorization: `Bearer ${bob}` },
      });
      assert.equal((await poll.json()).data.events.length, 1);

      // Push device registration & privacy-safe dispatch
      assert.equal((await fetch(`${baseUrl}/api/v1/notifications/devices`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ deviceToken: "fcm-tok-1" }),
      })).status, 200);

      const push = await fetch(`${baseUrl}/api/v1/notifications/dispatch`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ notificationId: "n1", hideSensitiveBody: true, body: "Secret text" }),
      });
      assert.equal((await push.json()).data.body, "New update on Pik");

      // Subscriptions verify & manage
      const verify = await fetch(`${baseUrl}/api/v1/subscriptions/verify-purchase`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ planId: "PIK_PLUS", purchaseToken: "tok-1" }),
      });
      assert.equal(verify.status, 201);

      const cancel = await fetch(`${baseUrl}/api/v1/subscriptions/manage`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ action: "CANCEL" }),
      });
      assert.equal((await cancel.json()).data.subscription.status, "CANCELLED");

      // Location opt-in enforcement & coarse rounding
      const noOpt = await fetch(`${baseUrl}/api/v1/location`, {
        method: "PUT",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ locationOptIn: false, latitude: 12.9716, longitude: 77.5946 }),
      });
      assert.equal(noOpt.status, 403);

      const okLoc = await fetch(`${baseUrl}/api/v1/location`, {
        method: "PUT",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
        body: JSON.stringify({ locationOptIn: true, latitude: 12.9716, longitude: 77.5946 }),
      });
      assert.equal(okLoc.status, 200);
      assert.equal((await okLoc.json()).data.coarseLat, 12.97);
    },
    { allowTestBillingWebhook: true },
  );
});
