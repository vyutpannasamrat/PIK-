import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

const SUBSCRIPTION_CATALOG = Object.freeze([
  { id: "FREE", name: "Pik Free", priceInr: "0.00", playProductId: null },
  { id: "PIK_PLUS", name: "Pik Plus", priceInr: "299.00", playProductId: "pik_plus_monthly_inr" },
]);

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createPlatformStore(initial = {}) {
  return {
    devicesByUserId: toMap(initial.devicesByUserId),
    dispatchedNotificationIds: new Set(initial.dispatchedNotificationIds ?? []),
    subscriptionsByUserId: toMap(initial.subscriptionsByUserId),
    purchaseTokensSeen: new Set(initial.purchaseTokensSeen ?? []),
    purchaseHistoryByUserId: toMap(initial.purchaseHistoryByUserId),
    locationByUserId: toMap(initial.locationByUserId),
  };
}

export function createPlatformServices(
  store = createPlatformStore(),
  { env = process.env, allowTestBillingWebhook = false, onPersist, getNotificationMode, isBlockedBetween } = {},
) {
  const fcmConfigured = Boolean(env.FCM_SERVER_KEY || env.FIREBASE_PROJECT_ID);
  const billingConfigured = Boolean(env.GOOGLE_PLAY_SERVICE_ACCOUNT_JSON);

  function persist() {
    onPersist?.(store);
  }

  return {
    // Task 3: Push Notifications & Device Registration
    handleRegisterDevice(req, { correlationId, user }) {
      const { deviceToken, platform = "ANDROID" } = req.body ?? {};
      if (!String(deviceToken ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "deviceToken is required.", correlationId);
      }
      const list = store.devicesByUserId.get(user.userId) ?? [];
      const filtered = list.filter((d) => d.deviceToken !== deviceToken);
      filtered.push({
        deviceToken: String(deviceToken),
        platform,
        active: true,
        updatedAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      });
      store.devicesByUserId.set(user.userId, filtered);
      persist();
      return okResponse(200, { registered: true, fcmConfigured }, correlationId);
    },

    handleRevokeDevice(req, { correlationId, user }) {
      const { deviceToken } = req.body ?? {};
      const list = (store.devicesByUserId.get(user.userId) ?? []).filter(
        (d) => !deviceToken || d.deviceToken !== deviceToken,
      );
      store.devicesByUserId.set(user.userId, list);
      persist();
      return okResponse(200, { revoked: true }, correlationId);
    },

    handleDispatchNotification(req, { correlationId, user }) {
      const {
        notificationId,
        category = "CHAT",
        title = "Pik",
        hideSensitiveBody = true,
        recipientUserId = user.userId,
      } = req.body ?? {};
      if (!notificationId) {
        return errorResponse(400, "VALIDATION_ERROR", "notificationId is required.", correlationId);
      }
      if (recipientUserId !== user.userId && isBlockedBetween?.(user.userId, recipientUserId)) {
        return okResponse(
          200,
          { dispatched: false, deduplicated: false, suppressedReason: "USER_BLOCKED", fcmConfigured },
          correlationId,
        );
      }
      const mode = getNotificationMode?.(recipientUserId);
      if (mode === "OFF") {
        return okResponse(
          200,
          { dispatched: false, deduplicated: false, suppressedReason: "NOTIFICATIONS_OFF", fcmConfigured },
          correlationId,
        );
      }
      if (store.dispatchedNotificationIds.has(notificationId)) {
        return okResponse(200, { dispatched: true, deduplicated: true, fcmConfigured }, correlationId);
      }
      store.dispatchedNotificationIds.add(notificationId);
      persist();
      return okResponse(
        201,
        {
          dispatched: true,
          deduplicated: false,
          notificationId,
          category,
          title,
          body: hideSensitiveBody ? "New update on Pik" : req.body?.body ?? "New update",
          fcmConfigured,
          recipientUserId,
        },
        correlationId,
      );
    },

    // Task 5: Subscriptions & Entitlements (distinct from DUO WALLET)
    handleGetSubscriptionCatalog(_req, { correlationId }) {
      return okResponse(200, { catalog: SUBSCRIPTION_CATALOG, billingConfigured }, correlationId);
    },

    handleVerifyPurchase(req, { correlationId, user }) {
      const { planId, purchaseToken } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (planId !== "PIK_PLUS" || !String(purchaseToken ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid planId (PIK_PLUS) and purchaseToken required.", correlationId);
      }
      if (!billingConfigured && !allowTestBillingWebhook) {
        return errorResponse(
          503,
          "BILLING_PROVIDER_NOT_CONFIGURED",
          "Google Play Billing verification credentials are not configured (BLOCKED).",
          correlationId,
        );
      }
      if (store.purchaseTokensSeen.has(purchaseToken)) {
        return okResponse(200, { idempotent: true, subscription: store.subscriptionsByUserId.get(user.userId) }, correlationId);
      }
      store.purchaseTokensSeen.add(purchaseToken);
      const sub = {
        id: randomUUID(),
        userId: user.userId,
        planId: "PIK_PLUS",
        status: "ACTIVE",
        expiresAtMs: nowMs + 30 * 24 * 3600 * 1000,
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.subscriptionsByUserId.set(user.userId, sub);
      const hist = store.purchaseHistoryByUserId.get(user.userId) ?? [];
      hist.push({ id: randomUUID(), planId: "PIK_PLUS", action: "PURCHASE_VERIFIED", createdAt: sub.updatedAt });
      store.purchaseHistoryByUserId.set(user.userId, hist);
      persist();
      return okResponse(201, { idempotent: false, subscription: sub }, correlationId);
    },

    handleManageSubscription(req, { correlationId, user }) {
      const { action } = req.body ?? {};
      const sub = store.subscriptionsByUserId.get(user.userId);
      if (!sub) return errorResponse(404, "SUBSCRIPTION_NOT_FOUND", "No subscription found.", correlationId);
      if (action === "CANCEL") sub.status = "CANCELLED";
      else if (action === "REFUND") sub.status = "REFUNDED";
      else if (action === "RENEW") sub.status = "ACTIVE";
      else return errorResponse(400, "INVALID_ACTION", "Unsupported subscription action.", correlationId);
      sub.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      const hist = store.purchaseHistoryByUserId.get(user.userId) ?? [];
      hist.push({ id: randomUUID(), planId: sub.planId, action, createdAt: sub.updatedAt });
      store.purchaseHistoryByUserId.set(user.userId, hist);
      persist();
      return okResponse(200, { subscription: sub, history: hist }, correlationId);
    },

    // Task 6: Permission-Based Location & Privacy-Safe Accuracy
    handleUpdateLocation(req, { correlationId, user }) {
      const { locationOptIn, latitude, longitude, accuracyKm = 5 } = req.body ?? {};
      if (locationOptIn !== true) {
        return errorResponse(403, "LOCATION_OPT_IN_REQUIRED", "Explicit location opt-in is required.", correlationId);
      }
      const lat = Number(latitude);
      const lon = Number(longitude);
      if (!Number.isFinite(lat) || !Number.isFinite(lon)) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid latitude and longitude required.", correlationId);
      }
      // Coarse rounding (~1-5 km privacy protection; exact coordinates never exposed)
      const coarse = {
        userId: user.userId,
        coarseLat: Number(lat.toFixed(2)),
        coarseLon: Number(lon.toFixed(2)),
        accuracyKm: Math.max(1, Number(accuracyKm)),
        updatedAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      store.locationByUserId.set(user.userId, coarse);
      persist();
      return okResponse(200, coarse, correlationId);
    },

    handleDeleteLocation(_req, { correlationId, user }) {
      store.locationByUserId.delete(user.userId);
      persist();
      return okResponse(200, { deleted: true }, correlationId);
    },
  };
}
