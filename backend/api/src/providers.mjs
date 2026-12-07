import { resolveEnvironmentConfig } from "./observability_resilience.mjs";

/**
 * Provider-independent SMS OTP abstraction.
 * In college_pilot or when SMS_OTP_PROVIDER / SMS_OTP_API_KEY are absent,
 * no external SMS API is ever called and no fake delivery success is returned.
 */
export function createSmsOtpProvider({ env = process.env, fetchImpl = fetch } = {}) {
  const cfg = resolveEnvironmentConfig(env);
  const providerName = String(env.SMS_OTP_PROVIDER || "").trim() || (cfg.smsOtpConfigured ? "custom" : "none");

  return {
    providerName,
    isConfigured: cfg.smsOtpConfigured,
    isDeferred: cfg.isCollegePilot && !cfg.smsOtpConfigured,
    async sendOtp({ destination, code }) {
      if (!cfg.smsOtpConfigured) {
        return {
          sent: false,
          deferred: cfg.isCollegePilot,
          verified: false,
          reason: cfg.isCollegePilot ? "SMS_OTP_DEFERRED_IN_COLLEGE_PILOT" : "SMS_OTP_PROVIDER_UNCONFIGURED",
        };
      }
      if (!destination || !code) {
        throw new Error("VALIDATION_ERROR: destination and code required.");
      }
      const endpoint = env.PIK_OTP_PROVIDER_URL;
      const apiKey = env.SMS_OTP_API_KEY || env.PIK_OTP_PROVIDER_KEY;
      if (!endpoint) {
        return { sent: false, deferred: false, verified: false, reason: "SMS_OTP_ENDPOINT_UNCONFIGURED" };
      }
      const res = await fetchImpl(endpoint, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${apiKey}`,
        },
        body: JSON.stringify({ provider: providerName, destination, code }),
      });
      return { sent: res.ok, deferred: false, verified: false, status: res.status };
    },
  };
}

/**
 * Provider-independent KYC & Age Verification abstraction.
 * In college_pilot or when KYC_PROVIDER_API_KEY is absent,
 * no paid KYC API is ever called and no user is marked KYC-verified.
 */
export function createKycProvider({ env = process.env, fetchImpl = fetch } = {}) {
  const cfg = resolveEnvironmentConfig(env);
  const providerName = String(env.KYC_PROVIDER || "").trim() || (cfg.kycConfigured ? "configured" : "none");

  return {
    providerName,
    isConfigured: cfg.kycConfigured,
    isDeferred: cfg.isCollegePilot && !cfg.kycConfigured,
    async startVerification({ userId }) {
      if (!cfg.kycConfigured) {
        return {
          started: false,
          deferred: cfg.isCollegePilot,
          kycVerified: false,
          reason: cfg.isCollegePilot ? "KYC_DEFERRED_IN_COLLEGE_PILOT" : "KYC_PROVIDER_UNCONFIGURED",
        };
      }
      const endpoint = env.PIK_AGE_VERIFICATION_PROVIDER_URL;
      const apiKey = env.KYC_PROVIDER_API_KEY || env.PIK_AGE_VERIFICATION_API_KEY;
      if (!endpoint) {
        return { started: false, deferred: false, kycVerified: false, reason: "KYC_ENDPOINT_UNCONFIGURED" };
      }
      const res = await fetchImpl(endpoint, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${apiKey}`,
        },
        body: JSON.stringify({ provider: providerName, userId }),
      });
      return { started: res.ok, deferred: false, kycVerified: false, status: res.status };
    },
  };
}
