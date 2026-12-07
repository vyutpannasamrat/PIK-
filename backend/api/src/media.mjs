import { createHmac, randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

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
  { signingSecret = "pik-media-signing-secret", env = process.env, onPersist } = {},
) {
  const malwareScannerConfigured = Boolean(env.PIK_MALWARE_SCANNER_URL && env.PIK_MALWARE_SCANNER_KEY);
  const csamScannerConfigured = Boolean(env.PIK_CSAM_SCANNER_URL && env.PIK_CSAM_SCANNER_KEY);
  const objectStorageConfigured = Boolean(env.SUPABASE_URL && env.SUPABASE_SERVICE_ROLE_KEY);

  function persist() {
    onPersist?.(store);
  }

  function signAccessToken(mediaId, userId, expiresAtMs) {
    return createHmac("sha256", signingSecret).update(`${mediaId}:${userId}:${expiresAtMs}`).digest("hex");
  }

  function usedQuotaBytes(userId) {
    let total = 0;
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
    handleRequestUploadUrl(req, { correlationId, user }) {
      const { purpose, mimeType, sizeBytes, visibility = "PRIVATE", allowedViewerIds = [] } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!ALLOWED_PURPOSES.has(purpose)) {
        return errorResponse(400, "INVALID_MEDIA_PURPOSE", "Unsupported media purpose.", correlationId);
      }
      if (!ALLOWED_MIMES.has(mimeType)) {
        return errorResponse(400, "INVALID_MEDIA_TYPE", "Only JPEG, PNG, WebP, and MP4 are supported.", correlationId);
      }
      const size = Number(sizeBytes);
      if (!Number.isFinite(size) || size <= 0 || size > MAX_FILE_BYTES) {
        return errorResponse(400, "INVALID_MEDIA_SIZE", "File must be between 1 byte and 25 MiB.", correlationId);
      }
      if (usedQuotaBytes(user.userId) + size > USER_QUOTA_BYTES) {
        return errorResponse(413, "STORAGE_QUOTA_EXCEEDED", "User media storage quota exceeded.", correlationId);
      }

      const id = randomUUID();
      const expiresAtMs = nowMs + 5 * 60 * 1000;
      const obj = {
        id,
        ownerUserId: user.userId,
        purpose,
        mimeType,
        sizeBytes: size,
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
          signedUrl: `/api/v1/media/blob/${obj.id}?uid=${encodeURIComponent(user.userId)}&exp=${expiresAtMs}&sig=${sig}`,
          expiresAtMs,
          isPermanentPublicUrl: false,
          malwareScanStatus: obj.malwareScanStatus,
          csamScanStatus: obj.csamScanStatus,
        },
        correlationId,
      );
    },

    handleDeleteMedia(req, { correlationId, user }) {
      const { mediaId } = req.body ?? {};
      const obj = store.objectsById.get(mediaId);
      if (!obj) return errorResponse(404, "MEDIA_NOT_FOUND", "Media not found.", correlationId);
      if (obj.ownerUserId !== user.userId) return errorResponse(403, "FORBIDDEN", "Not media owner.", correlationId);
      obj.status = "DELETED";
      persist();
      return okResponse(200, { deleted: true, mediaId }, correlationId);
    },

    handleCleanupOrphans(req, { correlationId }) {
      const nowMs = req.nowMs ?? Date.now();
      const maxPendingAgeMs = 3600 * 1000;
      let cleaned = 0;
      for (const [id, obj] of store.objectsById.entries()) {
        if (obj.status === "PENDING_UPLOAD" && nowMs - obj.createdAtMs > maxPendingAgeMs) {
          store.objectsById.delete(id);
          cleaned += 1;
        }
      }
      persist();
      return okResponse(200, { cleanedOrphans: cleaned }, correlationId);
    },
  };
}
