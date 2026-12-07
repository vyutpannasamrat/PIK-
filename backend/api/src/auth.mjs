import { createHash, createHmac, randomBytes, randomInt, randomUUID, scryptSync, timingSafeEqual } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";
import { resolveEnvironmentConfig } from "./observability_resilience.mjs";
import { createKycProvider, createSmsOtpProvider } from "./providers.mjs";

const ACCESS_TOKEN_TTL_SEC = 900; // 15 minutes
const REFRESH_TOKEN_TTL_MS = 14 * 24 * 60 * 60 * 1000; // 14 days
const POLICY_VERSIONS = Object.freeze({
  TERMS_OF_SERVICE: "2026-12-01",
  PRIVACY_POLICY: "2026-12-01",
});

function sha256(value) {
  return createHash("sha256").update(value).digest("hex");
}

function hashPassword(password, salt = randomBytes(16).toString("hex")) {
  const derived = scryptSync(password, salt, 64).toString("hex");
  return `${salt}:${derived}`;
}

function verifyPassword(password, storedHash) {
  const [salt, expectedHex] = String(storedHash ?? "").split(":");
  if (!salt || !expectedHex) return false;
  const actual = scryptSync(password, salt, 64);
  const expected = Buffer.from(expectedHex, "hex");
  return actual.length === expected.length && timingSafeEqual(actual, expected);
}

