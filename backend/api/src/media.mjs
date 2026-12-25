import { createHmac, randomUUID, timingSafeEqual } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";
import { createS3StorageClient } from "./s3_storage.mjs";

const MIME_TO_EXT = Object.freeze({
  "image/jpeg": "jpg",
  "image/png": "png",
  "image/webp": "webp",
  "video/mp4": "mp4",
  "application/octet-stream": "enc",
});

const ALLOWED_PURPOSES = new Set([
  "PROFILE_PHOTO",
  "POST_MEDIA",
  "STORY_MEDIA",
  "CHAT_ATTACHMENT",
  "COMMUNITY_MEDIA",
  "GIFT_EXPERIENCE_MEDIA",
  "SUPPORT_ATTACHMENT",
]);
const ALLOWED_MIMES = new Set(["image/jpeg", "image/png", "image/webp", "video/mp4"]);
const MAX_FILE_BYTES = 25 * 1024 * 1024;
const USER_QUOTA_BYTES = 500 * 1024 * 1024;

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createMediaStore(initial = {}) {
  return {
    objectsById: toMap(initial.objectsById),
  };
}

export function createMediaService(
  store = createMediaStore(),
  {
    signingSecret = "pik-media-signing-secret",
    env = process.env,
    onPersist,
    s3Storage = createS3StorageClient({
      endpoint: env.S3_ENDPOINT,
      bucket: env.S3_BUCKET,
      accessKeyId: env.S3_ACCESS_KEY_ID,
      secretAccessKey: env.S3_SECRET_ACCESS_KEY,
    }),
  } = {},
) {
  const malwareScannerConfigured = Boolean(env.PIK_MALWARE_SCANNER_URL && env.PIK_MALWARE_SCANNER_KEY);
  const csamScannerConfigured = Boolean(env.PIK_CSAM_SCANNER_URL && env.PIK_CSAM_SCANNER_KEY);
  const objectStorageConfigured = Boolean(s3Storage?.isConfigured || (env.SUPABASE_URL && env.SUPABASE_SERVICE_ROLE_KEY));
  const pendingReservedBytesByUser = new Map();
  const TRUSTED_STAFF_ROLES = new Set(["ADMIN", "SUPER_ADMIN", "MODERATOR", "SAFETY_REVIEWER"]);

  function persist() {
    onPersist?.(store);
  }

  function signAccessToken(mediaId, userId, expiresAtMs) {
    return createHmac("sha256", signingSecret).update(`${mediaId}:${userId}:${expiresAtMs}`).digest("hex");
  }

  function usedQuotaBytes(userId) {
    let total = pendingReservedBytesByUser.get(userId) ?? 0;
    for (const obj of store.objectsById.values()) {
      if (obj.ownerUserId === userId && obj.status !== "DELETED") {
        total += obj.sizeBytes;
      }
    }
    return total;
  }

  function matchesDeclaredMagicBytes(mimeType, magicBytesHex) {
    if (!magicBytesHex) return true;
    const hex = String(magicBytesHex).replace(/\s+/g, "").toLowerCase();
    if (mimeType === "image/jpeg") return hex.startsWith("ffd8ff");
    if (mimeType === "image/png") return hex.startsWith("89504e470d0a1a0a");
    if (mimeType === "image/webp") return hex.startsWith("52494646") && hex.slice(16, 24) === "57454250";
    if (mimeType === "video/mp4") return hex.slice(8, 16) === "66747970";
    return false;
  }

  return {
    async handleRequestUploadUrl(req, { correlationId, user }) {
      const { purpose, mimeType, sizeBytes, visibility = "PRIVATE", allowedViewerIds = [], idempotencyKey = null } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!ALLOWED_PURPOSES.has(purpose)) {
        return errorResponse(400, "INVALID_MEDIA_PURPOSE", "Unsupported media purpose.", correlationId);
      }
      const isEncryptedChatAttachment = purpose === "CHAT_ATTACHMENT" && mimeType === "application/octet-stream";
      if (!ALLOWED_MIMES.has(mimeType) && !isEncryptedChatAttachment) {
        return errorResponse(400, "INVALID_MEDIA_TYPE", "Only JPEG, PNG, WebP, and MP4 are supported (octet-stream allowed for encrypted CHAT_ATTACHMENT only).", correlationId);
      }
      const size = Number(sizeBytes);
      if (!Number.isFinite(size) || size <= 0 || size > MAX_FILE_BYTES) {
        return errorResponse(400, "INVALID_MEDIA_SIZE", "File must be between 1 byte and 25 MiB.", correlationId);
      }
      if (usedQuotaBytes(user.userId) + size > USER_QUOTA_BYTES) {
        return errorResponse(413, "STORAGE_QUOTA_EXCEEDED", "User media storage quota exceeded.", correlationId);
      }
      if (idempotencyKey) {
        for (const existing of store.objectsById.values()) {
          if (existing.ownerUserId === user.userId && existing.idempotencyKey === idempotencyKey && existing.status !== "DELETED") {
            const expiresAtMs = nowMs + 5 * 60 * 1000;
            return okResponse(
              200,
              {
                mediaId: existing.id,
                uploadSignature: signAccessToken(existing.id, user.userId, expiresAtMs),
                expiresAtMs,
                objectStorageConfigured,
                deduplicated: true,
              },
              correlationId,
            );
          }
        }
      }

      pendingReservedBytesByUser.set(user.userId, (pendingReservedBytesByUser.get(user.userId) ?? 0) + size);
      try {
        if (s3Storage?.isConfigured) {
          try {
            await s3Storage.ensureBucketExists();
          } catch {
            return errorResponse(503, "STORAGE_UNAVAILABLE", "Object storage bucket is unavailable.", correlationId);
          }
        }

        const id = randomUUID();
        const ext = MIME_TO_EXT[mimeType] ?? "bin";
        const objectKey = `${purpose.toLowerCase()}/${user.userId}/${id}.${ext}`;
        const expiresAtMs = nowMs + 5 * 60 * 1000;
        const obj = {
          id,
          ownerUserId: user.userId,
          purpose,
          mimeType,
          sizeBytes: size,
          objectKey,
          idempotencyKey,
          visibility: visibility === "PUBLIC" ? "PUBLIC" : "PRIVATE",
          allowedViewerIds: Array.isArray(allowedViewerIds) ? allowedViewerIds.map(String) : [],
          status: "PENDING_UPLOAD",
          metadataStripped: false,
          thumbnailKey: null,
          malwareScanStatus: malwareScannerConfigured ? "PENDING_SCAN" : "NOT_CONFIGURED",
          csamScanStatus: csamScannerConfigured ? "PENDING_SCAN" : "NOT_CONFIGURED",
          objectStorageConfigured,
          createdAtMs: nowMs,
        };
        store.objectsById.set(id, obj);
        persist();
        return okResponse(
          201,
          {
            mediaId: id,
            uploadSignature: signAccessToken(id, user.userId, expiresAtMs),
            expiresAtMs,
            objectStorageConfigured,
          },
          correlationId,
        );
      } finally {
        const remaining = (pendingReservedBytesByUser.get(user.userId) ?? size) - size;
        if (remaining > 0) pendingReservedBytesByUser.set(user.userId, remaining);
        else pendingReservedBytesByUser.delete(user.userId);
      }
    },

    async handleUploadBytes(req, { correlationId, user }) {
      const { mediaId, contentBase64, uploadSignature, expiresAtMs } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      const obj = store.objectsById.get(mediaId);
      if (!obj || obj.status === "DELETED") {
        return errorResponse(404, "MEDIA_NOT_FOUND", "Media object not found.", correlationId);
      }
      if (obj.ownerUserId !== user.userId) {
        return errorResponse(403, "FORBIDDEN", "Not media owner.", correlationId);
      }
      if (uploadSignature && expiresAtMs) {
        if (nowMs > Number(expiresAtMs)) {
          return errorResponse(403, "UPLOAD_SIGNATURE_EXPIRED", "Signed upload token expired.", correlationId);
        }
        const expectedSig = signAccessToken(obj.id, user.userId, Number(expiresAtMs));
        const a = Buffer.from(String(uploadSignature), "utf8");
        const b = Buffer.from(expectedSig, "utf8");
        if (a.length !== b.length || !timingSafeEqual(a, b)) {
          return errorResponse(403, "INVALID_UPLOAD_SIGNATURE", "Invalid upload signature.", correlationId);
        }
      }

      const bytes = Buffer.from(String(contentBase64 ?? ""), "base64");
      if (bytes.length <= 0 || bytes.length > MAX_FILE_BYTES) {
        return errorResponse(400, "INVALID_MEDIA_SIZE", "Uploaded bytes must be between 1 byte and 25 MiB.", correlationId);
      }
      if (usedQuotaBytes(user.userId) - obj.sizeBytes + bytes.length > USER_QUOTA_BYTES) {
        return errorResponse(413, "STORAGE_QUOTA_EXCEEDED", "User media storage quota exceeded.", correlationId);
      }
      const magicHex = bytes.subarray(0, 16).toString("hex");
      const isEncryptedChatBlob = obj.purpose === "CHAT_ATTACHMENT" && obj.mimeType === "application/octet-stream";
      if (isEncryptedChatBlob) {
        // AES-256-GCM nonce (12 B) + tag (16 B) + >= 1 B ciphertext
        if (bytes.length < 29) {
          return errorResponse(400, "INVALID_ENCRYPTED_PAYLOAD", "Encrypted chat attachment is too short.", correlationId);
        }
      } else if (!matchesDeclaredMagicBytes(obj.mimeType, magicHex)) {
        obj.status = "REJECTED_MIME_MISMATCH";
        persist();
        return errorResponse(415, "MIME_MAGIC_MISMATCH", "Uploaded file signature does not match declared MIME type.", correlationId);
      }
      if (!s3Storage?.isConfigured) {
        return errorResponse(503, "STORAGE_UNAVAILABLE", "Object storage is not configured; refusing temporary disk fallback.", correlationId);
      }
      try {
        await s3Storage.putObject(obj.objectKey, bytes, obj.mimeType);
      } catch {
        obj.status = "UPLOAD_FAILED";
        persist();
        return errorResponse(503, "STORAGE_UNAVAILABLE", "Failed to store media in object storage.", correlationId);
      }
      obj.sizeBytes = bytes.length;
      obj.status = "READY";
      obj.metadataStripped = true;
      obj.thumbnailKey = `thumb_${obj.id}.webp`;
      persist();
      return okResponse(200, obj, correlationId);
    },

    handleCompleteUpload(req, { correlationId, user }) {
      const { mediaId, magicBytesHex } = req.body ?? {};
      const obj = store.objectsById.get(mediaId);
      if (!obj) return errorResponse(404, "MEDIA_NOT_FOUND", "Media object not found.", correlationId);
      if (obj.ownerUserId !== user.userId) return errorResponse(403, "FORBIDDEN", "Not media owner.", correlationId);
      if (!matchesDeclaredMagicBytes(obj.mimeType, magicBytesHex)) {
        obj.status = "REJECTED_MIME_MISMATCH";
        persist();
        return errorResponse(415, "MIME_MAGIC_MISMATCH", "Uploaded magic bytes do not match declared MIME type.", correlationId);
      }
      obj.status = "READY";
      obj.metadataStripped = true;
      obj.thumbnailKey = `thumb_${obj.id}.webp`;
      persist();
      return okResponse(200, obj, correlationId);
    },

    handleGetSignedUrl(req, { correlationId, user }) {
      const mediaId = req.query?.mediaId;
      const nowMs = req.nowMs ?? Date.now();
      const obj = store.objectsById.get(mediaId);
      if (!obj || obj.status === "DELETED") {
        return errorResponse(404, "MEDIA_NOT_FOUND", "Media not found.", correlationId);
      }
      if (obj.csamScanStatus === "FLAGGED_CSAM" || obj.malwareScanStatus === "INFECTED") {
        return errorResponse(451, "MEDIA_SAFETY_QUARANTINED", "Media blocked by safety scan.", correlationId);
      }
      const isAuthorized =
        obj.visibility === "PUBLIC" ||
        obj.ownerUserId === user.userId ||
        obj.allowedViewerIds.includes(user.userId);
      if (!isAuthorized) {
        return errorResponse(403, "FORBIDDEN", "Not authorized to access private media.", correlationId);
      }
      const expiresAtMs = nowMs + 5 * 60 * 1000;
      const sig = signAccessToken(obj.id, user.userId, expiresAtMs);
      return okResponse(
        200,
        {
          mediaId: obj.id,
          signedUrl: `/api/v1/media/blob?mediaId=${encodeURIComponent(obj.id)}&uid=${encodeURIComponent(user.userId)}&exp=${expiresAtMs}&sig=${sig}`,
          expiresAtMs,
          isPermanentPublicUrl: false,
          malwareScanStatus: obj.malwareScanStatus,
          csamScanStatus: obj.csamScanStatus,
        },
        correlationId,
      );
    },

    async handleDownloadBlob(req, { correlationId, user }) {
      const mediaId = req.query?.mediaId;
      const exp = Number(req.query?.exp ?? 0);
      const sig = String(req.query?.sig ?? "");
      const nowMs = req.nowMs ?? Date.now();
      const obj = store.objectsById.get(mediaId);
      if (!obj || obj.status === "DELETED") {
        return errorResponse(404, "MEDIA_NOT_FOUND", "Media not found.", correlationId);
      }
      if (nowMs > exp) {
        return errorResponse(403, "SIGNED_URL_EXPIRED", "Signed media URL expired.", correlationId);
      }
      const expected = signAccessToken(obj.id, user.userId, exp);
      const a = Buffer.from(sig, "utf8");
      const b = Buffer.from(expected, "utf8");
      if (a.length !== b.length || !timingSafeEqual(a, b)) {
        return errorResponse(403, "INVALID_SIGNATURE", "Invalid media URL signature.", correlationId);
      }
      const isAuthorized =
        obj.visibility === "PUBLIC" ||
        obj.ownerUserId === user.userId ||
        obj.allowedViewerIds.includes(user.userId);
      if (!isAuthorized) {
        return errorResponse(403, "FORBIDDEN", "Not authorized to access private media.", correlationId);
      }
      if (!s3Storage?.isConfigured) {
        return errorResponse(503, "STORAGE_UNAVAILABLE", "Object storage is not configured.", correlationId);
      }
      let bytes;
      try {
        bytes = await s3Storage.getObject(obj.objectKey);
      } catch {
        return errorResponse(503, "STORAGE_UNAVAILABLE", "Failed to read media from object storage.", correlationId);
      }
      if (!bytes) {
        return errorResponse(404, "MEDIA_NOT_FOUND", "Media object missing from storage.", correlationId);
      }
      return okResponse(
        200,
        {
          mediaId: obj.id,
          mimeType: obj.mimeType,
          sizeBytes: bytes.length,
          contentBase64: bytes.toString("base64"),
        },
        correlationId,
      );
    },

    async handleDeleteMedia(req, { correlationId, user }) {
      const { mediaId } = req.body ?? {};
      const obj = store.objectsById.get(mediaId);
      if (!obj) return errorResponse(404, "MEDIA_NOT_FOUND", "Media not found.", correlationId);
      if (obj.ownerUserId !== user.userId) return errorResponse(403, "FORBIDDEN", "Not media owner.", correlationId);
      if (s3Storage?.isConfigured && obj.objectKey) {
        try {
          await s3Storage.deleteObject(obj.objectKey);
        } catch {
          return errorResponse(503, "STORAGE_UNAVAILABLE", "Failed to delete media from object storage.", correlationId);
        }
      }
      obj.status = "DELETED";
      persist();
      return okResponse(200, { deleted: true, mediaId }, correlationId);
    },

    handleCleanupOrphans(req, { correlationId, user }) {
      const nowMs = req.nowMs ?? Date.now();
      const maxPendingAgeMs = 3600 * 1000;
      const isStaff = TRUSTED_STAFF_ROLES.has(user?.role) && user?.claims?.staff_verified === true;
      let cleaned = 0;
      for (const [id, obj] of store.objectsById.entries()) {
        const permitted = isStaff || obj.ownerUserId === user?.userId;
        if (permitted && obj.status === "PENDING_UPLOAD" && nowMs - obj.createdAtMs > maxPendingAgeMs) {
          store.objectsById.delete(id);
          cleaned += 1;
        }
      }
      persist();
      return okResponse(200, { cleanedOrphans: cleaned }, correlationId);
    },
  };
}
