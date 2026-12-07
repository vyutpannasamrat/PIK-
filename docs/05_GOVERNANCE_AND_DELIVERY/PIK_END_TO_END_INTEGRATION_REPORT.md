# PIK — End-to-End Integration Report

- **Date**: 2026-12-07
- **Branch**: `main`

## Android ↔ Backend ↔ PostgreSQL Wiring Matrix
- **Normalized Relational PostgreSQL Domains (`pg_repositories.mjs`)**:
  - `auth` (`users`, `user_sessions`, `consent_records`) <-> `DefaultAuthRepository`
  - `profile` (`user_profiles`) <-> `DefaultProfileRepository`
  - `chat` (`conversations`, `conversation_members`, `encrypted_messages`) <-> `DefaultChatRepository`
  - `finance` (`financial_expenses`, `financial_expense_shares`) <-> `DefaultDuoExpenseRepository`
  - `support` (`support_tickets`) <-> `DefaultSupportRepository`
  - `social` (`saveSocialRelational`) <-> `DefaultSocialRepository`
  - `safety` (`saveSafetyRelational`) <-> `DefaultSafetyRepository`
- **Versioned `pik_domain_records` Snapshot Domains (`db.mjs` with `schema_version` + `version` optimistic concurrency)**:
  - `matching` <-> `DefaultMatchingRepository`
  - `experience` <-> `DefaultExperienceRepository`
  - `features` (Promises, Self-Care, Achievements, Settings, Insights) <-> `DefaultGrowthRepository`, `DefaultSettingsAndAnalyticsRepository`
  - `media`, `platform`, `admin`, `dsar`

## Remaining Integration Gaps
- **Physical Device Execution**: Android-to-backend HTTP roundtrips have not yet been executed from a physical Android device (`adb devices -l` empty).
- **External Vendor Endpoints**: OTP, 18+ KYC, media object storage/CSAM scan, FCM push, WebRTC TURN, `libsignal` key server, and payment gateways remain unprovisioned (`BLOCKED`).
