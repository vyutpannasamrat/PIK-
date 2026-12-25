import assert from "node:assert/strict";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";

function createRelationalSqlHarness() {
  const tables = {
    users: new Map(),
    user_sessions: new Map(),
    consent_records: new Map(),
    user_profiles: new Map(),
    discovery_interests: new Map(),
    mutual_matches: new Map(),
    conversations: new Map(),
    conversation_members: new Map(),
    encrypted_messages: new Map(),
    financial_expenses: new Map(),
    financial_expense_shares: new Map(),
    support_tickets: new Map(),
    social_posts: new Map(),
    stories: new Map(),
    user_blocks: new Map(),
    moderation_cases: new Map(),
    explore_proposals: new Map(),
    gift_records: new Map(),
    experience_sessions: new Map(),
    promises: new Map(),
    selfcare_habits: new Map(),
    user_achievements: new Map(),
    user_settings: new Map(),
    media_objects: new Map(),
    push_devices: new Map(),
    user_locations: new Map(),
    user_entitlements: new Map(),
    dsar_requests: new Map(),
    admin_chained_audit_logs: new Map(),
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
      if (s.includes("to_regclass")) {
        const tbl = String(params[0] ?? "public.users").replace(/^public\./, "");
        return { rows: [{ tbl: tables[tbl] ? tbl : null }] };
      }
      if (s.includes("LIMIT 0") || s.includes("SELECT 1")) return { rows: [{ ok: 1 }] };

      if (s.startsWith("INSERT INTO users")) {
        tables.users.set(params[0], { id: params[0], email_hash: params[1], account_status: params[4] });
      } else if (s.startsWith("INSERT INTO user_sessions")) {
        tables.user_sessions.set(params[0], { id: params[0], user_id: params[1], is_revoked: params[6] });
      } else if (s.startsWith("INSERT INTO consent_records")) {
        tables.consent_records.set(`${params[0]}:${params[1]}`, { user_id: params[0], consent_scope: params[1], granted: params[2] });
      } else if (s.startsWith("INSERT INTO user_profiles")) {
        tables.user_profiles.set(params[0], { user_id: params[0], username: params[1], display_name: params[2] });
      } else if (s.startsWith("INSERT INTO discovery_interests")) {
        tables.discovery_interests.set(params[0], { id: params[0], actor_user_id: params[1], target_user_id: params[2], mode: params[3], decision: params[4] });
      } else if (s.startsWith("INSERT INTO mutual_matches")) {
        tables.mutual_matches.set(params[0], { id: params[0], user_a: params[1], user_b: params[2], mode: params[3], status: params[4], matched_at: params[5] });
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
        assert.match(s, /requester_user_id/);
        assert.match(s, /ticket_number/);
        tables.support_tickets.set(params[0], { id: params[0], ticket_number: params[1], requester_user_id: params[2], subject: params[4], description: params[5], status: params[6], priority: params[7] });
      } else if (s.startsWith("INSERT INTO social_posts")) {
        assert.match(s, /body_text/);
        tables.social_posts.set(params[0], { id: params[0], author_id: params[1], audience: params[2], body_text: params[3], media_keys: params[4], created_at: params[5] });
      } else if (s.startsWith("INSERT INTO stories")) {
        tables.stories.set(params[0], { id: params[0], author_id: params[1], audience: params[2], media_key: params[3] });
      } else if (s.startsWith("INSERT INTO user_blocks")) {
        tables.user_blocks.set(`${params[0]}:${params[1]}`, { blocker_id: params[0], blocked_id: params[1] });
      } else if (s.startsWith("INSERT INTO moderation_cases")) {
        assert.match(s, /report_id/);
        assert.match(s, /assigned_moderator_id/);
        tables.moderation_cases.set(params[0], { id: params[0], report_id: params[1], status: params[6] });
      } else if (s.startsWith("INSERT INTO explore_proposals")) {
        tables.explore_proposals.set(params[0], { id: params[0], proposer_id: params[1], connection_id: params[2], category: params[3], title: params[4], status: params[7] });
      } else if (s.startsWith("INSERT INTO gift_records")) {
        tables.gift_records.set(params[0], { id: params[0], connection_id: params[1], title: params[4] });
      } else if (s.startsWith("INSERT INTO experience_sessions")) {
        tables.experience_sessions.set(params[0], { id: params[0], experience_type: params[1], creator_user_id: params[2], partner_user_id: params[3], mutual_consent_confirmed: params[4], payload: params[6], created_at: params[7] });
      } else if (s.startsWith("INSERT INTO promises")) {
        tables.promises.set(params[0], { id: params[0], creator_id: params[1], connection_id: params[2], title: params[3], recurrence_rule: params[4], user_timezone: params[5], completed: params[7], created_at: params[8] });
      } else if (s.startsWith("INSERT INTO selfcare_habits")) {
        tables.selfcare_habits.set(params[0], { id: params[0], user_id: params[1], title: params[2], completed_count: params[3], created_at: params[4] });
      } else if (s.startsWith("INSERT INTO user_achievements")) {
        tables.user_achievements.set(`${params[0]}:${params[1]}`, { user_id: params[0], code: params[1], title: params[2], earned_at: params[3] });
      } else if (s.startsWith("INSERT INTO user_settings")) {
        tables.user_settings.set(params[0], { user_id: params[0], notification_mode: params[1], read_receipts_enabled: params[2], discoverable_in_friends: params[3], discoverable_in_dating: params[4], discoverable_in_casual: params[5], accessibility: params[6], updated_at: params[7] });
      } else if (s.startsWith("INSERT INTO media_objects")) {
        tables.media_objects.set(params[0], { id: params[0], owner_user_id: params[1], purpose: params[2], mime_type: params[3], size_bytes: params[4], object_key: params[5], visibility: params[6], allowed_viewer_ids: params[7], status: params[8], malware_scan_status: params[9], csam_scan_status: params[10], created_at_ms: params[11] });
      } else if (s.startsWith("INSERT INTO push_devices")) {
        tables.push_devices.set(params[0], { device_token: params[0], user_id: params[1], platform: params[2], active: params[3], updated_at: params[4] });
      } else if (s.startsWith("INSERT INTO user_locations")) {
        tables.user_locations.set(params[0], { user_id: params[0], coarse_lat: params[1], coarse_lon: params[2], accuracy_km: params[3], updated_at: params[4] });
      } else if (s.startsWith("INSERT INTO user_entitlements")) {
        tables.user_entitlements.set(params[0], { user_id: params[0], tier: params[1] });
      } else if (s.startsWith("INSERT INTO dsar_requests")) {
        tables.dsar_requests.set(params[0], { id: params[0], user_id: params[1], request_type: params[2], idempotency_key: params[3], status: params[4], steps_completed: params[5], partial_failures: params[6], created_at: params[7], completed_at: params[8] });
      } else if (s.startsWith("INSERT INTO admin_chained_audit_logs")) {
        tables.admin_chained_audit_logs.set(params[0], { id: params[0], prev_hash: params[1], entry_hash: params[2], staff_id: params[3], action: params[4], target_id: params[5], metadata: params[6], created_at: params[7] });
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
      } else {
        for (const [tbl, map] of Object.entries(tables)) {
          if (s.startsWith("SELECT") && new RegExp(`FROM ${tbl}(\\s|$)`).test(s)) {
            return { rows: [...map.values()] };
          }
        }
      }
      return { rows: [] };
    },
  };
}

