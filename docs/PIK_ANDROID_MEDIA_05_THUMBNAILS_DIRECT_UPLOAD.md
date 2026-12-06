# PIK — Android Photo Attachments: Thumbnails, Direct URI Uploads, Play Compliance & Failure Handling (`PIK-ANDROID-MEDIA-05`)

**Document ID:** `PIK-ANDROID-MEDIA-05` · **Version:** 1.0 · **Date:** 6 December 2026  
**Cross-References**: [PIK_ANDROID_PHOTO_PICKER_SECURITY.md](PIK_ANDROID_PHOTO_PICKER_SECURITY.md) | [PIK_ANDROID_URI_PERSISTENCE_AND_WORKMANAGER.md](PIK_ANDROID_URI_PERSISTENCE_AND_WORKMANAGER.md) | [PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md](PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md)

---

## 1. Thumbnail Previews & Direct Streaming Uploads
- **Thumbnails**: Pass picker-returned `content://` URIs directly to Coil `AsyncImage` with bounded thumbnail sizing and placeholders; never convert `content://` to a guessed filesystem path, never decode full-resolution bitmaps for composer previews, and never upload a thumbnail as the original attachment.
- **Direct Streaming / Bounded Buffer**: **Never** call `InputStream.readBytes()` on untrusted or large media URIs. Stream via OkHttp chunked `RequestBody` or copy via a `64 KB` bounded buffer enforcing `maxBytes` (deleting incomplete temp files on exceptions/cancellation).
- **E2EE Upload Flow**: Sender validates -> strips EXIF/GPS -> compresses -> encrypts locally with per-object AEAD key -> uploads **ciphertext only** to private object storage using idempotency keys -> transmits wrapped key inside E2EE message.

---

## 2. Partial Failures & Option A Send Policy
- Each attachment has an independent lifecycle (`Selected -> Validating -> Ready -> Uploading(bytesSent, totalBytes) -> Uploaded(remoteMediaId) | Failed(message, retryable) | Cancelled`).
- **Retry Policy**: Bounded exponential backoff with jitter for transient network/server errors only; **never** auto-retry invalid MIME, oversized files, `SecurityException`/revoked URI, or expired auth.
- **Recommended Message-Send Policy (Option A)**: Send only after all attached items reach `Uploaded` (with per-item **Retry** and **Remove** controls so a user can drop a failed photo and send the rest without losing valid uploads).

---

## 3. Google Play Data Safety & Permission Rules
- Never declare `READ_MEDIA_IMAGES`, `READ_MEDIA_VIDEO`, or `READ_EXTERNAL_STORAGE` for ordinary chat attachments.
- **Data Safety Honesty Rule**: Using the system Photo Picker and E2EE reduces device-library scope and server readability, but **does not** mean zero data is collected/transmitted—audit all SDKs and disclose user-selected photos, media identifiers, and account/diagnostic metadata accurately in Play Console.