function signHs256Jwt(payload, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const body = Buffer.from(JSON.stringify(payload)).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${body}`).digest("base64url");
  return `${header}.${body}.${sig}`;
}

function computeAgeYears(dateOfBirthIso, nowMs = Date.now()) {
  const dob = Date.parse(dateOfBirthIso);
  if (Number.isNaN(dob)) return null;
  const birth = new Date(dob);
  const now = new Date(nowMs);
  let age = now.getUTCFullYear() - birth.getUTCFullYear();
  const monthDiff = now.getUTCMonth() - birth.getUTCMonth();
  if (monthDiff < 0 || (monthDiff === 0 && now.getUTCDate() < birth.getUTCDate())) {
    age -= 1;
  }
  return age;
}

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createAuthStore(initial = {}) {
  return {
    usersById: toMap(initial.usersById),
    userIdByEmail: toMap(initial.userIdByEmail),
    sessionsById: toMap(initial.sessionsById),
    sessionIdByRefreshHash: toMap(initial.sessionIdByRefreshHash),
    consentsByUserId: toMap(initial.consentsByUserId),
    verificationsByUserId: toMap(initial.verificationsByUserId),
    onboardingByUserId: toMap(initial.onboardingByUserId),
    recoveryTokensByHash: toMap(initial.recoveryTokensByHash),
    pilotOtpChallengesByDestination: toMap(initial.pilotOtpChallengesByDestination),
    auditEvents: Array.isArray(initial.auditEvents) ? [...initial.auditEvents] : [],
  };
}

export function createAuthService(
  store = createAuthStore(),
  {
    jwtSecret = process.env.SUPABASE_JWT_SECRET || "pik-local-dev-jwt-secret-change-in-prod",
    env = process.env,
    onPersist,
    allowVerificationWebhook = false,
    smsOtpProvider = createSmsOtpProvider({ env }),
    kycProvider = createKycProvider({ env }),
  } = {},
) {
  const envConfig = resolveEnvironmentConfig(env);
  const ageProviderConfigured = kycProvider.isConfigured;
  const otpProviderConfigured = smsOtpProvider.isConfigured;

  function persist() {
    onPersist?.(store);
  }

  function audit(userId, action, metadata = {}, nowMs = Date.now()) {
    store.auditEvents.push({
      id: randomUUID(),
      userId,
      action,
      metadata,
      createdAt: new Date(nowMs).toISOString(),
    });
  }

  function isSessionActive(sessionId, nowMs = Date.now()) {
    if (!sessionId) return false;
    const session = store.sessionsById.get(sessionId);
    if (!session || session.revokedAt) return false;
    return Date.parse(session.expiresAt) > nowMs;
  }

  function issueSession(user, nowMs = Date.now()) {
    const sessionId = randomUUID();
    const refreshToken = randomBytes(32).toString("hex");
    const refreshHash = sha256(refreshToken);
    const nowSec = Math.floor(nowMs / 1000);
    const accessToken = signHs256Jwt(
      {
        sub: user.id,
        sid: sessionId,
        role: "authenticated",
        ageEligible18Plus: user.verificationStatus === "VERIFIED",
        iat: nowSec,
        exp: nowSec + ACCESS_TOKEN_TTL_SEC,
      },
      jwtSecret,
    );

    const session = {
      id: sessionId,
      userId: user.id,
      refreshHash,
      createdAt: new Date(nowMs).toISOString(),
      expiresAt: new Date(nowMs + REFRESH_TOKEN_TTL_MS).toISOString(),
      revokedAt: null,
    };
    store.sessionsById.set(sessionId, session);
    store.sessionIdByRefreshHash.set(refreshHash, sessionId);

    return {
      sessionId,
      userId: user.id,
      accessToken,
      refreshToken,
      expiresInSec: ACCESS_TOKEN_TTL_SEC,
      accountStatus: user.accountStatus,
      verificationStatus: user.verificationStatus,
      ageEligible18Plus: user.verificationStatus === "VERIFIED",
    };
  }

  function revokeAllUserSessions(userId, nowMs = Date.now()) {
    const nowIso = new Date(nowMs).toISOString();
    for (const session of store.sessionsById.values()) {
      if (session.userId === userId && !session.revokedAt) {
        session.revokedAt = nowIso;
      }
    }
  }

  return {
    isSessionActive,

    handleRegister(req, { correlationId }) {
      const body = req.body ?? req;
      const email = String(body.email ?? "").trim().toLowerCase();
      const phone = body.phone ? String(body.phone).trim() : null;
      const password = String(body.password ?? "");
      const dateOfBirth = String(body.dateOfBirth ?? "");
      const displayName = String(body.displayName ?? "").trim();
      const nowMs = req.nowMs ?? Date.now();

      if (!email.includes("@") || password.length < 8 || !displayName) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid email, displayName, and password (8+ chars) are required.", correlationId);
      }

      const ageYears = computeAgeYears(dateOfBirth, nowMs);
      if (ageYears === null) {
        return errorResponse(400, "INVALID_DOB", "Valid ISO dateOfBirth (YYYY-MM-DD) is required.", correlationId);
      }
      if (ageYears < 18) {
        audit(null, "UNDERAGE_REGISTRATION_BLOCKED", { emailHash: sha256(email) }, nowMs);
        persist();
        return errorResponse(403, "UNDERAGE_RESTRICTED", "Pik is strictly 18+. Underage accounts cannot be activated.", correlationId);
      }

      if (envConfig.isCollegePilot && envConfig.pilotAllowlistDomains.length > 0) {
        const domainAllowed = envConfig.pilotAllowlistDomains.some((suffix) => email.endsWith(suffix));
        if (!domainAllowed) {
          audit(null, "PILOT_ALLOWLIST_BLOCKED", { emailHash: sha256(email) }, nowMs);
          persist();
          return errorResponse(
            403,
            "PILOT_ALLOWLIST_REQUIRED",
            "College pilot registration is restricted to approved institutional email domains.",
            correlationId,
          );
        }
      }

      if (store.userIdByEmail.has(email)) {
        return errorResponse(409, "ACCOUNT_EXISTS", "Unable to register with these details.", correlationId);
      }

      const userId = randomUUID();
      const user = {
        id: userId,
        email,
        phone,
        displayName,
        passwordHash: hashPassword(password),
        accountStatus: "ACTIVE",
        verificationStatus: "PENDING",
        failedLoginAttempts: 0,
        lockedUntilMs: null,
        deletionRequestedAt: null,
        createdAt: new Date(nowMs).toISOString(),
        updatedAt: new Date(nowMs).toISOString(),
      };

      store.usersById.set(userId, user);
      store.userIdByEmail.set(email, userId);
      store.consentsByUserId.set(userId, []);
      store.verificationsByUserId.set(userId, {
        userId,
        ageStatus: "PENDING",
        identityStatus: envConfig.isCollegePilot && !ageProviderConfigured ? "DEFERRED_COLLEGE_PILOT" : "UNVERIFIED",
        kycVerified: false,
        emailStatus: otpProviderConfigured ? "PENDING" : "UNCONFIGURED",
        phoneStatus: phone
          ? otpProviderConfigured
            ? "PENDING"
            : envConfig.isCollegePilot
              ? "DEFERRED_COLLEGE_PILOT"
              : "UNCONFIGURED"
          : "NOT_PROVIDED",
        providerConfigured: ageProviderConfigured,
        deploymentMode: envConfig.deploymentMode,
        failureReason: null,
        updatedAt: new Date(nowMs).toISOString(),
      });
      store.onboardingByUserId.set(userId, {
        userId,
        selectedModes: ["FRIENDS"],
        questionnaireAnswers: {},
        profileSetupStep: 0,
        completedAt: null,
      });

      const sessionPayload = issueSession(user, nowMs);
      audit(userId, "REGISTER_SUCCESS", { sessionId: sessionPayload.sessionId }, nowMs);
      persist();
      return okResponse(201, sessionPayload, correlationId);
    },

    handleLogin(req, { correlationId }) {
      const body = req.body ?? req;
      const email = String(body.email ?? "").trim().toLowerCase();
      const password = String(body.password ?? "");
      const nowMs = req.nowMs ?? Date.now();

      const userId = store.userIdByEmail.get(email);
      const user = userId ? store.usersById.get(userId) : null;
      if (!user) {
        return errorResponse(401, "INVALID_CREDENTIALS", "Invalid email or password.", correlationId);
      }

      if (user.lockedUntilMs && nowMs < user.lockedUntilMs) {
        return errorResponse(423, "ACCOUNT_TEMPORARILY_LOCKED", "Too many failed login attempts. Try again later.", correlationId);
      }

      if (!verifyPassword(password, user.passwordHash)) {
        user.failedLoginAttempts += 1;
        if (user.failedLoginAttempts >= 5) {
          user.lockedUntilMs = nowMs + 15 * 60 * 1000;
        }
        audit(user.id, "LOGIN_FAILED", { attempts: user.failedLoginAttempts }, nowMs);
        persist();
        return errorResponse(401, "INVALID_CREDENTIALS", "Invalid email or password.", correlationId);
      }

      if (user.accountStatus === "SUSPENDED" || user.accountStatus === "RESTRICTED" || user.accountStatus === "UNDERAGE_REJECTED") {
        return errorResponse(403, "ACCOUNT_RESTRICTED", `Account is ${user.accountStatus}.`, correlationId);
      }
      if (user.accountStatus === "DELETION_PENDING") {
        return errorResponse(403, "ACCOUNT_DELETION_PENDING", "Account deletion is in progress.", correlationId);
      }

      user.failedLoginAttempts = 0;
      user.lockedUntilMs = null;
      const sessionPayload = issueSession(user, nowMs);
      audit(user.id, "LOGIN_SUCCESS", { sessionId: sessionPayload.sessionId }, nowMs);
      persist();
      return okResponse(200, sessionPayload, correlationId);
    },

    handleRefreshSession(req, { correlationId }) {
      const body = req.body ?? req;
      const refreshToken = String(body.refreshToken ?? "");
      const nowMs = req.nowMs ?? Date.now();
      const refreshHash = sha256(refreshToken);
      const sessionId = store.sessionIdByRefreshHash.get(refreshHash);
      const session = sessionId ? store.sessionsById.get(sessionId) : null;

      if (!session) {
        return errorResponse(401, "INVALID_REFRESH_TOKEN", "Session refresh token is invalid.", correlationId);
      }
      if (session.revokedAt) {
        // Refresh token reuse detection: revoke all active sessions for this user
        revokeAllUserSessions(session.userId, nowMs);
        audit(session.userId, "REFRESH_REUSE_DETECTED", { sessionId: session.id }, nowMs);
        persist();
        return errorResponse(401, "SESSION_REVOKED", "Session has been revoked.", correlationId);
      }
      if (Date.parse(session.expiresAt) <= nowMs) {
        return errorResponse(401, "SESSION_EXPIRED", "Session has expired.", correlationId);
      }

      const user = store.usersById.get(session.userId);
      if (!user || user.accountStatus !== "ACTIVE") {
        return errorResponse(403, "ACCOUNT_RESTRICTED", "Account is not active.", correlationId);
      }

      session.revokedAt = new Date(nowMs).toISOString();
      const rotated = issueSession(user, nowMs);
      audit(user.id, "SESSION_REFRESHED", { oldSessionId: session.id, newSessionId: rotated.sessionId }, nowMs);
      persist();
      return okResponse(200, rotated, correlationId);
    },

    handleLogout(req, { correlationId, user }) {
      const nowMs = req.nowMs ?? Date.now();
      const sessionId = user.claims?.sid ?? req.body?.sessionId;
      if (sessionId && store.sessionsById.has(sessionId)) {
        const session = store.sessionsById.get(sessionId);
        if (session.userId !== user.userId) {
          return errorResponse(403, "FORBIDDEN", "Cannot revoke another user's session.", correlationId);
        }
        session.revokedAt = new Date(nowMs).toISOString();
      }
      audit(user.userId, "LOGOUT", { sessionId }, nowMs);
      persist();
      return okResponse(200, { loggedOut: true, sessionId }, correlationId);
    },

    handleListSessions(_req, { correlationId, user }) {
      const sessions = [...store.sessionsById.values()]
        .filter((s) => s.userId === user.userId)
        .map(({ id, createdAt, expiresAt, revokedAt }) => ({ id, createdAt, expiresAt, revokedAt }));
      return okResponse(200, { sessions }, correlationId);
    },

    handleRevokeSessions(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      if (body.revokeAllOther) {
        const currentSid = user.claims?.sid;
        const nowIso = new Date(nowMs).toISOString();
        for (const s of store.sessionsById.values()) {
          if (s.userId === user.userId && s.id !== currentSid && !s.revokedAt) {
            s.revokedAt = nowIso;
          }
        }
      } else if (body.sessionId) {
        const target = store.sessionsById.get(body.sessionId);
        if (!target || target.userId !== user.userId) {
          return errorResponse(404, "SESSION_NOT_FOUND", "Session not found.", correlationId);
        }
        target.revokedAt = new Date(nowMs).toISOString();
      }
      audit(user.userId, "SESSIONS_REVOKED", { revokeAllOther: Boolean(body.revokeAllOther) }, nowMs);
      persist();
      return okResponse(200, { revoked: true }, correlationId);
    },

    handleRecoveryRequest(req, { correlationId }) {
      const email = String(req.body?.email ?? req.email ?? "").trim().toLowerCase();
      const nowMs = req.nowMs ?? Date.now();
      const userId = store.userIdByEmail.get(email);
      if (userId && otpProviderConfigured) {
        const token = randomBytes(24).toString("hex");
        store.recoveryTokensByHash.set(sha256(token), {
          userId,
          expiresAtMs: nowMs + 15 * 60 * 1000,
          usedAt: null,
        });
        audit(userId, "RECOVERY_REQUESTED", {}, nowMs);
        persist();
      }
      // Always return non-enumerating 202 response
      return okResponse(
        202,
        {
          accepted: true,
          providerConfigured: otpProviderConfigured,
          notice: otpProviderConfigured
            ? "If an account exists, recovery instructions were sent."
            : "Recovery email/SMS delivery provider is not configured in this environment (BLOCKED).",
        },
        correlationId,
      );
    },

    handleDeleteAccount(req, { correlationId, user }) {
      const nowMs = req.nowMs ?? Date.now();
      const record = store.usersById.get(user.userId);
      if (!record) {
        return errorResponse(404, "USER_NOT_FOUND", "User not found.", correlationId);
      }
      record.accountStatus = "DELETION_PENDING";
      record.deletionRequestedAt = new Date(nowMs).toISOString();
      revokeAllUserSessions(user.userId, nowMs);
      audit(user.userId, "ACCOUNT_DELETION_INITIATED", {}, nowMs);
      persist();
      return okResponse(202, { accountStatus: record.accountStatus, deletionRequestedAt: record.deletionRequestedAt }, correlationId);
    },

    async handleRequestOtp(req, { correlationId }) {
      const destination = String(req.body?.destination ?? "").trim();
      const nowMs = req.nowMs ?? Date.now();
      if (!destination) {
        return errorResponse(400, "VALIDATION_ERROR", "destination is required.", correlationId);
      }
      if (!otpProviderConfigured) {
        if (!envConfig.allowPilotTestOtp) {
          return errorResponse(
            503,
            envConfig.isCollegePilot ? "OTP_DEFERRED_IN_COLLEGE_PILOT" : "OTP_PROVIDER_UNCONFIGURED",
            envConfig.isCollegePilot
              ? "SMS OTP delivery is deferred in college_pilot. Use email/password authentication."
              : "SMS OTP provider credentials are not configured.",
            correlationId,
          );
        }
        const code = String(randomInt(100_000, 1_000_000));
        store.pilotOtpChallengesByDestination.set(destination, {
          codeHash: sha256(code),
          expiresAtMs: nowMs + 5 * 60 * 1000,
          attemptsRemaining: 5,
        });
        audit(null, "PILOT_TEST_OTP_ISSUED", { destinationHash: sha256(destination) }, nowMs);
        persist();
        return okResponse(
          202,
          {
            sent: false,
            deferred: true,
            pilotOnly: true,
            phoneVerified: false,
            expiresInSec: 300,
            pilotTestCode: code,
            notice: "Pilot-only local test OTP issued without SMS delivery. Phone is NOT externally verified.",
          },
          correlationId,
        );
      }

      const code = String(randomInt(100_000, 1_000_000));
      const delivery = await smsOtpProvider.sendOtp({ destination, code });
      return okResponse(202, { ...delivery, phoneVerified: false }, correlationId);
    },

    handleVerifyOtp(req, { correlationId }) {
      const destination = String(req.body?.destination ?? "").trim();
      const code = String(req.body?.code ?? "").trim();
      const nowMs = req.nowMs ?? Date.now();
      if (!envConfig.allowPilotTestOtp) {
        return errorResponse(
          503,
          envConfig.isCollegePilot ? "OTP_DEFERRED_IN_COLLEGE_PILOT" : "OTP_PROVIDER_UNCONFIGURED",
          "SMS OTP verification is deferred or unconfigured; phone cannot be verified.",
          correlationId,
        );
      }
      const challenge = store.pilotOtpChallengesByDestination.get(destination);
      if (!challenge || nowMs > challenge.expiresAtMs) {
        return errorResponse(400, "OTP_EXPIRED_OR_MISSING", "Pilot OTP expired or not requested.", correlationId);
      }
      if (challenge.attemptsRemaining <= 0) {
        return errorResponse(429, "OTP_ATTEMPTS_EXCEEDED", "Maximum pilot OTP attempts exceeded.", correlationId);
      }
      if (sha256(code) !== challenge.codeHash) {
        challenge.attemptsRemaining -= 1;
        persist();
        return errorResponse(401, "INVALID_OTP", "Invalid pilot OTP code.", correlationId);
      }
      store.pilotOtpChallengesByDestination.delete(destination);
      audit(null, "PILOT_TEST_OTP_VERIFIED", { destinationHash: sha256(destination) }, nowMs);
      persist();
      return okResponse(
        200,
        {
          pilotAuthenticated: true,
          phoneStatus: "PILOT_SELF_TESTED",
          externallyVerified: false,
        },
        correlationId,
      );
    },

    handleStartVerification(req, { correlationId, user }) {
      const nowMs = req.nowMs ?? Date.now();
      const verification = store.verificationsByUserId.get(user.userId);
      if (!verification) {
        return errorResponse(404, "USER_NOT_FOUND", "User verification record not found.", correlationId);
      }
      if (!ageProviderConfigured) {
        verification.ageStatus = "PENDING";
        verification.identityStatus = envConfig.isCollegePilot ? "DEFERRED_COLLEGE_PILOT" : "UNVERIFIED";
        verification.kycVerified = false;
        verification.providerConfigured = false;
        verification.updatedAt = new Date(nowMs).toISOString();
        audit(
          user.userId,
          envConfig.isCollegePilot ? "KYC_DEFERRED_COLLEGE_PILOT" : "VERIFICATION_PROVIDER_UNCONFIGURED",
          {},
          nowMs,
        );
        persist();
        return okResponse(
          202,
          {
            status: "PENDING",
            providerConfigured: false,
            deferred: envConfig.isCollegePilot,
            kycVerified: false,
            ageVerificationType: envConfig.isCollegePilot ? "SELF_DECLARED_PILOT_ONLY" : "UNCONFIGURED",
            notice: envConfig.isCollegePilot
              ? "Paid KYC/identity verification is deferred in college_pilot. Self-declared 18+ DOB is NOT independently verified."
              : "Age verification vendor credentials are not configured (BLOCKED for production).",
          },
          correlationId,
        );
      }
      verification.ageStatus = "PENDING";
      verification.updatedAt = new Date(nowMs).toISOString();
      audit(user.userId, "VERIFICATION_STARTED", {}, nowMs);
      persist();
      return okResponse(202, { status: "PENDING", providerConfigured: true }, correlationId);
    },

    handleGetVerificationStatus(_req, { correlationId, user }) {
      const verification = store.verificationsByUserId.get(user.userId);
      const account = store.usersById.get(user.userId);
      if (!verification || !account) {
        return errorResponse(404, "USER_NOT_FOUND", "User not found.", correlationId);
      }
      return okResponse(
        200,
        {
          accountStatus: account.accountStatus,
          verificationStatus: account.verificationStatus,
          ...verification,
        },
        correlationId,
      );
    },

    handleVerificationWebhook(req, { correlationId }) {
      if (!allowVerificationWebhook) {
        return errorResponse(403, "WEBHOOK_DISABLED", "Verification webhook is disabled.", correlationId);
      }
      const { userId, outcome, reason = null } = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const account = store.usersById.get(userId);
      const verification = store.verificationsByUserId.get(userId);
      if (!account || !verification) {
        return errorResponse(404, "USER_NOT_FOUND", "User not found.", correlationId);
      }

      if (outcome === "VERIFIED") {
        account.verificationStatus = "VERIFIED";
        verification.ageStatus = "VERIFIED";
        verification.failureReason = null;
      } else if (outcome === "UNDERAGE") {
        account.verificationStatus = "FAILED";
        account.accountStatus = "UNDERAGE_REJECTED";
        verification.ageStatus = "FAILED";
        verification.failureReason = reason ?? "UNDERAGE_DOCUMENT";
        revokeAllUserSessions(userId, nowMs);
      } else if (outcome === "FAILED") {
        account.verificationStatus = "FAILED";
        verification.ageStatus = "FAILED";
        verification.failureReason = reason ?? "VERIFICATION_FAILED";
      } else {
        return errorResponse(400, "INVALID_OUTCOME", "Unsupported verification outcome.", correlationId);
      }
      verification.updatedAt = new Date(nowMs).toISOString();
      audit(userId, "VERIFICATION_OUTCOME", { outcome, reason }, nowMs);
      persist();
      return okResponse(200, { accountStatus: account.accountStatus, verificationStatus: account.verificationStatus, verification }, correlationId);
    },

    handleRecordConsent(req, { correlationId, user }) {
      const body = req.body ?? req;
      const consentType = String(body.consentType ?? "");
      const granted = Boolean(body.granted);
      const nowMs = req.nowMs ?? Date.now();
      const policyVersion = String(body.policyVersion ?? POLICY_VERSIONS[consentType] ?? "2026-12-01");

      if (!consentType) {
        return errorResponse(400, "VALIDATION_ERROR", "consentType is required.", correlationId);
      }

      const list = store.consentsByUserId.get(user.userId) ?? [];
      const entry = {
        id: randomUUID(),
        userId: user.userId,
        consentType,
        granted,
        policyVersion,
        recordedAt: new Date(nowMs).toISOString(),
      };
      list.push(entry);
      store.consentsByUserId.set(user.userId, list);
      audit(user.userId, granted ? "CONSENT_GRANTED" : "CONSENT_WITHDRAWN", { consentType, policyVersion }, nowMs);
      persist();
      return okResponse(201, entry, correlationId);
    },

    handleGetConsents(_req, { correlationId, user }) {
      const records = store.consentsByUserId.get(user.userId) ?? [];
      return okResponse(200, { consents: records }, correlationId);
    },

    handleSubmitOnboarding(req, { correlationId, user }) {
      const body = req.body ?? req;
      const nowMs = req.nowMs ?? Date.now();
      const account = store.usersById.get(user.userId);
      if (!account || account.accountStatus !== "ACTIVE") {
        return errorResponse(403, "ACCOUNT_RESTRICTED", "Account is not active.", correlationId);
      }

      const consents = store.consentsByUserId.get(user.userId) ?? [];
      const latestByType = new Map();
      for (const c of consents) latestByType.set(c.consentType, c);
      if (latestByType.get("TERMS_OF_SERVICE")?.granted !== true || latestByType.get("PRIVACY_POLICY")?.granted !== true) {
        return errorResponse(403, "CONSENT_REQUIRED", "Terms of Service and Privacy Policy consents are required.", correlationId);
      }

      const selectedModes = Array.isArray(body.selectedModes) && body.selectedModes.length > 0
        ? body.selectedModes
        : ["FRIENDS"];
      const questionnaireAnswers = body.questionnaireAnswers && typeof body.questionnaireAnswers === "object"
        ? body.questionnaireAnswers
        : {};
      const profileSetupStep = Number.isFinite(body.profileSetupStep) ? body.profileSetupStep : 3;

      const onboarding = {
        userId: user.userId,
        selectedModes,
        questionnaireAnswers,
        profileSetupStep,
        completedAt: new Date(nowMs).toISOString(),
      };
      store.onboardingByUserId.set(user.userId, onboarding);
      audit(user.userId, "ONBOARDING_COMPLETED", { selectedModes }, nowMs);
      persist();
      return okResponse(200, onboarding, correlationId);
    },
  };
}
