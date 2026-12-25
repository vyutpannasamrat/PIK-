import assert from "node:assert/strict";
import test from "node:test";
import { createMediaService, createMediaStore } from "../src/media.mjs";
import { resolveEnvironmentConfig, validateDeploymentConfig } from "../src/observability_resilience.mjs";
import { createS3StorageClient } from "../src/s3_storage.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function createMockMinioFetch({ failPut = false, bucketInitiallyMissing = true } = {}) {
  const buckets = new Set(bucketInitiallyMissing ? [] : ["pik-media"]);
  const objects = new Map();
  const loggedAuthHeaders = [];

  const fetchImpl = async (urlStr, opts = {}) => {
    const url = new URL(urlStr);
    const parts = url.pathname.split("/").filter(Boolean);
    const bucket = parts[0];
    const key = parts.slice(1).join("/");
    const method = (opts.method ?? "GET").toUpperCase();
    if (opts.headers?.Authorization) {
      loggedAuthHeaders.push(opts.headers.Authorization);
    }

    if (!key) {
      if (method === "HEAD") {
        return { ok: buckets.has(bucket), status: buckets.has(bucket) ? 200 : 404 };
      }
      if (method === "PUT") {
        buckets.add(bucket);
        return { ok: true, status: 200 };
      }
    }

    if (method === "PUT") {
      if (failPut) return { ok: false, status: 503 };
      objects.set(`${bucket}/${key}`, Buffer.from(opts.body));
      return { ok: true, status: 200 };
    }
    if (method === "GET") {
      const data = objects.get(`${bucket}/${key}`);
      if (!data) return { ok: false, status: 404 };
      return {
        ok: true,
        status: 200,
        arrayBuffer: async () => data.buffer.slice(data.byteOffset, data.byteOffset + data.byteLength),
      };
    }
    if (method === "DELETE") {
      objects.delete(`${bucket}/${key}`);
      return { ok: true, status: 204 };
    }
    return { ok: false, status: 400 };
  };

  return { fetchImpl, buckets, objects, loggedAuthHeaders };
}

test("MinIO S3 adapter connects, initializes bucket, puts/gets/deletes, and blocks path traversal", async () => {
  const { fetchImpl, buckets, objects } = createMockMinioFetch({ bucketInitiallyMissing: true });
  const s3 = createS3StorageClient({
    endpoint: "http://minio:9000",
    bucket: "pik-media",
    accessKeyId: "minio-test-key",
    secretAccessKey: "minio-test-secret",
    fetchImpl,
  });

  const init = await s3.ensureBucketExists();
  assert.equal(init.ready, true);
  assert.equal(init.created, true);
  assert.ok(buckets.has("pik-media"));

  await s3.putObject("profile_photo/u1/img1.jpg", Buffer.from([0xff, 0xd8, 0xff, 0xe0]), "image/jpeg");
  assert.equal(objects.size, 1);

  const fetched = await s3.getObject("profile_photo/u1/img1.jpg");
  assert.deepEqual(fetched, Buffer.from([0xff, 0xd8, 0xff, 0xe0]));

  await s3.deleteObject("profile_photo/u1/img1.jpg");
  assert.equal(objects.size, 0);

  await assert.rejects(() => s3.putObject("../../etc/passwd", Buffer.from("x"), "text/plain"), /INVALID_OBJECT_KEY/);
});

