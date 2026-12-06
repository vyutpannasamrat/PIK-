/**
 * Domain-Specific Relational PostgreSQL Repositories (0001–0010 schema).
 * Persists and hydrates normalized relational tables inside SQL transactions
 * instead of relying solely on generic JSON snapshots.
 */
export function createRelationalPgRepositories(sqlClient, withTransaction) {
  async function saveAuthRelational(store) {
    return withTransaction(async (client) => {
      for (const user of store.usersById.values()) {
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
            user.userId,
            user.email,
            user.passwordHash ?? null,
            Boolean(user.ageEligible18Plus),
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
        await client.query(
          `INSERT INTO user_sessions (id, user_id, device_id, device_label, refresh_token_hash, token_family_id, is_revoked, last_active_at, expires_at, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10)
           ON CONFLICT (id) DO UPDATE SET
             refresh_token_hash = EXCLUDED.refresh_token_hash,
             is_revoked = EXCLUDED.is_revoked,
             last_active_at = EXCLUDED.last_active_at`,
          [
            s.sessionId,
            s.userId,
            s.deviceId ?? "android-device",
            s.deviceLabel ?? "Pik Android",
            s.refreshTokenHash ?? "",
            s.familyId ?? s.sessionId,
            Boolean(s.revokedAt),
            s.lastActiveAt ?? s.createdAt ?? new Date().toISOString(),
            s.expiresAt ?? new Date(Date.now() + 86400_000).toISOString(),
            s.createdAt ?? new Date().toISOString(),
          ],
        );
      }

      for (const [userId, consents] of store.consentsByUserId.entries()) {
        for (const c of consents) {
          await client.query(
            `INSERT INTO consent_records (user_id, consent_scope, granted, policy_version, updated_at)
             VALUES ($1, $2, $3, $4, $5)
             ON CONFLICT (user_id, consent_scope) DO UPDATE SET
               granted = EXCLUDED.granted,
               policy_version = EXCLUDED.policy_version,
               updated_at = EXCLUDED.updated_at`,
            [userId, c.scope, Boolean(c.granted), c.policyVersion ?? "1.0", c.recordedAt ?? new Date().toISOString()],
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
          `INSERT INTO support_tickets (id, user_id, category_slug, subject, status, priority, created_at, updated_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8)
           ON CONFLICT (id) DO UPDATE SET
             status = EXCLUDED.status,
             updated_at = EXCLUDED.updated_at`,
          [
            t.id,
            t.userId,
            t.categorySlug ?? "general",
            t.subject ?? "",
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
        await client.query(
          `INSERT INTO social_posts (id, author_id, mode_context, body, audience, created_at)
           VALUES ($1, $2, $3, $4, $5, $6)
           ON CONFLICT (id) DO UPDATE SET
             author_id = EXCLUDED.author_id,
             body = EXCLUDED.body`,
          [post.id, post.authorId, post.mode ?? "FRIENDS", post.body ?? "", post.audience ?? "PUBLIC", post.createdAt ?? new Date().toISOString()],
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
        await client.query(
          `INSERT INTO moderation_cases (id, target_user_id, category, status, decision, decided_by_staff_id, created_at)
           VALUES ($1, $2, $3, $4, $5, $6, $7)
           ON CONFLICT (id) DO UPDATE SET
             status = EXCLUDED.status,
             decision = EXCLUDED.decision,
             decided_by_staff_id = EXCLUDED.decided_by_staff_id`,
          [c.id, c.targetUserId, c.category ?? "SAFETY", c.status ?? "OPEN", c.decision ?? null, c.decidedByStaffId ?? null, c.createdAt ?? new Date().toISOString()],
        );
      }
    });
  }

  async function hydrateRelationalDomains() {
    const check = await sqlClient.query(`SELECT to_regclass('public.users') AS tbl`);
    if (!check.rows?.[0]?.tbl) {
      return { relationalTablesPresent: false, usersCount: 0, sessionsCount: 0, profilesCount: 0, conversationsCount: 0, messagesCount: 0, expensesCount: 0, ticketsCount: 0, rows: {} };
    }
    const usersRes = await sqlClient.query(`SELECT id, email_hash, password_hash, age_eligible_18_plus, account_status, created_at, deleted_at FROM users`);
    const sessionsRes = await sqlClient.query(`SELECT id, user_id, device_id, device_label, refresh_token_hash, token_family_id, is_revoked, expires_at, created_at FROM user_sessions`);
    const profilesRes = await sqlClient.query(`SELECT user_id, username, display_name, bio, city, profession, interests, friends_mode_enabled, dating_mode_enabled, casual_mode_enabled, updated_at FROM user_profiles`);
    const convRes = await sqlClient.query(`SELECT id, created_at FROM conversations`);
    const convMembersRes = await sqlClient.query(`SELECT conversation_id, user_id FROM conversation_members`);
    const msgRes = await sqlClient.query(`SELECT id, conversation_id, sender_id, client_idempotency_key, sequence_number, ciphertext_b64, delivery_state, created_at FROM encrypted_messages ORDER BY sequence_number ASC`);
    const expRes = await sqlClient.query(`SELECT id, connection_id, payer_id, total_amount, currency, category, mutual_agreement_confirmed, idempotency_key, created_at FROM financial_expenses`);
    const shareRes = await sqlClient.query(`SELECT expense_id, participant_id, share_amount, is_settled FROM financial_expense_shares`);
    const ticketsRes = await sqlClient.query(`SELECT id, user_id, category_slug, subject, status, priority, created_at, updated_at FROM support_tickets`);

    return {
      usersCount: usersRes.rows?.length ?? 0,
      sessionsCount: sessionsRes.rows?.length ?? 0,
      profilesCount: profilesRes.rows?.length ?? 0,
      conversationsCount: convRes.rows?.length ?? 0,
      messagesCount: msgRes.rows?.length ?? 0,
      expensesCount: expRes.rows?.length ?? 0,
      ticketsCount: ticketsRes.rows?.length ?? 0,
      rows: {
        users: usersRes.rows ?? [],
        sessions: sessionsRes.rows ?? [],
        profiles: profilesRes.rows ?? [],
        conversations: convRes.rows ?? [],
        conversationMembers: convMembersRes.rows ?? [],
        messages: msgRes.rows ?? [],
        expenses: expRes.rows ?? [],
        expenseShares: shareRes.rows ?? [],
        tickets: ticketsRes.rows ?? [],
      },
    };
  }

  return {
    saveAuthRelational,
    saveProfileRelational,
    saveChatRelational,
    saveFinanceRelational,
    saveSupportRelational,
    saveSocialRelational,
    saveSafetyRelational,
    hydrateRelationalDomains,
  };
}