test("All 14 domains persist to normalized PostgreSQL tables in transactions and hydrate across cold starts", async () => {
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
  await repo1.saveProfileSnapshot({
    profilesByUserId: new Map([["u1", { userId: "u1", username: "alice", displayName: "Alice", modes: { FRIENDS: true } }]]),
    blocksByUserId: new Map(),
    reports: [],
    questionnaireByUserId: new Map(),
  });
  await repo1.saveMatchingSnapshot({
    requestsById: new Map([["req1", { id: "req1", senderUserId: "u1", targetUserId: "u2", mode: "FRIENDS", status: "PENDING" }]]),
    connectionsById: new Map([["m1", { id: "m1", userA: "u2", userB: "u1", mode: "FRIENDS", status: "ACTIVE" }]]),
    blocksByUserId: new Map(),
  });
  await repo1.saveChatSnapshot({
    conversationsById: new Map([["c1", { id: "c1", members: ["u1", "u2"] }]]),
    messages: [{ id: "m1", conversationId: "c1", senderId: "u1", clientIdempotencyKey: "k1", sequenceNumber: 1, ciphertextB64: "ZW5j" }],
    seqByConv: new Map([["c1", 1]]),
    firstContactsBySender: new Map(),
    preKeyBundlesByUserId: new Map(),
  });
  await repo1.saveFinanceSnapshot({
    expensesById: new Map([
      ["e1", { id: "e1", connectionId: "conn1", payerId: "u1", totalAmount: "100.00", mutualAgreementConfirmed: true, shares: [{ participantId: "u1", shareAmount: "50.00" }] }],
    ]),
    expenseIdByIdemKey: new Map(),
    auditRecords: [],
  });
  await repo1.saveSupportSnapshot({
    tickets: new Map([["t1", { id: "t1", ticketNumber: "PIK-1001", userId: "u1", categorySlug: "chat-messaging", subject: "Help", status: "OPEN", priority: "NORMAL" }]]),
    messagesByTicket: new Map(),
    internalNotesByTicket: new Map(),
    historyByTicket: new Map(),
    auditEvents: [],
    betaFeedback: [],
    ticketSeq: 1001,
  });
  await repo1.saveSocialSnapshot({
    postsById: new Map([["p1", { id: "p1", authorId: "u1", audience: "PUBLIC", body: "Hello Pik!" }]]),
    commentsByPostId: new Map(),
    storiesById: new Map([["st1", { id: "st1", authorId: "u1", audience: "FRIENDS", mediaKey: "k-story" }]]),
    groupsById: new Map(),
    groupPostsByGroupId: new Map(),
    savedPostsByUserId: new Map(),
    followingByUserId: new Map(),
    reports: [],
  });
  await repo1.saveSafetySnapshot({
    blocksByUserId: new Map([["u1", ["u9"]]]),
    casesById: new Map([["mc1", { id: "mc1", reportId: "rep1", status: "OPEN", decision: "WARNING" }]]),
    appealsByCaseId: new Map(),
    checkInsById: new Map(),
    auditLogs: [],
  });
  await repo1.saveExperienceSnapshot({
    proposalsById: new Map([["ep1", { id: "ep1", creatorUserId: "u1", connectionId: "conn1", category: "DATE", title: "Coffee", status: "CONFIRMED" }]]),
    celebrationsById: new Map(),
    giftsById: new Map([["g1", { id: "g1", connectionId: "conn1", giverUserId: "u1", recipientUserId: "u2", title: "Book", occasion: "BIRTHDAY" }]]),
    sessionsById: new Map([["es1", { id: "es1", experienceType: "DATE_ROULETTE", creatorUserId: "u1", partnerUserId: "u2", mutualConsentConfirmed: true, payload: {} }]]),
  });
  await repo1.saveFeaturesSnapshot({
    promisesById: new Map([["pr1", { id: "pr1", creatorId: "u1", title: "Call Sunday", recurrenceRule: "WEEKLY", userTimezone: "Asia/Kolkata", completed: false }]]),
    habitsByUserId: new Map([["u1", [{ id: "h1", title: "Hydrate", completedCount: 3 }]]]),
    achievementsByUserId: new Map([["u1", [{ code: "FIRST_SELFCARE_STEP", title: "Mindful Beginning" }]]]),
    settingsByUserId: new Map([["u1", { notificationMode: "QUIET", readReceiptsEnabled: false, accessibility: { reduceMotion: true } }]]),
  });
  await repo1.saveMediaSnapshot({
    objectsById: new Map([["med1", { id: "med1", ownerUserId: "u1", purpose: "PROFILE_PHOTO", mimeType: "image/jpeg", sizeBytes: 1024, objectKey: "profile_photo/u1/med1.jpg", visibility: "PRIVATE", status: "READY" }]]),
  });
  await repo1.savePlatformSnapshot({
    devicesByUserId: new Map([["u1", [{ deviceToken: "fcm-tok-1", platform: "ANDROID", active: true }]]]),
    dispatchedNotificationIds: new Set(),
    subscriptionsByUserId: new Map([["u1", { planId: "PIK_PLUS", status: "ACTIVE", expiresAtMs: Date.now() + 86400_000 }]]),
    purchaseTokensSeen: new Set(),
    purchaseHistoryByUserId: new Map(),
    locationByUserId: new Map([["u1", { coarseLat: 12.97, coarseLon: 77.59, accuracyKm: 5 }]]),
  });
  await repo1.saveAdminSnapshot({
    staffById: new Map(),
    staffIdByEmail: new Map(),
    revokedStaffIds: new Set(),
    modNotesByCaseId: new Map(),
    legalHoldCaseIds: new Set(),
    evidenceAccessLogs: [],
    chainedAuditLogs: [{ id: "al1", prevHash: "GENESIS", entryHash: "h1", staffId: "st-1", action: "LOGIN", targetId: "st-1", metadata: {} }],
  });
  await repo1.saveDsarSnapshot({
    requestsById: new Map([["dr1", { id: "dr1", userId: "u1", type: "DELETION", status: "COMPLETED", stepsCompleted: ["AUTH_SESSIONS_REVOKED"], partialFailures: [] }]]),
  });

  await repo1.flushPendingWrites();

  assert.equal(sqlClient.tables.users.size, 1);
  assert.equal(sqlClient.tables.user_profiles.size, 1);
  assert.equal(sqlClient.tables.discovery_interests.size, 1);
  assert.equal(sqlClient.tables.mutual_matches.size, 1);
  assert.equal(sqlClient.tables.social_posts.size, 1);
  assert.equal(sqlClient.tables.stories.size, 1);
  assert.equal(sqlClient.tables.user_blocks.size, 1);
  assert.equal(sqlClient.tables.moderation_cases.size, 1);
  assert.equal(sqlClient.tables.explore_proposals.size, 1);
  assert.equal(sqlClient.tables.gift_records.size, 1);
  assert.equal(sqlClient.tables.experience_sessions.size, 1);
  assert.equal(sqlClient.tables.promises.size, 1);
  assert.equal(sqlClient.tables.selfcare_habits.size, 1);
  assert.equal(sqlClient.tables.user_achievements.size, 1);
  assert.equal(sqlClient.tables.user_settings.size, 1);
  assert.equal(sqlClient.tables.media_objects.size, 1);
  assert.equal(sqlClient.tables.push_devices.size, 1);
  assert.equal(sqlClient.tables.user_locations.size, 1);
  assert.equal(sqlClient.tables.user_entitlements.size, 1);
  assert.equal(sqlClient.tables.dsar_requests.size, 1);
  assert.equal(sqlClient.tables.admin_chained_audit_logs.size, 1);
  assert.equal(sqlClient.tables.mutual_matches.get("m1").user_a, "u1"); // canonical pair ordering!

  // Clear generic snapshot table to prove cold-start hydration reconstructs directly from normalized relational tables
  sqlClient.tables.pik_domain_records.clear();

  const repo2 = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient });
  const hyd = await repo2.hydrate();
  assert.equal(hyd.relational, true);
  assert.equal(repo2.loadAuthSnapshot().usersById.get("u1").email, "a@pik.in");
  assert.equal(repo2.loadProfileSnapshot().profilesByUserId.get("u1").displayName, "Alice");
  assert.equal(repo2.loadMatchingSnapshot().connectionsById.get("m1").mode, "FRIENDS");
  assert.equal(repo2.loadChatSnapshot().messages.length, 1);
  assert.equal(repo2.loadSocialSnapshot().postsById.get("p1").body, "Hello Pik!");
  assert.deepEqual(repo2.loadSafetySnapshot().blocksByUserId.get("u1"), ["u9"]);
  assert.equal(repo2.loadFinanceSnapshot().expensesById.get("e1").totalAmount, "100.00");
  assert.equal(repo2.loadSupportSnapshot().tickets.get("t1").ticketNumber, "PIK-1001");
  assert.equal(repo2.loadExperienceSnapshot().sessionsById.get("es1").experienceType, "DATE_ROULETTE");
  assert.equal(repo2.loadFeaturesSnapshot().promisesById.get("pr1").title, "Call Sunday");
  assert.equal(repo2.loadFeaturesSnapshot().settingsByUserId.get("u1").notificationMode, "QUIET");
  assert.equal(repo2.loadMediaSnapshot().objectsById.get("med1").status, "READY");
  assert.equal(repo2.loadPlatformSnapshot().devicesByUserId.get("u1")[0].deviceToken, "fcm-tok-1");
  assert.equal(repo2.loadDsarSnapshot().requestsById.get("dr1").status, "COMPLETED");
  assert.equal(repo2.loadAdminSnapshot().chainedAuditLogs[0].entryHash, "h1");
});