test("MinIO media lifecycle: authorized upload/retrieve/delete, MIME/size/auth checks, and outage failure without orphan READY metadata", async () => {
  const { fetchImpl, objects } = createMockMinioFetch({ bucketInitiallyMissing: false });
  const s3 = createS3StorageClient({
    endpoint: "http://minio:9000",
    bucket: "pik-media",
    accessKeyId: "minio-test-key",
    secretAccessKey: "minio-test-secret",
    fetchImpl,
  });
  const store = createMediaStore();
  const media = createMediaService(store, { s3Storage: s3, signingSecret: "test-media-secret" });

  // 1. Authorized upload URL + binary upload (valid JPEG magic bytes)
  const reqUrl = await media.handleRequestUploadUrl(
    { body: { purpose: "PROFILE_PHOTO", mimeType: "image/jpeg", sizeBytes: 4, visibility: "PRIVATE" } },
    { correlationId: "m1", user: { userId: "owner-1" } },
  );
  assert.equal(reqUrl.status, 201);
  const { mediaId, uploadSignature, expiresAtMs } = reqUrl.body.data;

  const validJpegB64 = Buffer.from([0xff, 0xd8, 0xff, 0xe0, 0x00, 0x10]).toString("base64");
  const uploaded = await media.handleUploadBytes(
    { body: { mediaId, contentBase64: validJpegB64, uploadSignature, expiresAtMs } },
    { correlationId: "m2", user: { userId: "owner-1" } },
  );
  assert.equal(uploaded.status, 200);
  assert.equal(uploaded.body.data.status, "READY");
  assert.equal(objects.size, 1);

  // 2. Unauthorized user cannot get signed URL or download private media
  const unauthSigned = media.handleGetSignedUrl(
    { query: { mediaId } },
    { correlationId: "m3", user: { userId: "stranger-2" } },
  );
  assert.equal(unauthSigned.status, 403);

  // 3. Authorized owner gets signed URL and retrieves bytes
  const ownerSigned = media.handleGetSignedUrl(
    { query: { mediaId } },
    { correlationId: "m4", user: { userId: "owner-1" } },
  );
  assert.equal(ownerSigned.status, 200);
  const parsedUrl = new URL(`http://local${ownerSigned.body.data.signedUrl}`);
  const blobRes = await media.handleDownloadBlob(
    {
      query: {
        mediaId,
        exp: parsedUrl.searchParams.get("exp"),
        sig: parsedUrl.searchParams.get("sig"),
      },
    },
    { correlationId: "m5", user: { userId: "owner-1" } },
  );
  assert.equal(blobRes.status, 200);
  assert.equal(blobRes.body.data.contentBase64, validJpegB64);

  // 4. Invalid MIME signature rejected (e.g. PNG bytes uploaded as JPEG)
  const badUrl = await media.handleRequestUploadUrl(
    { body: { purpose: "CHAT_ATTACHMENT", mimeType: "image/jpeg", sizeBytes: 10 } },
    { correlationId: "m6", user: { userId: "owner-1" } },
  );
  const fakePngB64 = Buffer.from([0x89, 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a]).toString("base64");
  const badUpload = await media.handleUploadBytes(
    {
      body: {
        mediaId: badUrl.body.data.mediaId,
        contentBase64: fakePngB64,
        uploadSignature: badUrl.body.data.uploadSignature,
        expiresAtMs: badUrl.body.data.expiresAtMs,
      },
    },
    { correlationId: "m7", user: { userId: "owner-1" } },
  );
  assert.equal(badUpload.status, 415);

  // 5. Oversized upload rejected
  const oversized = await media.handleRequestUploadUrl(
    { body: { purpose: "POST_MEDIA", mimeType: "image/jpeg", sizeBytes: 30 * 1024 * 1024 } },
    { correlationId: "m8", user: { userId: "owner-1" } },
  );
  assert.equal(oversized.status, 400);

  // 6. Object deletion removes both MinIO object and metadata
  const deleted = await media.handleDeleteMedia(
    { body: { mediaId } },
    { correlationId: "m9", user: { userId: "owner-1" } },
  );
  assert.equal(deleted.status, 200);
  assert.equal(objects.size, 0);

  // 7. Storage outage returns 503 and does not mark metadata READY
  const outageMock = createMockMinioFetch({ failPut: true, bucketInitiallyMissing: false });
  const outageS3 = createS3StorageClient({
    endpoint: "http://minio:9000",
    bucket: "pik-media",
    accessKeyId: "minio-test-key",
    secretAccessKey: "minio-test-secret",
    fetchImpl: outageMock.fetchImpl,
  });
  const outageStore = createMediaStore();
  const outageMedia = createMediaService(outageStore, { s3Storage: outageS3 });
  const outReq = await outageMedia.handleRequestUploadUrl(
    { body: { purpose: "STORY_MEDIA", mimeType: "image/jpeg", sizeBytes: 6 } },
    { correlationId: "m10", user: { userId: "owner-1" } },
  );
  const outPut = await outageMedia.handleUploadBytes(
    { body: { mediaId: outReq.body.data.mediaId, contentBase64: validJpegB64 } },
    { correlationId: "m11", user: { userId: "owner-1" } },
  );
  assert.equal(outPut.status, 503);
  assert.equal(outageStore.objectsById.get(outReq.body.data.mediaId).status, "UPLOAD_FAILED");
});

