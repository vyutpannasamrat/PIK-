# Pik Trust, Safety, Anti-Spam & Moderation Pipeline

## 1. Platform Trust & Safety Controls (`F-16`, `F-20`)
- **Server-Side Block Enforcement (`REM-025`)**: `chat.mjs` and `discovery.mjs` drop blocked interactions server-side (`USER_BLOCKED`); never rely on client filtering alone.
- **Consent Centre (`SafetyConsentStateHolder`)**: Opt-in defaults (`false`) for `LOCATION_SHARING`, `DISCOVERY_DATING` (`REM-066`), and `ANALYTICS_INSIGHTS`.
- **Human-Reviewed Moderation & Appeals**: Automated signals cannot suspend accounts unilaterally (`ModerationAppealStateMachine`, `moderation.mjs` returns `202 IN_REVIEW` when `isHumanReviewer == false`). Users have a formal appeal workflow.

## 2. CSAM / PhotoDNA & Media Safety Pipeline (`NG-01` / `REM-051`)
- All public/profile/social/story uploads pass server-side magic-byte MIME validation and hash-based CSAM detection (PhotoDNA or equivalent — `BLOCKED` pending vendor onboarding) before authorized delivery.
- E2EE attachments are encrypted client-side; abuse reporting relies on voluntary user-submitted evidence and Safety Specialist review.

## 3. First-Message Anti-Spam (`NG-02` / `REM-052`)
- `chat.mjs` enforces a daily cold-intro rate limit (`FIRST_MESSAGE_RATE_LIMITED`) for new accounts (`senderAccountAgeDays < 30`) on initial contact, paired with user report escalation.
