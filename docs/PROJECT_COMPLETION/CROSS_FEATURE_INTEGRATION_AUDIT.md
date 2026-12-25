# PIK — Cross-Feature Integration Audit

- **Audit Date**: 2026-12-23
- **Verification Test**: [cross_feature_integration.test.mjs](../../backend/api/test/cross_feature_integration.test.mjs) (`npm test` → **PASS**, `1880.9 ms`)

---

## 1. Cross-Feature Defects Found & Fixed

| # | Defect Found | Impact | Fix Applied | Verification |
|---|---|---|---|---|
| 1 | `matching.mjs` did not check `safety.isBlockedBetween` in `handleSendRequest` | Blocked user could still send match/connection requests to blocker | Added `isBlockedBetween` option to `createMatchingService`, wired `safety.isBlockedBetween` in `server.mjs`, returns `403` | `cross_feature_integration.test.mjs` (`matchBlocked.status === 403`) |
| 2 | `profile.mjs` maintained siloed block/report maps disconnected from `safetyStore` | Blocks/reports submitted via `/api/v1/profiles/block` or `/api/v1/profiles/report` did not affect Chat, Social, Search, Matching, or Moderation Queue | Added `recordBlock` & `recordReport` on `createSafetyService` (`moderation.mjs`) and `isBlockedBetween`/`onBlockUser`/`onReportProfile` hooks on `createProfileService` (`profile.mjs`), wired in `server.mjs` | `cross_feature_integration.test.mjs` (profile block hides Bob in Discover, Connect, Chat, Social, Search, Notifications; profile report appears in `/api/v1/admin/moderation/cases`) |
| 3 | `POST /api/v1/discovery` trusted client-supplied `blockedUserIds`, `accountStatus`, and `consents` | Client could spoof `consents: { DISCOVERY_DATING: true }` after withdrawing consent, or omit blocked user IDs | Enriched request server-side in `server.mjs:322-346` by merging bidirectional `safetyStore.blocksByUserId`, overriding `accountStatus` from `authStore.usersById`, and overriding `consents` from server-recorded `authStore.consentsByUserId` | `cross_feature_integration.test.mjs` (`spoofedDating.status === 403`, `CONSENT_REQUIRED`; `disc` excludes Bob even when client omits `blockedUserIds`) |
| 4 | `platform_services.mjs` ignored blocks and user `notificationMode` (`OFF`) | Blocked users could trigger push dispatches and users with notifications disabled still got dispatches | Added `isBlockedBetween` and `getNotificationMode` hooks (`featuresStore.settingsByUserId.get(uid)?.notificationMode`) in `server.mjs:138-143` → returns `dispatched: false` with `suppressedReason: "USER_BLOCKED"` or `"NOTIFICATIONS_OFF"` | `cross_feature_integration.test.mjs` (`USER_BLOCKED`, `NOTIFICATIONS_OFF`) |
| 5 | `dsar.mjs` deletion cascade left matching requests, active matches, and pending rank proposals intact | Deleted user remained visible as an active match or inside pending connection proposals | Added `matchingStore` & `connectionStore` cascade + `saveMatchingSnapshot`/`saveConnectionSnapshot` persistence inside `dsar.mjs` and `server.mjs:197-222`; revokes sessions, archives active matches, cancels pending requests, clears rank proposals | `cross_feature_integration.test.mjs` (`MATCHING_AND_CONNECTIONS_ARCHIVED`, `RANK_PROPOSALS_CLEARED`, post-delete `401`, Carol sees `0` matches both before and after server restart) |
| 6 | `MainActivity.kt` invoked `SettingsScreen()` without `onRequestAccountDeletion` handler | Tapping account deletion in Settings executed default empty `{}` lambda | Wired `SettingsScreen(onRequestAccountDeletion = { mainViewModel.openYouSubScreen(YouSubScreen.CONSENT_CENTRE) })` in [MainActivity.kt](../../app/src/main/kotlin/com/pik/app/MainActivity.kt#L268-L270) | Verified (`task-6464`: `93/93` unit tests, `:app:lintDebug` `0` errors, release APK/AAB PASS) |

---

## 2. Additional System Wiring Fixes Completed Earlier in Integration Pass

| Component | Defect | Fix | Verification |
|---|---|---|---|
| `server.mjs` rate limiting | `RedisRestRateLimiter` never wired; `withZeroTrustGuard` did not `await` async `allow()` | Added `await` in `middleware.mjs`, auto-wired `RedisRestRateLimiter` when `REDIS_REST_URL` & `REDIS_REST_TOKEN` exist | `http.test.mjs` (`withZeroTrustGuard awaits async RedisRestRateLimiter`) |
| `server.mjs` `POST /api/v1/promises` | Routed to stateless `promises.mjs` | Re-routed to persistent `features.handleCreatePersistentPromise` | `http.test.mjs` + `cross_feature_integration.test.mjs` (`Idempotency-Key` replay header) |
| `db.mjs` / `connection.mjs` / `realtime.mjs` | `preKeyBundlesByUserId`, `connection` proposals, and `realtime` events lost on restart | Persisted all three snapshots + added 1,000-event ring buffer cap on `realtime.mjs` | `chat_safety.test.mjs`, `security_idor_hardening.test.mjs`, `cross_feature_integration.test.mjs` |
| `media.mjs` | Signed URL query format mismatched `GET /api/v1/media/blob`; non-atomic quota check; unscoped orphan cleanup | Fixed `?mediaId=...&uid=...&exp=...&sig=...`; added atomic `pendingReservedBytesByUser` reservation before `ensureBucketExists()`; owner/staff check on cleanup | `security_idor_hardening.test.mjs`, `minio_media_turn.test.mjs` |
| `finance.mjs` | `handleListExpenses` and `handleConfirmSettlement` lacked participant IDOR guards | Added `403 FORBIDDEN` participant checks | `security_idor_hardening.test.mjs` |
| `DefaultChatRepository.kt` | Peer prekey bundle lookup could pick caller's own key; missing edit/react/reply/pagination | Excluded caller via `UserSessionDao`; wired E2EE edit, server react, `replyToMessageId`, `beforeSeq`/`limit`/`hasMore` | `DefaultE2eeCipherTest.kt`, `ChatViewModelTest.kt` (final run `task-6205`) |
| `HomeFeedScreen.kt` / `ExploreScreen.kt` / `VerificationScreen.kt` | Sample posts, missing `Retry`/auto-load, unmounted `MOD-0008` & `F-29` | Removed sample defaults, wired Edit/Delete/Save/Story Dialog, auto-load + `computeOverlap()`, live `EligibilityRepository` check | Unit tests + `task-6205` |

---

## 3. Verified Cross-Feature Matrix

| Source Action | Affected Pillars Verified | Mechanism | Status |
|---|---|---|---|
| Withdraw `DISCOVERY_DATING` consent | Discover (Dating) | `server.mjs` overrides client `consents` with `authStore.consentsByUserId` | PASS (`cross_feature_integration.test.mjs`) |
| Block user (via Profile or Safety) | Discover, Connect, Chat, Social Feed, Search, Notifications | `profile.mjs` → `safety.recordBlock` → `isBlockedBetween` / `blocksByUserId` | PASS (`cross_feature_integration.test.mjs`) |
| Report user (via Profile or Safety) | Human Moderation Queue (`/api/v1/admin/moderation/cases`) | `profile.mjs` → `safety.recordReport` → `safetyStore.cases` | PASS (`cross_feature_integration.test.mjs`) |
| Set `notificationMode = OFF` | Notification dispatch | `featuresStore.settingsByUserId` checked inside `platform_services.mjs` | PASS (`cross_feature_integration.test.mjs`) |
| DSAR Account Deletion | Auth sessions, Profiles, Social, Matching, Connections, Rank Proposals, Restart persistence | `dsar.mjs` multi-store cascade + `onPersistAll` | PASS (`cross_feature_integration.test.mjs`) |
| Unconfigured Media Storage | Media Upload | Fails closed with `503` (never writes orphan `READY` metadata or temp files) | PASS (`cross_feature_integration.test.mjs`, `minio_media_turn.test.mjs`) |
| Duplicate `POST` w/ `Idempotency-Key` | Promises / Mutations | `withZeroTrustGuard` caches and replays response with `x-idempotency-replayed: true` | PASS (`cross_feature_integration.test.mjs`, `http.test.mjs`) |