test("TURN deferral: empty TURN accepted in college_pilot, no fake credentials, production rejects missing TURN", () => {
  const pilotEnv = {
    PIK_ENV: "local",
    PIK_DEPLOYMENT_MODE: "college_pilot",
    PIK_PILOT_ELIGIBILITY_PROCESS: "college_email_allowlist_and_18plus_dob",
    S3_ENDPOINT: "http://minio:9000",
    S3_BUCKET: "pik-media",
    S3_ACCESS_KEY_ID: "minio-user",
    S3_SECRET_ACCESS_KEY: "minio-pass",
    TURN_SERVER_URL: "",
    TURN_USERNAME: "",
    TURN_CREDENTIAL: "",
  };
  const cfg = validateDeploymentConfig(pilotEnv);
  assert.equal(cfg.turnConfigured, false);
  assert.equal(cfg.turnStatus, "DEFERRED");
  assert.equal(cfg.s3Configured, true);

  assert.throws(
    () =>
      validateDeploymentConfig({
        PIK_ENV: "production",
        PIK_DEPLOYMENT_MODE: "standard",
        SMS_OTP_PROVIDER: "twilio",
        SMS_OTP_API_KEY: "k",
        KYC_PROVIDER_API_KEY: "k",
      }),
    /PRODUCTION_TURN_NOT_CONFIGURED/,
  );

  const server = createPikHttpServer({ env: pilotEnv });
  assert.ok(server);
  assert.equal(resolveEnvironmentConfig(pilotEnv).turnConfigured, false);
});

test("CHAT_ATTACHMENT accepts E2EE application/octet-stream (>=29B) while PROFILE_PHOTO rejects it", async () => {
  const { fetchImpl } = createMockMinioFetch({ bucketInitiallyMissing: false });
  const s3 = createS3StorageClient({
    endpoint: "http://minio:9000",
    bucket: "pik-media",
    accessKeyId: "minio-test-key",
    secretAccessKey: "minio-test-secret",
    fetchImpl,
  });
  const media = createMediaService(createMediaStore(), { s3Storage: s3, signingSecret: "test-media-secret" });

  const deniedProfile = await media.handleRequestUploadUrl(
    { body: { purpose: "PROFILE_PHOTO", mimeType: "application/octet-stream", sizeBytes: 64 } },
    { correlationId: "e2ee-1", user: { userId: "u1" } },
  );
  assert.equal(deniedProfile.status, 400);

  const authz = await media.handleRequestUploadUrl(
    { body: { purpose: "CHAT_ATTACHMENT", mimeType: "application/octet-stream", sizeBytes: 48 } },
    { correlationId: "e2ee-2", user: { userId: "u1" } },
  );
  assert.equal(authz.status, 201);

  const shortFail = await media.handleUploadBytes(
    { body: { mediaId: authz.body.data.mediaId, contentBase64: Buffer.alloc(10).toString("base64") } },
    { correlationId: "e2ee-3", user: { userId: "u1" } },
  );
  assert.equal(shortFail.status, 400);

  const okBlob = await media.handleUploadBytes(
    {
      body: {
        mediaId: authz.body.data.mediaId,
        contentBase64: Buffer.alloc(48, 0xaa).toString("base64"),
        uploadSignature: authz.body.data.uploadSignature,
        expiresAtMs: authz.body.data.expiresAtMs,
      },
    },
    { correlationId: "e2ee-4", user: { userId: "u1" } },
  );
  assert.equal(okBlob.status, 200);
  assert.equal(okBlob.body.data.status, "READY");
  assert.ok(okBlob.body.data.objectKey.endsWith(".enc"));
});
