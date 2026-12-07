# PIK — External Dependency Status

- **Date**: 2026-12-07
- **Branch**: `main`

| Dependency | Purpose | Current State | Required Action |
| :--- | :--- | :--- | :--- |
| **Staging / Production Backend URL & SPKI Pins** | `PIK_API_BASE_URL`, `PIK_TLS_PIN_HOST`, `PIK_TLS_PIN_SHA256` | **BLOCKED** | Provision HTTPS host + verified SHA-256 SPKI pins. |
| **PostgreSQL / Supabase Prod & Staging** | Managed Postgres + Auth + Storage | **BLOCKED** (CI uses disposable `postgres:16-alpine`) | Provision staging/prod `DATABASE_URL` & `SUPABASE_JWT_SECRET`. |
| **Firebase (`google-services.json` / FCM)** | Push notifications | **BLOCKED** | Add `google-services.json` and FCM server credentials. |
| **OTP / Passkey Provider** | Phone/Email OTP (`PIK_OTP_PROVIDER_URL/KEY`) | **BLOCKED** | Provision SMS/Email OTP vendor keys. |
| **18+ Age / KYC Vendor** | DigiLocker / Yoti / Veriff | **BLOCKED** | Provision KYC sandbox/prod credentials. |
| **Media Object Storage & CSAM/Malware Scan** | Signed uploads + PhotoDNA/AV | **BLOCKED** | Provision S3/Supabase bucket + moderation scanners. |
| **WebRTC STUN / TURN / SFU** | Audio/Video calls (`F-10`) | **BLOCKED** | Provision TURN/SFU credentials. |
| **Signal Key Server (`libsignal-android`)** | Live E2EE pre-key bundle distribution (`F-08`) | **BLOCKED** | Provision live Signal key server endpoint. |
| **Payment Gateway & Release Keystore** | Subscriptions / Play distribution | **BLOCKED** | Provision payment keys + Play signing keystore. |
