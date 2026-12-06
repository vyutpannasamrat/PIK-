# PIK Android Engineering Research 04 — Photo Picker URI Persistence, SavedStateHandle, ViewModel Lifecycle & Background Upload Architecture

**Version:** 1.0 · **Date:** 6 December 2026  
**Cross-References**: [PIK_ANDROID_PHOTO_PICKER_SECURITY.md](PIK_ANDROID_PHOTO_PICKER_SECURITY.md) | [PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md](PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md)

---

## 1. Four-Layer Responsibility Separation

| Mechanism | Responsibility | Lifecycle Guarantee |
| :--- | :--- | :--- |
| **`ViewModel`** | Holds screen/business `StateFlow` | Survives configuration changes while owner remains |
| **`SavedStateHandle`** | Saves small restoration keys (`conversationId`, `attachment_ids` max 5, preview index) | Survives system-initiated process recreation |
| **Persistable URI Grant** | Retains read-only access (`FLAG_GRANT_READ_URI_PERMISSION`) when background upload needs it | Can survive process death & reboot when provider supports it |
| **`Room` + `WorkManager`** | Durable attachment job table + deferred background upload (`PhotoUploadWorker`) | Persists across process death & reboot under OS constraints |

> **Hard Rules**: Never store raw image bytes, plaintext content, encryption keys, or auth tokens in `SavedStateHandle`. Never store `Activity` `Context` in a `ViewModel`. Never treat `SavedStateHandle` as the sole upload queue.

---

## 2. Durable `AttachmentStatus` 12-State Machine
`SELECTED -> VALIDATING -> (ACCESS_REVOKED) | READY -> COPYING -> COMPRESSING -> ENCRYPTING -> QUEUED -> UPLOADING -> (FAILED -> retry) | UPLOADED -> CLEANUP` (plus explicit `CANCELLED`).

---

## 3. URI Grant & Cleanup Lifecycle
1. Attempt `contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)` **only** when background continuation is needed; catch `SecurityException` / `IllegalArgumentException`.
2. If persistable access is unavailable, copy bytes promptly into encrypted app-private internal storage during the initial access window and delete temporary copies after upload/cancellation.
3. Verify readability (`openInputStream`) on restoration; if revoked, mark `ACCESS_REVOKED` and prompt the user (*"This photo is no longer available. Please select it again to continue."*) without silently discarding or substituting files.
4. Call `releasePersistableUriPermission` idempotently **only after** WorkManager/repository confirms upload completion, cancellation, or removal.

---

## 4. WorkManager Exception Classification
- `IOException` -> `Result.retry()` (`markRetryPending`)
- `SecurityException` -> `Result.failure()` (`markAccessRevoked` + prompt user to reselect)
- Other terminal `Exception` -> `Result.failure()` (sanitized error code; never expose raw paths/provider internals in UI).
