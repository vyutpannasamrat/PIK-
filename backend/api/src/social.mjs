import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

const VALID_MODES = new Set(["FRIENDS", "DATING", "CASUAL"]);
const VALID_AUDIENCES = new Set(["PUBLIC", "CIRCLE_ONLY"]);
const VALID_REACTIONS = new Set(["HAPPY", "SAD", "ROSE", "ANGRY"]);

function toMap(value) {
  if (value instanceof Map) return value;
  if (Array.isArray(value)) return new Map(value);
  return new Map();
}

export function createSocialStore(initial = {}) {
  return {
    postsById: toMap(initial.postsById),
    commentsByPostId: toMap(initial.commentsByPostId),
    storiesById: toMap(initial.storiesById),
    groupsById: toMap(initial.groupsById),
    groupPostsByGroupId: toMap(initial.groupPostsByGroupId),
    savedPostsByUserId: toMap(initial.savedPostsByUserId),
    followingByUserId: toMap(initial.followingByUserId),
    reports: Array.isArray(initial.reports) ? [...initial.reports] : [],
  };
}

export function createSocialService(
  store = createSocialStore(),
  { onPersist, isBlockedBetween } = {},
) {
  function persist() {
    onPersist?.(store);
  }

  function canViewPost(post, viewerUserId, circleMemberIds = new Set(), mode = post.mode) {
    if (post.mode !== mode) return false;
    if (isBlockedBetween?.(viewerUserId, post.authorId)) return false;
    if (post.audience === "CIRCLE_ONLY" && post.authorId !== viewerUserId && !circleMemberIds.has(post.authorId)) {
      return false;
    }
    return true;
  }

  return {
    handleCreatePost(req, { correlationId, user }) {
      if (!user.ageEligible18Plus) {
        return errorResponse(403, "AGE_18_REQUIRED", "Verified 18+ eligibility required.", correlationId);
      }
      const { body = "", mediaKeys = [], audience = "PUBLIC", mode = "FRIENDS", allowSharing = true } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!String(body).trim() && (!Array.isArray(mediaKeys) || mediaKeys.length === 0)) {
        return errorResponse(400, "VALIDATION_ERROR", "Post body or mediaKeys required.", correlationId);
      }
      if (!VALID_MODES.has(mode) || !VALID_AUDIENCES.has(audience)) {
        return errorResponse(400, "VALIDATION_ERROR", "Invalid mode or audience.", correlationId);
      }
      const post = {
        id: randomUUID(),
        authorId: user.userId,
        mode,
        audience,
        body: String(body).trim(),
        mediaKeys: Array.isArray(mediaKeys) ? mediaKeys.map(String) : [],
        allowSharing: Boolean(allowSharing),
        reactionsByUser: {},
        createdAt: new Date(nowMs).toISOString(),
        updatedAt: new Date(nowMs).toISOString(),
      };
      store.postsById.set(post.id, post);
      store.commentsByPostId.set(post.id, []);
      persist();
      return okResponse(201, post, correlationId);
    },

    handleEditPost(req, { correlationId, user }) {
      const { postId, body, audience } = req.body ?? {};
      const post = store.postsById.get(postId);
      if (!post) return errorResponse(404, "POST_NOT_FOUND", "Post not found.", correlationId);
      if (post.authorId !== user.userId) return errorResponse(403, "FORBIDDEN", "Only author can edit post.", correlationId);
      if (body !== undefined) post.body = String(body).trim();
      if (audience !== undefined) {
        if (!VALID_AUDIENCES.has(audience)) return errorResponse(400, "INVALID_AUDIENCE", "Invalid audience.", correlationId);
        post.audience = audience;
      }
      post.updatedAt = new Date(req.nowMs ?? Date.now()).toISOString();
      persist();
      return okResponse(200, post, correlationId);
    },

    handleDeletePost(req, { correlationId, user }) {
      const { postId } = req.body ?? {};
      const post = store.postsById.get(postId);
      if (!post) return errorResponse(404, "POST_NOT_FOUND", "Post not found.", correlationId);
      if (post.authorId !== user.userId) return errorResponse(403, "FORBIDDEN", "Only author can delete post.", correlationId);
      store.postsById.delete(postId);
      store.commentsByPostId.delete(postId);
      persist();
      return okResponse(200, { deleted: true, postId }, correlationId);
    },

    handleGetFeed(req, { correlationId, user }) {
      const mode = req.query?.mode ?? "FRIENDS";
      if (!VALID_MODES.has(mode)) return errorResponse(400, "INVALID_MODE", "Invalid mode.", correlationId);
      const circleMemberIds = new Set(
        String(req.query?.circleMemberIds ?? "")
          .split(",")
          .map((s) => s.trim())
          .filter(Boolean),
      );
      const limit = Math.min(Math.max(Number(req.query?.limit ?? 50) || 50, 1), 100);
      const offset = Math.max(Number(req.query?.offset ?? 0) || 0, 0);
      const matching = [...store.postsById.values()]
        .filter((p) => canViewPost(p, user.userId, circleMemberIds, mode))
        .map((p) => ({
          ...p,
          comments: store.commentsByPostId.get(p.id) ?? [],
        }));
      const posts = matching.slice(offset, offset + limit);
      return okResponse(200, { mode, posts, hasMore: offset + posts.length < matching.length }, correlationId);
    },

    handleReactPost(req, { correlationId, user }) {
      const { postId, reaction } = req.body ?? {};
      const post = store.postsById.get(postId);
      if (!post) return errorResponse(404, "POST_NOT_FOUND", "Post not found.", correlationId);
      if (isBlockedBetween?.(user.userId, post.authorId)) {
        return errorResponse(403, "USER_BLOCKED", "Interaction blocked.", correlationId);
      }
      if (!VALID_REACTIONS.has(reaction)) {
        return errorResponse(400, "INVALID_REACTION", "Reaction must be HAPPY, SAD, ROSE, or ANGRY.", correlationId);
      }
      post.reactionsByUser[user.userId] = reaction;
      persist();
      return okResponse(200, post, correlationId);
    },

    handleAddComment(req, { correlationId, user }) {
      const { postId, body, parentCommentId = null } = req.body ?? {};
      const post = store.postsById.get(postId);
      if (!post) return errorResponse(404, "POST_NOT_FOUND", "Post not found.", correlationId);
      if (isBlockedBetween?.(user.userId, post.authorId)) {
        return errorResponse(403, "USER_BLOCKED", "Interaction blocked.", correlationId);
      }
      if (!String(body ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Comment body is required.", correlationId);
      }
      const comment = {
        id: randomUUID(),
        postId,
        authorId: user.userId,
        parentCommentId,
        body: String(body).trim(),
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      const list = store.commentsByPostId.get(postId) ?? [];
      list.push(comment);
      store.commentsByPostId.set(postId, list);
      persist();
      return okResponse(201, comment, correlationId);
    },

    handleCreateStory(req, { correlationId, user }) {
      const { mediaKey, caption = "", audience = "PUBLIC", ttlHours = 24 } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!mediaKey || !VALID_AUDIENCES.has(audience)) {
        return errorResponse(400, "VALIDATION_ERROR", "mediaKey and valid audience required.", correlationId);
      }
      const story = {
        id: randomUUID(),
        authorId: user.userId,
        mediaKey: String(mediaKey),
        caption: String(caption).trim(),
        audience,
        viewerIds: [],
        createdAt: new Date(nowMs).toISOString(),
        expiresAtMs: nowMs + Math.max(1, Number(ttlHours)) * 3600 * 1000,
      };
      store.storiesById.set(story.id, story);
      persist();
      return okResponse(201, story, correlationId);
    },

    handleListStories(req, { correlationId, user }) {
      const nowMs = req.nowMs ?? Date.now();
      const circleMemberIds = new Set(
        String(req.query?.circleMemberIds ?? "")
          .split(",")
          .map((s) => s.trim())
          .filter(Boolean),
      );
      const limit = Math.min(Math.max(Number(req.query?.limit ?? 50) || 50, 1), 100);
      const matchingStories = [...store.storiesById.values()]
        .filter((s) => {
          if (s.expiresAtMs <= nowMs) return false;
          if (isBlockedBetween?.(user.userId, s.authorId)) return false;
          if (s.audience === "CIRCLE_ONLY" && s.authorId !== user.userId && !circleMemberIds.has(s.authorId)) {
            return false;
          }
          return true;
        })
        .map((s) => ({
          ...s,
          viewerIds: s.authorId === user.userId ? s.viewerIds : undefined,
        }));
      const stories = matchingStories.slice(0, limit);
      return okResponse(200, { stories, hasMore: matchingStories.length > stories.length }, correlationId);
    },

    handleViewStory(req, { correlationId, user }) {
      const { storyId } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      const story = store.storiesById.get(storyId);
      if (!story || story.expiresAtMs <= nowMs) {
        return errorResponse(404, "STORY_NOT_FOUND", "Story not found or expired.", correlationId);
      }
      if (isBlockedBetween?.(user.userId, story.authorId)) {
        return errorResponse(403, "USER_BLOCKED", "Blocked.", correlationId);
      }
      if (story.authorId !== user.userId && !story.viewerIds.includes(user.userId)) {
        story.viewerIds.push(user.userId);
        persist();
      }
      return okResponse(
        200,
        {
          storyId: story.id,
          viewerIds: story.authorId === user.userId ? story.viewerIds : undefined,
        },
        correlationId,
      );
    },

    handleDeleteStory(req, { correlationId, user }) {
      const { storyId } = req.body ?? {};
      const story = store.storiesById.get(storyId);
      if (!story) return errorResponse(404, "STORY_NOT_FOUND", "Story not found.", correlationId);
      if (story.authorId !== user.userId) return errorResponse(403, "FORBIDDEN", "Only author can delete story.", correlationId);
      store.storiesById.delete(storyId);
      persist();
      return okResponse(200, { deleted: true, storyId }, correlationId);
    },

    handleCreateGroup(req, { correlationId, user }) {
      const { name, description = "", privacy = "PUBLIC", mode = "FRIENDS" } = req.body ?? {};
      const nowMs = req.nowMs ?? Date.now();
      if (!String(name ?? "").trim() || !VALID_MODES.has(mode) || (privacy !== "PUBLIC" && privacy !== "PRIVATE")) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid name, mode, and privacy (PUBLIC/PRIVATE) required.", correlationId);
      }
      const group = {
        id: randomUUID(),
        name: String(name).trim(),
        description: String(description).trim(),
        privacy,
        mode,
        creatorId: user.userId,
        membersByUserId: { [user.userId]: "ADMIN" },
        invitedUserIds: [],
        bannedUserIds: [],
        createdAt: new Date(nowMs).toISOString(),
      };
      store.groupsById.set(group.id, group);
      store.groupPostsByGroupId.set(group.id, []);
      persist();
      return okResponse(201, group, correlationId);
    },

    handleListGroups(_req, { correlationId, user }) {
      const groups = [...store.groupsById.values()].filter(
        (g) => g.privacy === "PUBLIC" || Boolean(g.membersByUserId[user.userId]),
      );
      return okResponse(200, { groups }, correlationId);
    },

    handleJoinGroup(req, { correlationId, user }) {
      const { groupId } = req.body ?? {};
      const group = store.groupsById.get(groupId);
      if (!group) return errorResponse(404, "GROUP_NOT_FOUND", "Group not found.", correlationId);
      if (group.bannedUserIds.includes(user.userId)) {
        return errorResponse(403, "GROUP_BANNED", "You are banned from this group.", correlationId);
      }
      if (group.privacy === "PRIVATE" && !group.invitedUserIds.includes(user.userId)) {
        return errorResponse(403, "INVITATION_REQUIRED", "Private group requires an invitation.", correlationId);
      }
      group.membersByUserId[user.userId] = group.membersByUserId[user.userId] ?? "MEMBER";
      group.invitedUserIds = group.invitedUserIds.filter((id) => id !== user.userId);
      persist();
      return okResponse(200, group, correlationId);
    },

    handleLeaveGroup(req, { correlationId, user }) {
      const { groupId } = req.body ?? {};
      const group = store.groupsById.get(groupId);
      if (!group) return errorResponse(404, "GROUP_NOT_FOUND", "Group not found.", correlationId);
      delete group.membersByUserId[user.userId];
      persist();
      return okResponse(200, group, correlationId);
    },

    handleInviteToGroup(req, { correlationId, user }) {
      const { groupId, targetUserId } = req.body ?? {};
      const group = store.groupsById.get(groupId);
      if (!group) return errorResponse(404, "GROUP_NOT_FOUND", "Group not found.", correlationId);
      const role = group.membersByUserId[user.userId];
      if (role !== "ADMIN" && role !== "MODERATOR") {
        return errorResponse(403, "FORBIDDEN", "Group admin or moderator required.", correlationId);
      }
      if (!group.invitedUserIds.includes(targetUserId)) {
        group.invitedUserIds.push(targetUserId);
      }
      persist();
      return okResponse(200, group, correlationId);
    },

    handleCreateGroupPost(req, { correlationId, user }) {
      const { groupId, body } = req.body ?? {};
      const group = store.groupsById.get(groupId);
      if (!group) return errorResponse(404, "GROUP_NOT_FOUND", "Group not found.", correlationId);
      if (!group.membersByUserId[user.userId]) {
        return errorResponse(403, "NOT_A_MEMBER", "Join group before posting.", correlationId);
      }
      if (!String(body ?? "").trim()) {
        return errorResponse(400, "VALIDATION_ERROR", "Post body is required.", correlationId);
      }
      const post = {
        id: randomUUID(),
        groupId,
        authorId: user.userId,
        body: String(body).trim(),
        createdAt: new Date(req.nowMs ?? Date.now()).toISOString(),
      };
      const list = store.groupPostsByGroupId.get(groupId) ?? [];
      list.push(post);
      store.groupPostsByGroupId.set(groupId, list);
      persist();
      return okResponse(201, post, correlationId);
    },

    handleListGroupPosts(req, { correlationId, user }) {
      const groupId = req.query?.groupId;
      const group = store.groupsById.get(groupId);
      if (!group) return errorResponse(404, "GROUP_NOT_FOUND", "Group not found.", correlationId);
      if (group.privacy === "PRIVATE" && !group.membersByUserId[user.userId]) {
        return errorResponse(403, "FORBIDDEN", "Private group posts require membership.", correlationId);
      }
      const limit = Math.min(Math.max(Number(req.query?.limit ?? 50) || 50, 1), 100);
      const matchingGroupPosts = (store.groupPostsByGroupId.get(groupId) ?? []).filter(
        (p) => !isBlockedBetween?.(user.userId, p.authorId),
      );
      const posts = matchingGroupPosts.slice(0, limit);
      return okResponse(200, { groupId, posts, hasMore: matchingGroupPosts.length > posts.length }, correlationId);
    },

    handleModerateGroup(req, { correlationId, user }) {
      const { groupId, action, targetUserId = null, targetPostId = null } = req.body ?? {};
      const group = store.groupsById.get(groupId);
      if (!group) return errorResponse(404, "GROUP_NOT_FOUND", "Group not found.", correlationId);
      const role = group.membersByUserId[user.userId];
      if (role !== "ADMIN" && role !== "MODERATOR") {
        return errorResponse(403, "FORBIDDEN", "Group admin or moderator required.", correlationId);
      }
      if (action === "BAN_MEMBER" && targetUserId) {
        delete group.membersByUserId[targetUserId];
        if (!group.bannedUserIds.includes(targetUserId)) group.bannedUserIds.push(targetUserId);
      } else if (action === "PROMOTE_MODERATOR" && targetUserId && group.membersByUserId[targetUserId]) {
        group.membersByUserId[targetUserId] = "MODERATOR";
      } else if (action === "REMOVE_POST" && targetPostId) {
        const list = (store.groupPostsByGroupId.get(groupId) ?? []).filter((p) => p.id !== targetPostId);
        store.groupPostsByGroupId.set(groupId, list);
      } else {
        return errorResponse(400, "INVALID_ACTION", "Unsupported group moderation action.", correlationId);
      }
      persist();
      return okResponse(200, group, correlationId);
    },

    handleSavePost(req, { correlationId, user }) {
      const { postId } = req.body ?? {};
      const post = store.postsById.get(postId);
      if (!post) return errorResponse(404, "POST_NOT_FOUND", "Post not found.", correlationId);
      if (!store.savedPostsByUserId) store.savedPostsByUserId = new Map();
      const saved = store.savedPostsByUserId.get(user.userId) ?? [];
      if (!saved.includes(postId)) saved.push(postId);
      store.savedPostsByUserId.set(user.userId, saved);
      persist();
      return okResponse(200, { savedPostIds: saved }, correlationId);
    },

    handleListSavedPosts(_req, { correlationId, user }) {
      const ids = store.savedPostsByUserId?.get(user.userId) ?? [];
      const posts = ids.map((id) => store.postsById.get(id)).filter(Boolean);
      return okResponse(200, { posts }, correlationId);
    },

    handleFollowUser(req, { correlationId, user }) {
      const { targetUserId } = req.body ?? {};
      if (!targetUserId || targetUserId === user.userId) {
        return errorResponse(400, "VALIDATION_ERROR", "Valid targetUserId required.", correlationId);
      }
      if (isBlockedBetween?.(user.userId, targetUserId)) {
        return errorResponse(403, "USER_BLOCKED", "Cannot follow a blocked user.", correlationId);
      }
      if (!store.followingByUserId) store.followingByUserId = new Map();
      const following = store.followingByUserId.get(user.userId) ?? [];
      if (!following.includes(targetUserId)) following.push(targetUserId);
      store.followingByUserId.set(user.userId, following);
      persist();
      return okResponse(200, { followingUserIds: following }, correlationId);
    },

    handleListFollowing(_req, { correlationId, user }) {
      return okResponse(200, { followingUserIds: store.followingByUserId?.get(user.userId) ?? [] }, correlationId);
    },
  };
}
