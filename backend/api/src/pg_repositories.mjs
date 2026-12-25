/**
 * Domain-Specific Relational PostgreSQL Repositories (0001–0012 schema).
 * Persists and hydrates normalized relational tables inside SQL transactions
 * across all 14 backend domains instead of relying solely on generic JSON snapshots.
 */

const VALID_POST_AUDIENCES = new Set(["PUBLIC", "FRIENDS", "CLOSE_CIRCLES", "PRIVATE"]);
const VALID_EXPLORE_CATEGORIES = new Set(["FOOD", "MOVIE", "GIFT", "DATE_ROULETTE", "CITY_SECRET"]);
const VALID_EXPLORE_STATUSES = new Set(["PROPOSED", "MUTUALLY_CONFIRMED", "RESCHEDULED", "CANCELLED"]);
const VALID_MOD_DECISIONS = new Set(["NO_ACTION", "WARNING", "TEMPORARY_RESTRICTION", "SUSPENDED"]);
const VALID_MOD_STATUSES = new Set(["OPEN", "IN_REVIEW", "DECIDED", "APPEALED", "APPEAL_RESOLVED"]);

function mapExploreCategoryToDb(category) {
  if (VALID_EXPLORE_CATEGORIES.has(category)) return category;
  if (category === "DATE") return "DATE_ROULETTE";
  if (category === "ACTIVITY" || category === "SHARED_PLAN") return "CITY_SECRET";
  return "FOOD";
}

function mapExploreStatusToDb(status) {
  if (VALID_EXPLORE_STATUSES.has(status)) return status;
  if (status === "CONFIRMED") return "MUTUALLY_CONFIRMED";
  return "PROPOSED";
}

function canonicalPair(userA, userB) {
  return String(userA) <= String(userB) ? [userA, userB] : [userB, userA];
}

