# PIK Android Photo Picker Security & Multi-Image Attachment Implementation

**Research and Engineering Specification**  
**Version:** 1.0 · **Date:** 6 December 2026  
**Cross-References**: [PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md](PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md) | [PIK_CHAT_SPECIFICATION.md](PIK_CHAT_SPECIFICATION.md) | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md)

---

## 1. Core Decisions & Pipeline
**Pipeline**: `System Photo Picker -> URI validation -> bounded decode (inJustDecodeBounds) -> orientation/EXIF/GPS strip -> compression -> local AEAD media encryption -> authenticated HTTPS upload -> encrypted object storage -> E2EE message containing wrapped attachment key -> recipient decryption.`

- Use AndroidX `ActivityResultContracts.PickVisualMedia` (1 item) and `PickMultipleVisualMedia(maxItems = 5)` (`ImageOnly` unless video is enabled).
- **Never** request broad `READ_MEDIA_IMAGES`, `READ_MEDIA_VIDEO`, or `READ_EXTERNAL_STORAGE` for ordinary chat attachments.
- Treat returned `content://` URIs as untrusted, read-only, temporary grants (`ContentResolver` only; never guess filesystem paths). Persist read access (`FLAG_GRANT_READ_URI_PERMISSION`) *only* when background upload requires it, and release it promptly (respecting Android's 5,000 persisted-grant limit).
- Validate each attachment independently: a failure on one photo never invalidates valid siblings.
- For camera capture via `ActivityResultContracts.TakePicture()`, write to app-private storage via non-exported `FileProvider` (`content://`, never `file://`).

---

## 2. Proposed Initial Product Limits (Client + Server Enforced)

| Setting | Initial Recommendation |
| :--- | :--- |
| Maximum images per message | `5` |
| Maximum size per image | `10 MB` (`10 * 1024 * 1024` bytes) |
| Maximum aggregate size per message | `25 MB` (`25 * 1024 * 1024` bytes) |
| Allowed initial MIME types | `image/jpeg`, `image/png`, `image/webp` |
| Picker filter | Images only (`ImageOnly`) |
| URI access | Temporary by default; persisted read-only only for background upload |
| Local cache & temp files | App-private internal storage (`context.filesDir`), unpredictable names, bounded & deletable, excluded from unencrypted backups |
| Upload behavior | Independent stateful job per attachment (`Pending -> Validating -> Compressing -> Encrypting -> Uploading -> Completed | Failed | Cancelled`) |

---

## 3. Security, Storage & Play Compliance Rules
- **Decompression-bomb & OOM defense**: Check `ContentResolver.getType`, file size (`> 0` and `<= 10 MB`), and `BitmapFactory.Options.inJustDecodeBounds = true` dimensions before full decode; repeat authoritative checks on the backend.
- **Metadata & E2EE**: Strip EXIF/GPS by default; never upload plaintext temporary copies; never put attachment key, original filename, or caption in plaintext object metadata; wrap per-attachment AEAD key solely inside the E2EE message envelope.
- **Revoked URI handling**: Catch `IOException`/`SecurityException`, mark only the affected attachment unavailable with a user-friendly re-select prompt, clean up partial temp files, and release obsolete grants.
- **Play Data Safety**: Keep privacy policy and Google Play Data safety form aligned strictly with actual release behavior.

---

## 4. Open Decisions Before Production Release (14 Items)
1. Images-only vs. images + video in V1. 2. Final max attachments (`5`). 3. Final per-file (`10 MB`) & aggregate (`25 MB`) limits. 4. All-or-nothing vs. partial attachment send. 5. Background upload continuation. 6. App-private copy for offline retry. 7. Target dimensions & quality. 8. Output format (`WebP`/`JPEG`). 9. Original-quality toggle. 10. Thumbnail cache TTL. 11. Uniform E2EE media model. 12. Media retention on delete/unmatch. 13. Export/save-to-gallery `Consent Centre` control. 14. Min SDK (`26`) & test-device matrix.
