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

async function withServer(fn) {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-exp-fin-"));
  const jwtSecret = "pik-exp-fin-secret-32bytes-key";
  const repo = createPersistenceRepository({ env: {}, dataDir });
  const server = createPikHttpServer({ jwtSecret, repository: repo });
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

test("experiences, celebrations, gifts separate from debt, and exact-decimal DUO WALLET", async () => {
  await withServer(async (baseUrl, jwtSecret) => {
    const alice = signJwt("alice-1", jwtSecret);
    const bob = signJwt("bob-2", jwtSecret);
    const charlie = signJwt("charlie-3", jwtSecret);

    // 1. Experience proposal: location without opt-in blocked, valid proposal confirmed by partner
    const noLoc = await fetch(`${baseUrl}/api/v1/experiences/proposals`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ title: "Dinner", category: "FOOD", partnerUserId: "bob-2", locationLabel: "Indiranagar", locationOptIn: false }),
    });
    assert.equal(noLoc.status, 403);

    const propRes = await fetch(`${baseUrl}/api/v1/experiences/proposals`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ title: "Indie Movie Night", category: "MOVIE", partnerUserId: "bob-2" }),
    });
    assert.equal(propRes.status, 201);
    const prop = (await propRes.json()).data;

    const charlieConfirm = await fetch(`${baseUrl}/api/v1/experiences/proposals/respond`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${charlie}` },
      body: JSON.stringify({ proposalId: prop.id, action: "CONFIRM" }),
    });
    assert.equal(charlieConfirm.status, 403);

    const bobConfirm = await fetch(`${baseUrl}/api/v1/experiences/proposals/respond`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ proposalId: prop.id, action: "CONFIRM" }),
    });
    assert.equal(bobConfirm.status, 200);
    assert.equal((await bobConfirm.json()).data.status, "CONFIRMED");

    // 2. Celebrations & Gifts (isDebt: false)
    const celRes = await fetch(`${baseUrl}/api/v1/celebrations`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ title: "Bob's Birthday", occasionType: "BIRTHDAY", dateIso: "2026-12-20", partnerUserId: "bob-2" }),
    });
    assert.equal(celRes.status, 201);

    const giftRes = await fetch(`${baseUrl}/api/v1/gifts`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ recipientUserId: "bob-2", occasion: "BIRTHDAY", title: "Coffee Tasting Set" }),
    });
    assert.equal(giftRes.status, 201);
    assert.equal((await giftRes.json()).data.isDebt, false);

    // 3. DUO WALLET: Split mismatch rejected, exact decimal created, idempotent, optimistic concurrency, settlement
    const mismatch = await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({
        connectionId: "conn-1",
        title: "Tickets",
        totalAmount: "150.25",
        idempotencyKey: "exp-k1",
        shares: [
          { participantId: "alice-1", shareAmount: "75.00" },
          { participantId: "bob-2", shareAmount: "75.00" },
        ],
      }),
    });
    assert.equal(mismatch.status, 400);

    const createExp = await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({
        connectionId: "conn-1",
        title: "Tickets",
        totalAmount: "150.25",
        idempotencyKey: "exp-k1",
        shares: [
          { participantId: "alice-1", shareAmount: "75.13" },
          { participantId: "bob-2", shareAmount: "75.12" },
        ],
      }),
    });
    assert.equal(createExp.status, 201);
    const exp = (await createExp.json()).data;

    // Duplicate idempotencyKey returns 200 without duplicating
    const dupExp = await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({
        connectionId: "conn-1",
        title: "Tickets",
        totalAmount: "150.25",
        idempotencyKey: "exp-k1",
        shares: [
          { participantId: "alice-1", shareAmount: "75.13" },
          { participantId: "bob-2", shareAmount: "75.12" },
        ],
      }),
    });
    assert.equal(dupExp.status, 200);

    // Non-payer cannot edit
    const bobEdit = await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ expenseId: exp.id, expectedVersion: 1, title: "Tampered" }),
    });
    assert.equal(bobEdit.status, 403);

    // Stale version rejected (409)
    const staleEdit = await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ expenseId: exp.id, expectedVersion: 99, title: "Updated" }),
    });
    assert.equal(staleEdit.status, 409);

    // Valid edit -> version 2, total 200.00 (100.00 each)
    const validEdit = await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({
        expenseId: exp.id,
        expectedVersion: 1,
        title: "Tickets + Snacks",
        totalAmount: "200.00",
        shares: [
          { participantId: "alice-1", shareAmount: "100.00" },
          { participantId: "bob-2", shareAmount: "100.00" },
        ],
      }),
    });
    assert.equal(validEdit.status, 200);
    assert.equal((await validEdit.json()).data.version, 2);

    // Settlement confirmation (authoritative server calculation)
    const settleRes = await fetch(`${baseUrl}/api/v1/finance/settlements/confirm`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ connectionId: "conn-1" }),
    });
    assert.equal(settleRes.status, 200);
    assert.equal((await settleRes.json()).data.settledNetBalance, "100.00");

    // Reconciliation export authorized for participant, forbidden for outsider
    const charlieExport = await fetch(`${baseUrl}/api/v1/finance/export?connectionId=conn-1`, {
      headers: { Authorization: `Bearer ${charlie}` },
    });
    assert.equal(charlieExport.status, 403);

    const aliceExport = await fetch(`${baseUrl}/api/v1/finance/export?connectionId=conn-1`, {
      headers: { Authorization: `Bearer ${alice}` },
    });
    assert.equal(aliceExport.status, 200);
    const exportData = (await aliceExport.json()).data;
    assert.equal(exportData.giftsExcludedFromDebt, true);
    assert.ok(exportData.csv.includes("Tickets + Snacks"));

    // Dispute workflow excludes disputed expense from net balance & logs EXPENSE_DISPUTED
    const dispCreate = await (await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({
        connectionId: "conn-dispute",
        title: "Disputed Dinner",
        totalAmount: "200.00",
        idempotencyKey: "exp-dispute-1",
        shares: [
          { participantId: "alice-1", shareAmount: "100.00" },
          { participantId: "bob-2", shareAmount: "100.00" },
        ],
      }),
    })).json();
    const disputeRes = await fetch(`${baseUrl}/api/v1/finance/expenses/dispute`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ expenseId: dispCreate.data.id, reason: "Amount mismatch" }),
    });
    assert.equal(disputeRes.status, 200);
    const listAfterDispute = await (await fetch(`${baseUrl}/api/v1/finance/expenses?connectionId=conn-dispute`, {
      headers: { Authorization: `Bearer ${alice}` },
    })).json();
    assert.equal(listAfterDispute.data.netAgreedBalance, "0.00");
    assert.ok(listAfterDispute.data.auditRecords.some((a) => a.action === "EXPENSE_DISPUTED"));
  });
});
