import assert from "node:assert/strict";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";

function createRelationalSqlHarness() {
  const tables = {
    users: new Map(),
    user_sessions: new Map(),
    consent_records: new Map(),
    user_profiles: new Map(),
    conversations: new Map(),
    conversation_members: new Map(),
    encrypted_messages: new Map(),
    financial_expenses: new Map(),
    financial_expense_shares: new Map(),
    support_tickets: new Map(),
    social_posts: new Map(),
    user_blocks: new Map(),
    moderation_cases: new Map(),
    pik_domain_records: new Map(),
  };
  let txBackup = null;

  return {
    tables,
    async query(sql, params = []) {
      const s = sql.trim();
      if (s === "BEGIN") {
        txBackup = new Map(Object.entries(tables).map(([k, m]) => [k, new Map(m)]));
        return { rows: [] };
      }
      if (s === "COMMIT") {
        txBackup = null;
        return { rows: [] };
      }
      if (s === "ROLLBACK") {
        if (txBackup) {
          for (const [k, m] of txBackup.entries()) tables[k] = m;
          txBackup = null;
        }
        return { rows: [] };
      }
      if (s.includes("to_regclass")) return { rows: [{ tbl: "users" }] };
      if (s.includes("LIMIT 0") || s.includes("SELECT 1")) return { rows: [{ ok: 1 }] };

      if (s.startsWith("INSERT INTO users")) {
        tables.users.set(params[0], { id: params[0], email_hash: params[1], account_status: params[4] });
      } else if (s.startsWith("INSERT INTO user_sessions")) {
        tables.user_sessions.set(params[0], { id: params[0], user_id: params[1], is_revoked: params[6] });
      } else if (s.startsWith("INSERT INTO consent_records")) {
        tables.consent_records.set(`${params[0]}:${params[1]}`, { user_id: params[0], consent_scope: params[1], granted: params[2] });
      } else if (s.startsWith("INSERT INTO user_profiles")) {
        tables.user_profiles.set(params[0], { user_id: params[0], username: params[1], display_name: params[2] });
      } else if (s.startsWith("INSERT INTO conversations")) {
        tables.conversations.set(params[0], { id: params[0], conversation_type: params[1] });
      } else if (s.startsWith("INSERT INTO conversation_members")) {
        tables.conversation_members.set(`${params[0]}:${params[1]}`, { conversation_id: params[0], user_id: params[1] });
      } else if (s.startsWith("INSERT INTO encrypted_messages")) {
        tables.encrypted_messages.set(params[0], { id: params[0], conversation_id: params[1], sender_id: params[2], sequence_number: params[4], delivery_state: params[7] });
      } else if (s.startsWith("INSERT INTO financial_expenses")) {
        tables.financial_expenses.set(params[0], { id: params[0], connection_id: params[1], total_amount: params[3] });
      } else if (s.startsWith("INSERT INTO financial_expense_shares")) {
        tables.financial_expense_shares.set(`${params[0]}:${params[1]}`, { expense_id: params[0], participant_id: params[1], share_amount: params[2] });
      } else if (s.startsWith("INSERT INTO support_tickets")) {
        tables.support_tickets.set(params[0], { id: params[0], user_id: params[1], subject: params[3], status: params[4] });
      } else if (s.startsWith("INSERT INTO pik_domain_records")) {
        const key = `${params[0]}:${params[1]}`;
        if (tables.pik_domain_records.has(key)) return { rows: [] };
        tables.pik_domain_records.set(key, { domain: params[0], record_key: params[1], schema_version: params[2], payload: JSON.parse(params[3]), version: 1 });
        return { rows: [{ version: 1, schema_version: params[2] }] };
      } else if (s.startsWith("UPDATE pik_domain_records")) {
        const key = `${params[0]}:${params[1]}`;
        const cur = tables.pik_domain_records.get(key);
        if (!cur || cur.version !== Number(params[4])) return { rows: [] };
        cur.payload = JSON.parse(params[2]);
        cur.version += 1;
        return { rows: [{ version: cur.version, schema_version: cur.schema_version }] };
      } else if (s.startsWith("SELECT domain, record_key, schema_version, payload, version FROM pik_domain_records")) {
        return { rows: [...tables.pik_domain_records.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM users")) {
        return { rows: [...tables.users.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM user_sessions")) {
        return { rows: [...tables.user_sessions.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM user_profiles")) {
        return { rows: [...tables.user_profiles.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM conversations")) {
        return { rows: [...tables.conversations.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM conversation_members")) {
        return { rows: [...tables.conversation_members.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM encrypted_messages")) {
        return { rows: [...tables.encrypted_messages.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM financial_expenses")) {
        return { rows: [...tables.financial_expenses.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM financial_expense_shares")) {
        return { rows: [...tables.financial_expense_shares.values()] };
      } else if (s.startsWith("SELECT") && s.includes("FROM support_tickets")) {
        return { rows: [...tables.support_tickets.values()] };
      }
      return { rows: [] };
    },
  };
}

test("Relational PostgreSQL repositories persist normalized tables in transactions and hydrate across cold starts", async () => {
  const sqlClient = createRelationalSqlHarness();
  const repo1 = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient });
  assert.ok(repo1.relationalRepos);

  await repo1.saveAuthSnapshot({
    usersById: new Map([["u1", { userId: "u1", email: "a@pik.in", ageEligible18Plus: true }]]),
    userIdByEmail: new Map([["a@pik.in", "u1"]]),
    sessionsById: new Map([["s1", { sessionId: "s1", userId: "u1" }]]),
    sessionIdByRefreshHash: new Map(),
    consentsByUserId: new Map([["u1", [{ scope: "DISCOVERY_DATING", granted: true }]]]),
    verificationsByUserId: new Map(),
    onboardingByUserId: new Map(),
    recoveryTokensByHash: new Map(),
    auditEvents: [],
  });

  await repo1.saveChatSnapshot({
    conversationsById: new Map([["c1", { id: "c1", members: ["u1", "u2"] }]]),
    messages: [{ id: "m1", conversationId: "c1", senderId: "u1", clientIdempotencyKey: "k1", sequenceNumber: 1, ciphertextB64: "ZW5j" }],
    seqByConv: new Map([["c1", 1]]),
    firstContactsBySender: new Map(),
  });

  await repo1.saveFinanceSnapshot({
    expensesById: new Map([
      ["e1", { id: "e1", connectionId: "conn1", payerId: "u1", totalAmount: "100.00", mutualAgreementConfirmed: true, shares: [{ participantId: "u1", shareAmount: "50.00" }] }],
    ]),
    expenseIdByIdemKey: new Map(),
    auditRecords: [],
  });

  await repo1.flushPendingWrites();

  assert.equal(sqlClient.tables.users.size, 1);
  assert.equal(sqlClient.tables.user_sessions.size, 1);
  assert.equal(sqlClient.tables.consent_records.size, 1);
  assert.equal(sqlClient.tables.conversations.size, 1);
  assert.equal(sqlClient.tables.conversation_members.size, 2);
  assert.equal(sqlClient.tables.encrypted_messages.size, 1);
  assert.equal(sqlClient.tables.financial_expenses.size, 1);
  assert.equal(sqlClient.tables.financial_expense_shares.size, 1);

  // Clear generic snapshot table to prove cold-start hydration reconstructs directly from normalized relational tables
  sqlClient.tables.pik_domain_records.clear();

  // Cold-start hydration on repo2 reads normalized relational tables
  const repo2 = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient });
  const hyd = await repo2.hydrate();
  assert.equal(hyd.relational, true);
  assert.equal(repo2.loadAuthSnapshot().usersById.get("u1").email, "a@pik.in");
  assert.equal(repo2.loadChatSnapshot().messages.length, 1);
  assert.equal(repo2.loadChatSnapshot().conversationsById.get("c1").members.length, 2);
  assert.equal(repo2.loadFinanceSnapshot().expensesById.get("e1").totalAmount, "100.00");
  const rel = await repo2.relationalRepos.hydrateRelationalDomains();
  assert.equal(rel.usersCount, 1);
  assert.equal(rel.conversationsCount, 1);
  assert.equal(rel.messagesCount, 1);
  assert.equal(rel.expensesCount, 1);
});