test("saveAuthRelational accepts canonical auth.mjs shapes (id, verificationStatus, refreshHash, consentType)", async () => {
  const sqlClient = createRelationalSqlHarness();
  const repo = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient });
  await repo.hydrate();
  await repo.saveAuthSnapshot({
    usersById: new Map([
      ["u-auth-1", { id: "u-auth-1", email: "canon@pik.in", passwordHash: "salt:h", verificationStatus: "VERIFIED", accountStatus: "ACTIVE" }],
    ]),
    userIdByEmail: new Map([["canon@pik.in", "u-auth-1"]]),
    sessionsById: new Map([
      ["s-auth-1", { id: "s-auth-1", userId: "u-auth-1", refreshHash: "rh-123", expiresAt: "2027-01-01T00:00:00Z", revokedAt: null }],
    ]),
    sessionIdByRefreshHash: new Map([["rh-123", "s-auth-1"]]),
    consentsByUserId: new Map([
      ["u-auth-1", [{ id: "c1", userId: "u-auth-1", consentType: "DISCOVERY_DATING", granted: true, policyVersion: "2026-12-01" }]],
    ]),
    verificationsByUserId: new Map(),
    onboardingByUserId: new Map(),
    recoveryTokensByHash: new Map(),
    pilotOtpChallengesByDestination: new Map(),
    auditEvents: [],
  });
  await repo.flushPendingWrites();
  assert.equal(sqlClient.tables.users.get("u-auth-1").email_hash, "canon@pik.in");
  assert.equal(sqlClient.tables.user_sessions.get("s-auth-1").user_id, "u-auth-1");
  assert.equal(sqlClient.tables.consent_records.get("u-auth-1:DISCOVERY_DATING").granted, true);
});
