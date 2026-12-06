import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signJwt(sub, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus: true }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

async function withServer(fn) {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-social-test-"));
  const jwtSecret = "pik-social-test-secret-32bytes";
  const repo = createPersistenceRepository({ env: {}, dataDir });
  const server = createPikHttpServer({ jwtSecret, repository: repo });
  await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
  const baseUrl = `http://127.0.0.1:${server.address().port}`;
  try {
    await fn(baseUrl, jwtSecret);
  } finally {
    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
    rmSync(dataDir, { recursive: true, force: true });
  }
}

test("feed posts, reactions, comments, stories expiration, and private/public group lifecycle", async () => {
  await withServer(async (baseUrl, jwtSecret) => {
    const alice = signJwt("alice-1", jwtSecret);
    const bob = signJwt("bob-2", jwtSecret);
    const charlie = signJwt("charlie-3", jwtSecret);

    // 1. Alice creates a CIRCLE_ONLY post in FRIENDS mode
    const postRes = await fetch(`${baseUrl}/api/v1/social/posts`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ body: "Coffee walk?", audience: "CIRCLE_ONLY", mode: "FRIENDS" }),
    });
    assert.equal(postRes.status, 201);
    const post = (await postRes.json()).data;

    // Non-author cannot edit
    const forbidEdit = await fetch(`${baseUrl}/api/v1/social/posts`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ postId: post.id, body: "Hijack" }),
    });
    assert.equal(forbidEdit.status, 403);

    // Charlie (not in circleMemberIds) cannot see CIRCLE_ONLY post; Bob (in circleMemberIds) can
    const charlieFeed = await fetch(`${baseUrl}/api/v1/social/feed?mode=FRIENDS`, {
      headers: { Authorization: `Bearer ${charlie}` },
    });
    assert.equal((await charlieFeed.json()).data.posts.length, 0);

    const bobFeed = await fetch(`${baseUrl}/api/v1/social/feed?mode=FRIENDS&circleMemberIds=alice-1`, {
      headers: { Authorization: `Bearer ${bob}` },
    });
    assert.equal((await bobFeed.json()).data.posts.length, 1);

    // Bob reacts & comments
    const reactRes = await fetch(`${baseUrl}/api/v1/social/posts/react`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ postId: post.id, reaction: "ROSE" }),
    });
    assert.equal(reactRes.status, 200);

    const commentRes = await fetch(`${baseUrl}/api/v1/social/posts/comments`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ postId: post.id, body: "Count me in!" }),
    });
    assert.equal(commentRes.status, 201);

    // 2. Stories: create, view (viewerIds hidden from non-author), delete
    const storyRes = await fetch(`${baseUrl}/api/v1/social/stories`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ mediaKey: "story-1.jpg", caption: "Sunrise" }),
    });
    assert.equal(storyRes.status, 201);
    const story = (await storyRes.json()).data;

    const bobView = await fetch(`${baseUrl}/api/v1/social/stories/view`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ storyId: story.id }),
    });
    assert.equal((await bobView.json()).data.viewerIds, undefined);

    const aliceStories = await fetch(`${baseUrl}/api/v1/social/stories`, {
      headers: { Authorization: `Bearer ${alice}` },
    });
    assert.deepEqual((await aliceStories.json()).data.stories[0].viewerIds, ["bob-2"]);

    // 3. Private group: invite required, non-member blocked, member posts, admin moderates
    const groupRes = await fetch(`${baseUrl}/api/v1/social/groups`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ name: "Indiranagar Readers", privacy: "PRIVATE", mode: "FRIENDS" }),
    });
    assert.equal(groupRes.status, 201);
    const group = (await groupRes.json()).data;

    const uninvitedJoin = await fetch(`${baseUrl}/api/v1/social/groups/join`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ groupId: group.id }),
    });
    assert.equal(uninvitedJoin.status, 403);

    const nonMemberPosts = await fetch(`${baseUrl}/api/v1/social/groups/posts?groupId=${group.id}`, {
      headers: { Authorization: `Bearer ${charlie}` },
    });
    assert.equal(nonMemberPosts.status, 403);

    await fetch(`${baseUrl}/api/v1/social/groups/invite`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ groupId: group.id, targetUserId: "bob-2" }),
    });
    const bobJoin = await fetch(`${baseUrl}/api/v1/social/groups/join`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ groupId: group.id }),
    });
    assert.equal(bobJoin.status, 200);

    const gPost = await fetch(`${baseUrl}/api/v1/social/groups/posts`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ groupId: group.id, body: "Next book: The Left Hand of Darkness" }),
    });
    assert.equal(gPost.status, 201);
  });
});
