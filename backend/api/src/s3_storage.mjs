import { createHash, createHmac } from "node:crypto";

const SAFE_OBJECT_KEY_RE = /^[a-zA-Z0-9/_-]+(\.[a-z0-9]{1,8})?$/;

function sha256Hex(data) {
  return createHash("sha256").update(data).digest("hex");
}

function hmacSha256(key, data) {
  return createHmac("sha256", key).update(data).digest();
}

function validateObjectKey(key) {
  const clean = String(key ?? "");
  if (!clean || clean.startsWith("/") || clean.includes("..") || !SAFE_OBJECT_KEY_RE.test(clean)) {
    throw new Error("INVALID_OBJECT_KEY: Unsafe object key.");
  }
  return clean;
}

/**
 * Zero-dependency S3-compatible (MinIO / AWS S3 / R2) HTTP client using AWS Signature V4.
 * Never logs credentials and enforces bounded timeouts + single transient retry on idempotent reads/heads.
 */
export function createS3StorageClient({
  endpoint,
  bucket,
  accessKeyId,
  secretAccessKey,
  region = "us-east-1",
  fetchImpl = fetch,
  timeoutMs = 15_000,
} = {}) {
  const configured = Boolean(endpoint && bucket && accessKeyId && secretAccessKey);
  const normalizedEndpoint = String(endpoint ?? "").replace(/\/+$/, "");

  async function signedRequest(method, pathSuffix, { body = Buffer.alloc(0), contentType = null, allowTransientRetry = false } = {}) {
    if (!configured) {
      throw new Error("STORAGE_UNAVAILABLE: S3/MinIO storage credentials are not configured.");
    }
    const url = new URL(`${normalizedEndpoint}${pathSuffix}`);
    const now = new Date();
    const amzDate = now.toISOString().replace(/[:-]|\.\d{3}/g, "");
    const dateStamp = amzDate.slice(0, 8);
    const payloadHash = sha256Hex(body);

    const headers = {
      host: url.host,
      "x-amz-content-sha256": payloadHash,
      "x-amz-date": amzDate,
    };
    if (contentType) headers["content-type"] = contentType;

    const signedHeaderKeys = Object.keys(headers).sort();
    const canonicalHeaders = signedHeaderKeys.map((k) => `${k}:${headers[k]}\n`).join("");
    const signedHeaders = signedHeaderKeys.join(";");
    const canonicalRequest = [
      method,
      url.pathname,
      url.searchParams.toString(),
      canonicalHeaders,
      signedHeaders,
      payloadHash,
    ].join("\n");

    const credentialScope = `${dateStamp}/${region}/s3/aws4_request`;
    const stringToSign = ["AWS4-HMAC-SHA256", amzDate, credentialScope, sha256Hex(canonicalRequest)].join("\n");
    const kDate = hmacSha256(`AWS4${secretAccessKey}`, dateStamp);
    const kRegion = hmacSha256(kDate, region);
    const kService = hmacSha256(kRegion, "s3");
    const kSigning = hmacSha256(kService, "aws4_request");
    const signature = createHmac("sha256", kSigning).update(stringToSign).digest("hex");

    const requestHeaders = {
      ...headers,
      Authorization: `AWS4-HMAC-SHA256 Credential=${accessKeyId}/${credentialScope}, SignedHeaders=${signedHeaders}, Signature=${signature}`,
    };

    const execute = () =>
      fetchImpl(url.toString(), {
        method,
        headers: requestHeaders,
        body: method === "GET" || method === "HEAD" || method === "DELETE" ? undefined : body,
        signal: AbortSignal.timeout(timeoutMs),
      });

    let res = await execute();
    if (allowTransientRetry && (res.status === 502 || res.status === 503 || res.status === 504)) {
      res = await execute();
    }
    return res;
  }

  return {
    isConfigured: configured,
    endpoint: normalizedEndpoint,
    bucket,
    validateObjectKey,

    async ensureBucketExists() {
      const headRes = await signedRequest("HEAD", `/${bucket}`, { allowTransientRetry: true });
      if (headRes.ok) return { ready: true, created: false };
      if (headRes.status !== 404) {
        throw new Error(`STORAGE_BUCKET_CHECK_FAILED_${headRes.status}`);
      }
      const putRes = await signedRequest("PUT", `/${bucket}`);
      if (!putRes.ok && putRes.status !== 409) {
        throw new Error(`STORAGE_BUCKET_INIT_FAILED_${putRes.status}`);
      }
      return { ready: true, created: true };
    },

    async putObject(objectKey, bytes, contentType) {
      const key = validateObjectKey(objectKey);
      const buf = Buffer.isBuffer(bytes) ? bytes : Buffer.from(bytes);
      const res = await signedRequest("PUT", `/${bucket}/${key}`, {
        body: buf,
        contentType,
      });
      if (!res.ok) {
        throw new Error(`STORAGE_PUT_FAILED_${res.status}`);
      }
      return { bucket, key, sizeBytes: buf.length };
    },

    async getObject(objectKey) {
      const key = validateObjectKey(objectKey);
      const res = await signedRequest("GET", `/${bucket}/${key}`, { allowTransientRetry: true });
      if (res.status === 404) return null;
      if (!res.ok) {
        throw new Error(`STORAGE_GET_FAILED_${res.status}`);
      }
      const arrayBuf = await res.arrayBuffer();
      return Buffer.from(arrayBuf);
    },

    async deleteObject(objectKey) {
      const key = validateObjectKey(objectKey);
      const res = await signedRequest("DELETE", `/${bucket}/${key}`);
      if (!res.ok && res.status !== 204 && res.status !== 404) {
        throw new Error(`STORAGE_DELETE_FAILED_${res.status}`);
      }
      return { deleted: true, key };
    },
  };
}
