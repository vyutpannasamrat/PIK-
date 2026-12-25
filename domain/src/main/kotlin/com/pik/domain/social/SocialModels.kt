package com.pik.domain.social

import com.pik.domain.chat.PrimaryReaction
import com.pik.domain.discovery.ConnectionMode

enum class SocialAudience {
    PUBLIC,
    CIRCLE_ONLY,
}

enum class GroupPrivacy {
    PUBLIC,
    PRIVATE,
}

data class PostComment(
    val id: String,
    val postId: String,
    val authorId: String,
    val body: String,
    val createdAt: String,
)

data class FeedPost(
    val id: String,
    val authorId: String,
    val mode: ConnectionMode,
    val audience: SocialAudience,
    val body: String,
    val reactionsByUser: Map<String, PrimaryReaction> = emptyMap(),
    val comments: List<PostComment> = emptyList(),
    val createdAt: String,
)

data class SocialStory(
    val id: String,
    val authorId: String,
    val mediaKey: String,
    val caption: String,
    val audience: SocialAudience,
    val expiresAtMs: Long,
)

data class CommunityGroup(
    val id: String,
    val name: String,
    val description: String,
    val privacy: GroupPrivacy,
    val mode: ConnectionMode,
    val membersCount: Int,
)

data class GroupPost(
    val id: String,
    val groupId: String,
    val authorId: String,
    val body: String,
    val createdAt: String,
)

interface SocialRepository {
    suspend fun getFeed(mode: ConnectionMode): Result<List<FeedPost>>
    suspend fun createPost(body: String, audience: SocialAudience, mode: ConnectionMode): Result<FeedPost>
    suspend fun editPost(postId: String, body: String, audience: SocialAudience? = null): Result<FeedPost>
    suspend fun deletePost(postId: String): Result<Unit>
    suspend fun savePost(postId: String): Result<List<String>>
    suspend fun listSavedPosts(): Result<List<FeedPost>>
    suspend fun reactToPost(postId: String, reaction: PrimaryReaction): Result<FeedPost>
    suspend fun addComment(postId: String, body: String): Result<PostComment>
    suspend fun listStories(): Result<List<SocialStory>>
    suspend fun createStory(mediaKey: String, caption: String, audience: SocialAudience): Result<SocialStory>
    suspend fun listGroups(): Result<List<CommunityGroup>>
    suspend fun createGroup(name: String, description: String, privacy: GroupPrivacy, mode: ConnectionMode): Result<CommunityGroup>
    suspend fun joinGroup(groupId: String): Result<CommunityGroup>
    suspend fun listGroupPosts(groupId: String): Result<List<GroupPost>>
    suspend fun createGroupPost(groupId: String, body: String): Result<GroupPost>
}