export function createRelationalPgRepositories(sqlClient, withTransaction) {
  async function tableExists(tableName) {
    const res = await sqlClient.query(`SELECT to_regclass($1) AS tbl`, [`public.${tableName}`]);
    return Boolean(res.rows?.[0]?.tbl);
  }

  async function saveAuthRelational(store) {
    return withTransaction(async (client) => {
      for (const user of store.usersById.values()) {
        const userId = user.id ?? user.userId;
        const ageEligible = Boolean(user.ageEligible18Plus ?? (user.verificationStatus === "VERIFIED"));
        await client.query(
          `INSERT INTO users (id, email_hash, password_hash, age_eligible_18_plus, account_status, preferred_timezone, preferred_currency, created_at, updated_at, deleted_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10)
           ON CONFLICT (id) DO UPDATE SET
             email_hash = EXCLUDED.email_hash,
             password_hash = EXCLUDED.password_hash,
             age_eligible_18_plus = EXCLUDED.age_eligible_18_plus,
             account_status = EXCLUDED.account_status,
             updated_at = EXCLUDED.updated_at,
             deleted_at = EXCLUDED.deleted_at`,
          [
            userId,
            user.email,
            user.passwordHash ?? null,
            ageEligible,
            user.accountStatus ?? "ACTIVE",
            user.preferredTimezone ?? "Asia/Kolkata",
            user.preferredCurrency ?? "INR",
            user.createdAt ?? new Date().toISOString(),
            user.updatedAt ?? new Date().toISOString(),
            user.deletionRequestedAt ?? null,
          ],
        );
      }

      for (const s of store.sessionsById.values()) {
        const sessionId = s.id ?? s.sessionId;
        const refreshHash = s.refreshHash ?? s.refreshTokenHash ?? "";
        await client.query(
          `INSERT INTO user_sessions (id, user_id, device_id, device_label, refresh_token_hash, token_family_id, is_revoked, last_active_at, expires_at, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10)
           ON CONFLICT (id) DO UPDATE SET
             refresh_token_hash = EXCLUDED.refresh_token_hash,
             is_revoked = EXCLUDED.is_revoked,
             last_active_at = EXCLUDED.last_active_at`,
          [
            sessionId,
            s.userId,
            s.deviceId ?? "android-device",
            s.deviceLabel ?? "Pik Android",
            refreshHash,
            s.familyId ?? s.tokenFamilyId ?? sessionId,
            Boolean(s.revokedAt),
            s.lastActiveAt ?? s.createdAt ?? new Date().toISOString(),
            s.expiresAt ?? new Date(Date.now() + 86400_000).toISOString(),
            s.createdAt ?? new Date().toISOString(),
          ],
        );
      }

      for (const [userId, consents] of store.consentsByUserId.entries()) {
        for (const c of consents) {
          const scope = c.consentType ?? c.scope;
          if (!scope) continue;
          await client.query(
            `INSERT INTO consent_records (user_id, consent_scope, granted, policy_version, updated_at)
             VALUES ($1, $2, $3, $4, $5)
             ON CONFLICT (user_id, consent_scope) DO UPDATE SET
               granted = EXCLUDED.granted,
               policy_version = EXCLUDED.policy_version,
               updated_at = EXCLUDED.updated_at`,
            [userId, scope, Boolean(c.granted), c.policyVersion ?? "1.0", c.recordedAt ?? new Date().toISOString()],
          );
        }
      }
    });
  }

  async function saveProfileRelational(store) {
    return withTransaction(async (client) => {
      for (const p of store.profilesByUserId.values()) {
        await client.query(
          `INSERT INTO user_profiles (user_id, username, display_name, bio, city, profession, interests, friends_mode_enabled, dating_mode_enabled, casual_mode_enabled, updated_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10, $11)
           ON CONFLICT (user_id) DO UPDATE SET
             username = EXCLUDED.username,
             display_name = EXCLUDED.display_name,
             bio = EXCLUDED.bio,
             city = EXCLUDED.city,
             profession = EXCLUDED.profession,
             interests = EXCLUDED.interests,
             friends_mode_enabled = EXCLUDED.friends_mode_enabled,
             dating_mode_enabled = EXCLUDED.dating_mode_enabled,
             casual_mode_enabled = EXCLUDED.casual_mode_enabled,
             updated_at = EXCLUDED.updated_at`,
          [
            p.userId,
            p.username ?? p.userId,
            p.displayName ?? "",
            p.bio ?? "",
            p.city ?? "",
            p.profession ?? null,
            p.interests ?? [],
            Boolean(p.modes?.FRIENDS ?? true),
            Boolean(p.modes?.DATING ?? false),
            Boolean(p.modes?.CASUAL ?? false),
            p.updatedAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveMatchingRelational(store) {
    return withTransaction(async (client) => {
      for (const r of store.requestsById.values()) {
        const decision = r.status === "ACCEPTED" ? "LIKE" : r.status === "REJECTED" ? "PASS" : "LIKE";
        await client.query(
          `INSERT INTO discovery_interests (id, actor_user_id, target_user_id, mode, decision, created_at)
           VALUES ($1, $2, $3, $4, $5, $6)
           ON CONFLICT (id) DO UPDATE SET
             decision = EXCLUDED.decision`,
          [r.id, r.senderUserId, r.targetUserId, r.mode ?? "FRIENDS", decision, r.createdAt ?? new Date().toISOString()],
        );
      }
      for (const c of store.connectionsById.values()) {
        const [userA, userB] = canonicalPair(c.userA, c.userB);
        await client.query(
          `INSERT INTO mutual_matches (id, user_a, user_b, mode, status, matched_at)
           VALUES ($1, $2, $3, $4, $5, $6)
           ON CONFLICT (id) DO UPDATE SET
             status = EXCLUDED.status`,
          [c.id, userA, userB, c.mode ?? "FRIENDS", c.status ?? "ACTIVE", c.createdAt ?? new Date().toISOString()],
        );
      }
    });
  }

  async function saveChatRelational(store) {
    return withTransaction(async (client) => {
      for (const conv of store.conversationsById.values()) {
        await client.query(
          `INSERT INTO conversations (id, conversation_type, mode_context, created_by, created_at)
           VALUES ($1, $2, $3, $4, $5)
           ON CONFLICT (id) DO NOTHING`,
          [conv.id, conv.members.length > 2 ? "GROUP" : "DIRECT", "FRIENDS", conv.members[0] ?? "system", conv.createdAt ?? new Date().toISOString()],
        );
        for (const memberId of conv.members) {
          await client.query(
            `INSERT INTO conversation_members (conversation_id, user_id, role, joined_at)
             VALUES ($1, $2, $3, $4)
             ON CONFLICT (conversation_id, user_id) DO NOTHING`,
            [conv.id, memberId, "MEMBER", conv.createdAt ?? new Date().toISOString()],
          );
        }
      }

      for (const msg of store.messages) {
        await client.query(
          `INSERT INTO encrypted_messages (id, conversation_id, sender_id, client_idempotency_key, sequence_number, ciphertext_b64, message_kind, delivery_state, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
           ON CONFLICT (conversation_id, client_idempotency_key) DO UPDATE SET
             delivery_state = EXCLUDED.delivery_state,
             ciphertext_b64 = EXCLUDED.ciphertext_b64`,
          [
            msg.id,
            msg.conversationId,
            msg.senderId,
            msg.clientIdempotencyKey,
            msg.sequenceNumber,
            msg.ciphertextB64,
            msg.mediaRef ? "MEDIA" : "TEXT",
            msg.deliveryState ?? "SENT",
            msg.createdAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveFinanceRelational(store) {
    return withTransaction(async (client) => {
      for (const exp of store.expensesById.values()) {
        await client.query(
          `INSERT INTO financial_expenses (id, connection_id, payer_id, total_amount, currency, category, mutual_agreement_confirmed, idempotency_key, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
           ON CONFLICT (id) DO UPDATE SET
             mutual_agreement_confirmed = EXCLUDED.mutual_agreement_confirmed`,
          [
            exp.id,
            exp.connectionId,
            exp.payerId,
            exp.totalAmount,
            exp.currency ?? "INR",
            exp.category ?? "SHARED",
            Boolean(exp.mutualAgreementConfirmed),
            exp.idempotencyKey ?? exp.id,
            exp.createdAt ?? new Date().toISOString(),
          ],
        );
        for (const share of exp.shares ?? []) {
          await client.query(
            `INSERT INTO financial_expense_shares (expense_id, participant_id, share_amount, is_settled)
             VALUES ($1, $2, $3, $4)
             ON CONFLICT (expense_id, participant_id) DO UPDATE SET
               share_amount = EXCLUDED.share_amount,
               is_settled = EXCLUDED.is_settled`,
            [exp.id, share.participantId, share.shareAmount, Boolean(share.isSettled)],
          );
        }
      }
    });
  }

  async function saveSupportRelational(store) {
    return withTransaction(async (client) => {
      for (const t of store.tickets.values()) {
        await client.query(
          `INSERT INTO support_tickets (id, ticket_number, requester_user_id, category_id, subject, description, status, priority, created_at, updated_at)
           VALUES (
             $1,
             $2,
             $3,
             COALESCE(
               (SELECT id FROM support_categories WHERE slug = $4 LIMIT 1),
               (SELECT id FROM support_categories WHERE slug = 'other' LIMIT 1)
             ),
             $5,
             $6,
             $7,
             $8,
             $9,
             $10
           )
           ON CONFLICT (id) DO UPDATE SET
             status = EXCLUDED.status,
             priority = EXCLUDED.priority,
             updated_at = EXCLUDED.updated_at`,
          [
            t.id,
            t.ticketNumber ?? `PIK-${String(t.id).slice(0, 8)}`,
            t.userId ?? t.requesterUserId,
            t.categorySlug ?? "other",
            t.subject ?? "",
            t.description ?? "",
            t.status ?? "OPEN",
            t.priority ?? "NORMAL",
            t.createdAt ?? new Date().toISOString(),
            t.updatedAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveSocialRelational(store) {
    return withTransaction(async (client) => {
      for (const post of store.postsById.values()) {
        const audience = VALID_POST_AUDIENCES.has(post.audience) ? post.audience : "PUBLIC";
        await client.query(
          `INSERT INTO social_posts (id, author_id, audience, body_text, media_keys, created_at)
           VALUES ($1, $2, $3, $4, $5, $6)
           ON CONFLICT (id) DO UPDATE SET
             author_id = EXCLUDED.author_id,
             audience = EXCLUDED.audience,
             body_text = EXCLUDED.body_text,
             media_keys = EXCLUDED.media_keys`,
          [
            post.id,
            post.authorId,
            audience,
            post.body ?? post.bodyText ?? "",
            Array.isArray(post.mediaKeys) ? post.mediaKeys : [],
            post.createdAt ?? new Date().toISOString(),
          ],
        );
      }
      for (const story of (store.storiesById ?? new Map()).values()) {
        const audience = ["PUBLIC", "FRIENDS", "CLOSE_FRIENDS"].includes(story.audience) ? story.audience : "FRIENDS";
        const expiresAt = story.expiresAt ?? new Date(Number(story.expiresAtMs ?? Date.now() + 86400_000)).toISOString();
        await client.query(
          `INSERT INTO stories (id, author_id, audience, media_key, expires_at, created_at)
           VALUES ($1, $2, $3, $4, $5, $6)
           ON CONFLICT (id) DO UPDATE SET
             audience = EXCLUDED.audience,
             media_key = EXCLUDED.media_key,
             expires_at = EXCLUDED.expires_at`,
          [story.id, story.authorId, audience, story.mediaKey ?? "", expiresAt, story.createdAt ?? new Date().toISOString()],
        );
      }
    });
  }

  async function saveSafetyRelational(store) {
    return withTransaction(async (client) => {
      for (const [blockerId, blockedList] of store.blocksByUserId.entries()) {
        for (const blockedId of blockedList) {
          await client.query(
            `INSERT INTO user_blocks (blocker_id, blocked_id)
             VALUES ($1, $2)
             ON CONFLICT (blocker_id, blocked_id) DO NOTHING`,
            [blockerId, blockedId],
          );
        }
      }
      for (const c of store.casesById.values()) {
        if (!c.reportId) continue;
        const status = VALID_MOD_STATUSES.has(c.status) ? c.status : "OPEN";
        const decision = VALID_MOD_DECISIONS.has(c.decision) ? c.decision : null;
        await client.query(
          `INSERT INTO moderation_cases (id, report_id, assigned_moderator_id, decision, human_review_required, appeal_reason, status, updated_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
           ON CONFLICT (id) DO UPDATE SET
             assigned_moderator_id = EXCLUDED.assigned_moderator_id,
             decision = EXCLUDED.decision,
             appeal_reason = EXCLUDED.appeal_reason,
             status = EXCLUDED.status,
             updated_at = EXCLUDED.updated_at`,
          [
            c.id,
            c.reportId,
            c.decidedByStaffId ?? c.assignedModeratorId ?? null,
            decision,
            c.humanReviewRequired !== false,
            c.appealReason ?? null,
            status,
            c.updatedAt ?? c.createdAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveExperiencesRelational(store) {
    return withTransaction(async (client) => {
      for (const p of (store.proposalsById ?? new Map()).values()) {
        if (!p.connectionId) continue;
        await client.query(
          `INSERT INTO explore_proposals (id, proposer_id, connection_id, category, title, estimated_budget, currency, status, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
           ON CONFLICT (id) DO UPDATE SET
             status = EXCLUDED.status`,
          [
            p.id,
            p.creatorUserId,
            p.connectionId,
            mapExploreCategoryToDb(p.category),
            p.title ?? "",
            p.estimatedBudget ?? null,
            p.currency ?? "INR",
            mapExploreStatusToDb(p.status),
            p.createdAt ?? new Date().toISOString(),
          ],
        );
      }
      for (const g of (store.giftsById ?? new Map()).values()) {
        if (!g.connectionId) continue;
        await client.query(
          `INSERT INTO gift_records (id, connection_id, giver_id, receiver_id, title, estimated_amount, currency, occasion, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
           ON CONFLICT (id) DO UPDATE SET
             title = EXCLUDED.title,
             occasion = EXCLUDED.occasion`,
          [
            g.id,
            g.connectionId,
            g.giverUserId,
            g.recipientUserId,
            g.title ?? "",
            g.estimatedAmount ?? null,
            g.currency ?? "INR",
            g.occasion ?? null,
            g.createdAt ?? new Date().toISOString(),
          ],
        );
      }
      for (const s of (store.sessionsById ?? new Map()).values()) {
        await client.query(
          `INSERT INTO experience_sessions (id, experience_type, creator_user_id, partner_user_id, mutual_consent_confirmed, unlock_at, payload, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
           ON CONFLICT (id) DO UPDATE SET
             mutual_consent_confirmed = EXCLUDED.mutual_consent_confirmed,
             payload = EXCLUDED.payload`,
          [
            s.id,
            s.experienceType,
            s.creatorUserId,
            s.partnerUserId ?? null,
            Boolean(s.mutualConsentConfirmed),
            s.unlockAt ?? null,
            JSON.stringify(s.payload ?? {}),
            s.createdAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveFeaturesRelational(store) {
    return withTransaction(async (client) => {
      for (const p of (store.promisesById ?? new Map()).values()) {
        await client.query(
          `INSERT INTO promises (id, creator_id, connection_id, title, recurrence_rule, user_timezone, due_at_utc, completed, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
           ON CONFLICT (id) DO UPDATE SET
             completed = EXCLUDED.completed,
             recurrence_rule = EXCLUDED.recurrence_rule`,
          [
            p.id,
            p.creatorId,
            p.connectionId ?? null,
            p.title ?? "",
            p.recurrenceRule ?? "NONE",
            p.userTimezone ?? "Asia/Kolkata",
            p.dueAtUtc ?? null,
            Boolean(p.completed),
            p.createdAt ?? new Date().toISOString(),
          ],
        );
      }
      for (const [userId, habits] of (store.habitsByUserId ?? new Map()).entries()) {
        for (const h of habits ?? []) {
          await client.query(
            `INSERT INTO selfcare_habits (id, user_id, title, completed_count, created_at)
             VALUES ($1, $2, $3, $4, $5)
             ON CONFLICT (id) DO UPDATE SET
               completed_count = EXCLUDED.completed_count`,
            [h.id, userId, h.title ?? "", Number(h.completedCount ?? 1), h.createdAt ?? new Date().toISOString()],
          );
        }
      }
      for (const [userId, badges] of (store.achievementsByUserId ?? new Map()).entries()) {
        for (const b of badges ?? []) {
          await client.query(
            `INSERT INTO user_achievements (user_id, code, title, earned_at)
             VALUES ($1, $2, $3, $4)
             ON CONFLICT (user_id, code) DO NOTHING`,
            [userId, b.code, b.title ?? "", b.earnedAt ?? new Date().toISOString()],
          );
        }
      }
      for (const [userId, s] of (store.settingsByUserId ?? new Map()).entries()) {
        await client.query(
          `INSERT INTO user_settings (user_id, notification_mode, read_receipts_enabled, discoverable_in_friends, discoverable_in_dating, discoverable_in_casual, accessibility, updated_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
           ON CONFLICT (user_id) DO UPDATE SET
             notification_mode = EXCLUDED.notification_mode,
             read_receipts_enabled = EXCLUDED.read_receipts_enabled,
             discoverable_in_friends = EXCLUDED.discoverable_in_friends,
             discoverable_in_dating = EXCLUDED.discoverable_in_dating,
             discoverable_in_casual = EXCLUDED.discoverable_in_casual,
             accessibility = EXCLUDED.accessibility,
             updated_at = EXCLUDED.updated_at`,
          [
            userId,
            s.notificationMode ?? "INSTANT",
            Boolean(s.readReceiptsEnabled ?? true),
            Boolean(s.discoverableInFriends ?? true),
            Boolean(s.discoverableInDating ?? false),
            Boolean(s.discoverableInCasual ?? false),
            JSON.stringify(s.accessibility ?? {}),
            s.updatedAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveMediaRelational(store) {
    return withTransaction(async (client) => {
      for (const obj of (store.objectsById ?? new Map()).values()) {
        await client.query(
          `INSERT INTO media_objects (id, owner_user_id, purpose, mime_type, size_bytes, object_key, visibility, allowed_viewer_ids, status, malware_scan_status, csam_scan_status, created_at_ms, updated_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10, $11, $12, $13)
           ON CONFLICT (id) DO UPDATE SET
             status = EXCLUDED.status,
             size_bytes = EXCLUDED.size_bytes,
             visibility = EXCLUDED.visibility,
             malware_scan_status = EXCLUDED.malware_scan_status,
             csam_scan_status = EXCLUDED.csam_scan_status,
             updated_at = EXCLUDED.updated_at`,
          [
            obj.id,
            obj.ownerUserId,
            obj.purpose,
            obj.mimeType,
            Number(obj.sizeBytes),
            obj.objectKey,
            obj.visibility === "PUBLIC" ? "PUBLIC" : "PRIVATE",
            Array.isArray(obj.allowedViewerIds) ? obj.allowedViewerIds : [],
            obj.status ?? "PENDING_UPLOAD",
            obj.malwareScanStatus ?? "NOT_CONFIGURED",
            obj.csamScanStatus ?? "NOT_CONFIGURED",
            Number(obj.createdAtMs ?? Date.now()),
            new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function savePlatformRelational(store) {
    return withTransaction(async (client) => {
      for (const [userId, devices] of (store.devicesByUserId ?? new Map()).entries()) {
        for (const d of devices ?? []) {
          await client.query(
            `INSERT INTO push_devices (device_token, user_id, platform, active, updated_at)
             VALUES ($1, $2, $3, $4, $5)
             ON CONFLICT (device_token) DO UPDATE SET
               user_id = EXCLUDED.user_id,
               active = EXCLUDED.active,
               updated_at = EXCLUDED.updated_at`,
            [d.deviceToken, userId, d.platform ?? "ANDROID", Boolean(d.active ?? true), d.updatedAt ?? new Date().toISOString()],
          );
        }
      }
      for (const [userId, loc] of (store.locationByUserId ?? new Map()).entries()) {
        await client.query(
          `INSERT INTO user_locations (user_id, coarse_lat, coarse_lon, accuracy_km, updated_at)
           VALUES ($1, $2, $3, $4, $5)
           ON CONFLICT (user_id) DO UPDATE SET
             coarse_lat = EXCLUDED.coarse_lat,
             coarse_lon = EXCLUDED.coarse_lon,
             accuracy_km = EXCLUDED.accuracy_km,
             updated_at = EXCLUDED.updated_at`,
          [userId, Number(loc.coarseLat), Number(loc.coarseLon), Math.max(1, Number(loc.accuracyKm ?? 5)), loc.updatedAt ?? new Date().toISOString()],
        );
      }
      for (const [userId, sub] of (store.subscriptionsByUserId ?? new Map()).entries()) {
        await client.query(
          `INSERT INTO user_entitlements (user_id, tier, expires_at, updated_at)
           VALUES ($1, $2, $3, $4)
           ON CONFLICT (user_id) DO UPDATE SET
             tier = EXCLUDED.tier,
             expires_at = EXCLUDED.expires_at,
             updated_at = EXCLUDED.updated_at`,
          [
            userId,
            sub.status === "ACTIVE" ? sub.planId ?? "PIK_PLUS" : "FREE",
            sub.expiresAtMs ? new Date(Number(sub.expiresAtMs)).toISOString() : null,
            sub.updatedAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveAdminRelational(store) {
    return withTransaction(async (client) => {
      for (const entry of store.chainedAuditLogs ?? []) {
        await client.query(
          `INSERT INTO admin_chained_audit_logs (id, prev_hash, entry_hash, staff_id, action, target_id, metadata, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
           ON CONFLICT (id) DO NOTHING`,
          [
            entry.id,
            entry.prevHash,
            entry.entryHash,
            String(entry.staffId),
            entry.action,
            String(entry.targetId),
            JSON.stringify(entry.metadata ?? {}),
            entry.createdAt ?? new Date().toISOString(),
          ],
        );
      }
    });
  }

  async function saveDsarRelational(store) {
    return withTransaction(async (client) => {
      for (const r of (store.requestsById ?? new Map()).values()) {
        await client.query(
          `INSERT INTO dsar_requests (id, user_id, request_type, idempotency_key, status, steps_completed, partial_failures, created_at, completed_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
           ON CONFLICT (id) DO UPDATE SET
             status = EXCLUDED.status,
             steps_completed = EXCLUDED.steps_completed,
             partial_failures = EXCLUDED.partial_failures,
             completed_at = EXCLUDED.completed_at`,
          [
            r.id,
            r.userId,
            r.type ?? "DELETION",
            r.idempotencyKey ?? null,
            r.status ?? "COMPLETED",
            Array.isArray(r.stepsCompleted) ? r.stepsCompleted : [],
            JSON.stringify(r.partialFailures ?? []),
            r.createdAt ?? new Date().toISOString(),
            r.completedAt ?? null,
          ],
        );
      }
    });
  }

  async function hydrateRelationalDomains() {
    if (!(await tableExists("users"))) {
      return {
        relationalTablesPresent: false,
        usersCount: 0,
        sessionsCount: 0,
        profilesCount: 0,
        conversationsCount: 0,
        messagesCount: 0,
        expensesCount: 0,
        ticketsCount: 0,
        rows: {},
      };
    }

    const usersRows = (await sqlClient.query(`SELECT id, email_hash, password_hash, age_eligible_18_plus, account_status, created_at, deleted_at FROM users`)).rows ?? [];
    const sessionsRows = (await sqlClient.query(`SELECT id, user_id, device_id, device_label, refresh_token_hash, token_family_id, is_revoked, expires_at, created_at FROM user_sessions`)).rows ?? [];
    const profilesRows = (await sqlClient.query(`SELECT user_id, username, display_name, bio, city, profession, interests, friends_mode_enabled, dating_mode_enabled, casual_mode_enabled, updated_at FROM user_profiles`)).rows ?? [];
    const convRows = (await sqlClient.query(`SELECT id, created_at FROM conversations`)).rows ?? [];
    const convMemberRows = (await sqlClient.query(`SELECT conversation_id, user_id FROM conversation_members`)).rows ?? [];
    const msgRows = (await sqlClient.query(`SELECT id, conversation_id, sender_id, client_idempotency_key, sequence_number, ciphertext_b64, delivery_state, created_at FROM encrypted_messages ORDER BY sequence_number ASC`)).rows ?? [];
    const expRows = (await sqlClient.query(`SELECT id, connection_id, payer_id, total_amount, currency, category, mutual_agreement_confirmed, idempotency_key, created_at FROM financial_expenses`)).rows ?? [];
    const shareRows = (await sqlClient.query(`SELECT expense_id, participant_id, share_amount, is_settled FROM financial_expense_shares`)).rows ?? [];
    const ticketRows = (await sqlClient.query(`SELECT id, ticket_number, requester_user_id, subject, description, status, priority, created_at, updated_at FROM support_tickets`)).rows ?? [];

    // Optional normalized runtime tables (0002–0012)
    const matchRows = (await tableExists("mutual_matches"))
      ? (await sqlClient.query(`SELECT id, user_a, user_b, mode, status, matched_at FROM mutual_matches`)).rows ?? []
      : [];
    const socialPostRows = (await tableExists("social_posts"))
      ? (await sqlClient.query(`SELECT id, author_id, audience, body_text, media_keys, created_at FROM social_posts`)).rows ?? []
      : [];
    const blockRows = (await tableExists("user_blocks"))
      ? (await sqlClient.query(`SELECT blocker_id, blocked_id FROM user_blocks`)).rows ?? []
      : [];
    const mediaRows = (await tableExists("media_objects"))
      ? (await sqlClient.query(`SELECT id, owner_user_id, purpose, mime_type, size_bytes, object_key, visibility, allowed_viewer_ids, status, malware_scan_status, csam_scan_status, created_at_ms FROM media_objects`)).rows ?? []
      : [];
    const promiseRows = (await tableExists("promises"))
      ? (await sqlClient.query(`SELECT id, creator_id, connection_id, title, recurrence_rule, user_timezone, completed, created_at FROM promises`)).rows ?? []
      : [];
    const habitRows = (await tableExists("selfcare_habits"))
      ? (await sqlClient.query(`SELECT id, user_id, title, completed_count, created_at FROM selfcare_habits`)).rows ?? []
      : [];
    const achievementRows = (await tableExists("user_achievements"))
      ? (await sqlClient.query(`SELECT user_id, code, title, earned_at FROM user_achievements`)).rows ?? []
      : [];
    const settingsRows = (await tableExists("user_settings"))
      ? (await sqlClient.query(`SELECT user_id, notification_mode, read_receipts_enabled, discoverable_in_friends, discoverable_in_dating, discoverable_in_casual, accessibility, updated_at FROM user_settings`)).rows ?? []
      : [];
    const deviceRows = (await tableExists("push_devices"))
      ? (await sqlClient.query(`SELECT device_token, user_id, platform, active, updated_at FROM push_devices`)).rows ?? []
      : [];
    const locationRows = (await tableExists("user_locations"))
      ? (await sqlClient.query(`SELECT user_id, coarse_lat, coarse_lon, accuracy_km, updated_at FROM user_locations`)).rows ?? []
      : [];
    const dsarRows = (await tableExists("dsar_requests"))
      ? (await sqlClient.query(`SELECT id, user_id, request_type, idempotency_key, status, steps_completed, partial_failures, created_at, completed_at FROM dsar_requests`)).rows ?? []
      : [];
    const adminAuditRows = (await tableExists("admin_chained_audit_logs"))
      ? (await sqlClient.query(`SELECT id, prev_hash, entry_hash, staff_id, action, target_id, metadata, created_at FROM admin_chained_audit_logs ORDER BY created_at ASC`)).rows ?? []
      : [];
    const expSessionRows = (await tableExists("experience_sessions"))
      ? (await sqlClient.query(`SELECT id, experience_type, creator_user_id, partner_user_id, mutual_consent_confirmed, payload, created_at FROM experience_sessions`)).rows ?? []
      : [];

    const usersById = usersRows.map((u) => [
      u.id,
      {
        id: u.id,
        userId: u.id,
        email: u.email_hash,
        passwordHash: u.password_hash ?? null,
        verificationStatus: u.age_eligible_18_plus ? "VERIFIED" : "PENDING",
        ageEligible18Plus: Boolean(u.age_eligible_18_plus),
        accountStatus: u.account_status ?? "ACTIVE",
        createdAt: u.created_at,
        deletionRequestedAt: u.deleted_at ?? null,
      },
    ]);
    const userIdByEmail = usersRows.filter((u) => u.email_hash).map((u) => [u.email_hash, u.id]);
    const sessionsById = sessionsRows.map((s) => [
      s.id,
      {
        id: s.id,
        sessionId: s.id,
        userId: s.user_id,
        deviceId: s.device_id,
        deviceLabel: s.device_label,
        refreshHash: s.refresh_token_hash,
        refreshTokenHash: s.refresh_token_hash,
        familyId: s.token_family_id,
        revokedAt: s.is_revoked ? new Date().toISOString() : null,
        expiresAt: s.expires_at,
        createdAt: s.created_at,
      },
    ]);
    const sessionIdByRefreshHash = sessionsRows.filter((s) => s.refresh_token_hash).map((s) => [s.refresh_token_hash, s.id]);

    const profilesByUserId = profilesRows.map((p) => [
      p.user_id,
      {
        userId: p.user_id,
        username: p.username,
        displayName: p.display_name,
        bio: p.bio ?? "",
        city: p.city ?? "",
        profession: p.profession ?? null,
        interests: p.interests ?? [],
        modes: {
          FRIENDS: Boolean(p.friends_mode_enabled),
          DATING: Boolean(p.dating_mode_enabled),
          CASUAL: Boolean(p.casual_mode_enabled),
        },
        updatedAt: p.updated_at,
      },
    ]);

    const membersByConv = new Map();
    for (const cm of convMemberRows) {
      const list = membersByConv.get(cm.conversation_id) ?? [];
      list.push(cm.user_id);
      membersByConv.set(cm.conversation_id, list);
    }
    const conversationsById = convRows.map((c) => [
      c.id,
      { id: c.id, members: membersByConv.get(c.id) ?? [], createdAt: c.created_at, updatedAt: c.created_at },
    ]);
    const messages = msgRows.map((m) => ({
      id: m.id,
      conversationId: m.conversation_id,
      senderId: m.sender_id,
      clientIdempotencyKey: m.client_idempotency_key,
      sequenceNumber: Number(m.sequence_number),
      ciphertextB64: m.ciphertext_b64,
      deliveryState: m.delivery_state ?? "SENT",
      createdAt: m.created_at,
    }));
    const seqByConvMap = new Map();
    for (const m of messages) {
      seqByConvMap.set(m.conversationId, Math.max(seqByConvMap.get(m.conversationId) ?? 0, m.sequenceNumber));
    }

    const sharesByExp = new Map();
    for (const sh of shareRows) {
      const list = sharesByExp.get(sh.expense_id) ?? [];
      list.push({ participantId: sh.participant_id, shareAmount: String(sh.share_amount), isSettled: Boolean(sh.is_settled) });
      sharesByExp.set(sh.expense_id, list);
    }
    const expensesById = expRows.map((e) => [
      e.id,
      {
        id: e.id,
        connectionId: e.connection_id,
        payerId: e.payer_id,
        totalAmount: String(e.total_amount),
        currency: e.currency ?? "INR",
        category: e.category ?? "SHARED",
        mutualAgreementConfirmed: Boolean(e.mutual_agreement_confirmed),
        idempotencyKey: e.idempotency_key,
        shares: sharesByExp.get(e.id) ?? [],
        createdAt: e.created_at,
      },
    ]);

    const tickets = ticketRows.map((t) => [
      t.id,
      {
        id: t.id,
        ticketNumber: t.ticket_number,
        userId: t.requester_user_id,
        subject: t.subject,
        description: t.description ?? "",
        status: t.status,
        priority: t.priority,
        createdAt: t.created_at,
        updatedAt: t.updated_at,
      },
    ]);

    const connectionsById = matchRows.map((m) => [
      m.id,
      { id: m.id, userA: m.user_a, userB: m.user_b, mode: m.mode, status: m.status, createdAt: m.matched_at },
    ]);

    const postsById = socialPostRows.map((p) => [
      p.id,
      { id: p.id, authorId: p.author_id, audience: p.audience, body: p.body_text, mediaKeys: p.media_keys ?? [], createdAt: p.created_at },
    ]);

    const blocksMap = new Map();
    for (const b of blockRows) {
      const list = blocksMap.get(b.blocker_id) ?? [];
      list.push(b.blocked_id);
      blocksMap.set(b.blocker_id, list);
    }

    const objectsById = mediaRows.map((o) => [
      o.id,
      {
        id: o.id,
        ownerUserId: o.owner_user_id,
        purpose: o.purpose,
        mimeType: o.mime_type,
        sizeBytes: Number(o.size_bytes),
        objectKey: o.object_key,
        visibility: o.visibility,
        allowedViewerIds: o.allowed_viewer_ids ?? [],
        status: o.status,
        malwareScanStatus: o.malware_scan_status,
        csamScanStatus: o.csam_scan_status,
        createdAtMs: Number(o.created_at_ms),
      },
    ]);

    const promisesById = promiseRows.map((p) => [
      p.id,
      {
        id: p.id,
        creatorId: p.creator_id,
        connectionId: p.connection_id,
        title: p.title,
        recurrenceRule: p.recurrence_rule,
        userTimezone: p.user_timezone,
        completed: Boolean(p.completed),
        status: p.completed ? "COMPLETED" : "ACTIVE",
        createdAt: p.created_at,
      },
    ]);

    const habitsMap = new Map();
    for (const h of habitRows) {
      const list = habitsMap.get(h.user_id) ?? [];
      list.push({ id: h.id, title: h.title, completedCount: Number(h.completed_count), createdAt: h.created_at });
      habitsMap.set(h.user_id, list);
    }

    const achievementsMap = new Map();
    for (const a of achievementRows) {
      const list = achievementsMap.get(a.user_id) ?? [];
      list.push({ code: a.code, title: a.title, earnedAt: a.earned_at });
      achievementsMap.set(a.user_id, list);
    }

    const settingsByUserId = settingsRows.map((s) => [
      s.user_id,
      {
        userId: s.user_id,
        notificationMode: s.notification_mode,
        readReceiptsEnabled: Boolean(s.read_receipts_enabled),
        discoverableInFriends: Boolean(s.discoverable_in_friends),
        discoverableInDating: Boolean(s.discoverable_in_dating),
        discoverableInCasual: Boolean(s.discoverable_in_casual),
        accessibility: typeof s.accessibility === "string" ? JSON.parse(s.accessibility) : s.accessibility ?? {},
        updatedAt: s.updated_at,
      },
    ]);

    const devicesMap = new Map();
    for (const d of deviceRows) {
      const list = devicesMap.get(d.user_id) ?? [];
      list.push({ deviceToken: d.device_token, platform: d.platform, active: Boolean(d.active), updatedAt: d.updated_at });
      devicesMap.set(d.user_id, list);
    }

    const locationByUserId = locationRows.map((l) => [
      l.user_id,
      { userId: l.user_id, coarseLat: Number(l.coarse_lat), coarseLon: Number(l.coarse_lon), accuracyKm: Number(l.accuracy_km), updatedAt: l.updated_at },
    ]);

    const dsarById = dsarRows.map((r) => [
      r.id,
      {
        id: r.id,
        userId: r.user_id,
        type: r.request_type,
        idempotencyKey: r.idempotency_key,
        status: r.status,
        stepsCompleted: r.steps_completed ?? [],
        partialFailures: typeof r.partial_failures === "string" ? JSON.parse(r.partial_failures) : r.partial_failures ?? [],
        createdAt: r.created_at,
        completedAt: r.completed_at,
      },
    ]);

    const chainedAuditLogs = adminAuditRows.map((a) => ({
      id: a.id,
      prevHash: a.prev_hash,
      entryHash: a.entry_hash,
      staffId: a.staff_id,
      action: a.action,
      targetId: a.target_id,
      metadata: typeof a.metadata === "string" ? JSON.parse(a.metadata) : a.metadata ?? {},
      createdAt: a.created_at,
    }));

    const expSessionsById = expSessionRows.map((s) => [
      s.id,
      {
        id: s.id,
        experienceType: s.experience_type,
        creatorUserId: s.creator_user_id,
        partnerUserId: s.partner_user_id,
        mutualConsentConfirmed: Boolean(s.mutual_consent_confirmed),
        payload: typeof s.payload === "string" ? JSON.parse(s.payload) : s.payload ?? {},
        createdAt: s.created_at,
      },
    ]);

    const hydratedSnapshots = {
      ...(usersRows.length > 0 || sessionsRows.length > 0
        ? { auth: { usersById, userIdByEmail, sessionsById, sessionIdByRefreshHash } }
        : {}),
      ...(profilesRows.length > 0 ? { profile: { profilesByUserId } } : {}),
      ...(matchRows.length > 0 ? { matching: { connectionsById } } : {}),
      ...(convRows.length > 0 || msgRows.length > 0
        ? { chat: { conversationsById, messages, seqByConv: Array.from(seqByConvMap.entries()) } }
        : {}),
      ...(socialPostRows.length > 0 ? { social: { postsById } } : {}),
      ...(blockRows.length > 0 ? { safety: { blocksByUserId: Array.from(blocksMap.entries()) } } : {}),
      ...(expRows.length > 0 ? { finance: { expensesById } } : {}),
      ...(ticketRows.length > 0 ? { support: { tickets } } : {}),
      ...(mediaRows.length > 0 ? { media: { objectsById } } : {}),
      ...(expSessionRows.length > 0 ? { experiences: { sessionsById: expSessionsById } } : {}),
      ...(promiseRows.length > 0 || habitRows.length > 0 || achievementRows.length > 0 || settingsRows.length > 0
        ? {
            features: {
              promisesById,
              habitsByUserId: Array.from(habitsMap.entries()),
              achievementsByUserId: Array.from(achievementsMap.entries()),
              settingsByUserId,
            },
          }
        : {}),
      ...(deviceRows.length > 0 || locationRows.length > 0
        ? {
            platform: {
              devicesByUserId: Array.from(devicesMap.entries()),
              locationByUserId,
            },
          }
        : {}),
      ...(dsarRows.length > 0 ? { dsar: { requestsById: dsarById } } : {}),
      ...(adminAuditRows.length > 0 ? { admin: { chainedAuditLogs } } : {}),
    };

    return {
      relationalTablesPresent: true,
      usersCount: usersRows.length,
      sessionsCount: sessionsRows.length,
      profilesCount: profilesRows.length,
      matchesCount: matchRows.length,
      conversationsCount: convRows.length,
      messagesCount: msgRows.length,
      postsCount: socialPostRows.length,
      expensesCount: expRows.length,
      ticketsCount: ticketRows.length,
      mediaCount: mediaRows.length,
      promisesCount: promiseRows.length,
      dsarCount: dsarRows.length,
      hydratedSnapshots,
      rows: {
        users: usersRows,
        sessions: sessionsRows,
        profiles: profilesRows,
        matches: matchRows,
        conversations: convRows,
        conversationMembers: convMemberRows,
        messages: msgRows,
        socialPosts: socialPostRows,
        expenses: expRows,
        expenseShares: shareRows,
        tickets: ticketRows,
        media: mediaRows,
        promises: promiseRows,
        dsar: dsarRows,
        adminAuditLogs: adminAuditRows,
      },
    };
  }

  return {
    saveAuthRelational,
    saveProfileRelational,
    saveMatchingRelational,
    saveChatRelational,
    saveFinanceRelational,
    saveSupportRelational,
    saveSocialRelational,
    saveSafetyRelational,
    saveExperiencesRelational,
    saveFeaturesRelational,
    saveMediaRelational,
    savePlatformRelational,
    saveAdminRelational,
    saveDsarRelational,
    hydrateRelationalDomains,
  };
}
