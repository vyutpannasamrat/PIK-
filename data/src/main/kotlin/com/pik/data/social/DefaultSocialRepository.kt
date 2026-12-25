package com.pik.data.social

import com.pik.core.network.AddCommentRequestDto
import com.pik.core.network.CommunityGroupDto
import com.pik.core.network.CreateGroupPostRequestDto
import com.pik.core.network.CreateGroupRequestDto
import com.pik.core.network.CreatePostRequestDto
import com.pik.core.network.CreateStoryRequestDto
import com.pik.core.network.DeletePostRequestDto
import com.pik.core.network.EditPostRequestDto
import com.pik.core.network.FeedPostDto
import com.pik.core.network.GroupActionRequestDto
import com.pik.core.network.PikApiService
import com.pik.core.network.ReactPostRequestDto
import com.pik.core.network.SavePostRequestDto
import com.pik.core.network.SocialStoryDto
import com.pik.domain.chat.PrimaryReaction
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.social.CommunityGroup
import com.pik.domain.social.FeedPost
import com.pik.domain.social.GroupPost
import com.pik.domain.social.GroupPrivacy
import com.pik.domain.social.PostComment
import com.pik.domain.social.SocialAudience
import com.pik.domain.social.SocialRepository
import com.pik.domain.social.SocialStory
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultSocialRepository @Inject constructor(
    private val apiService: PikApiService,
) : SocialRepository {

    override suspend fun getFeed(mode: ConnectionMode): Result<List<FeedPost>> = runCatching {
        apiService.getSocialFeed(mode.name).data.posts.map { it.toDomain() }
    }

    override suspend fun createPost(body: String, audience: SocialAudience, mode: ConnectionMode): Result<FeedPost> =
        runCatching {
            apiService.createSocialPost(CreatePostRequestDto(body, audience.name, mode.name)).data.toDomain()
        }

    override suspend fun editPost(postId: String, body: String, audience: SocialAudience?): Result<FeedPost> =
        runCatching {
            apiService.editSocialPost(EditPostRequestDto(postId, body, audience?.name)).data.toDomain()
        }

    override suspend fun deletePost(postId: String): Result<Unit> = runCatching {
        apiService.deleteSocialPost(DeletePostRequestDto(postId))
    }

    override suspend fun savePost(postId: String): Result<List<String>> = runCatching {
        apiService.saveSocialPost(SavePostRequestDto(postId)).data["savedPostIds"].orEmpty()
    }

    override suspend fun listSavedPosts(): Result<List<FeedPost>> = runCatching {
        apiService.listSavedPosts().data.posts.map { it.toDomain() }
    }

    override suspend fun reactToPost(postId: String, reaction: PrimaryReaction): Result<FeedPost> = runCatching {
        apiService.reactSocialPost(ReactPostRequestDto(postId, reaction.name)).data.toDomain()
    }

    override suspend fun addComment(postId: String, body: String): Result<PostComment> = runCatching {
        val dto = apiService.addPostComment(AddCommentRequestDto(postId, body)).data
        PostComment(dto.id, dto.postId, dto.authorId, dto.body, dto.createdAt)
    }

    override suspend fun listStories(): Result<List<SocialStory>> = runCatching {
        apiService.listStories().data.stories.map { it.toDomain() }
    }

    override suspend fun createStory(mediaKey: String, caption: String, audience: SocialAudience): Result<SocialStory> =
        runCatching {
            apiService.createStory(CreateStoryRequestDto(mediaKey, caption, audience.name)).data.toDomain()
        }

    override suspend fun listGroups(): Result<List<CommunityGroup>> = runCatching {
        apiService.listGroups().data.groups.map { it.toDomain() }
    }

    override suspend fun createGroup(
        name: String,
        description: String,
        privacy: GroupPrivacy,
        mode: ConnectionMode,
    ): Result<CommunityGroup> = runCatching {
        apiService.createGroup(CreateGroupRequestDto(name, description, privacy.name, mode.name)).data.toDomain()
    }

    override suspend fun joinGroup(groupId: String): Result<CommunityGroup> = runCatching {
        apiService.joinGroup(GroupActionRequestDto(groupId)).data.toDomain()
    }

    override suspend fun listGroupPosts(groupId: String): Result<List<GroupPost>> = runCatching {
        apiService.listGroupPosts(groupId).data.posts.map {
            GroupPost(it.id, it.groupId, it.authorId, it.body, it.createdAt)
        }
    }

    override suspend fun createGroupPost(groupId: String, body: String): Result<GroupPost> = runCatching {
        val dto = apiService.createGroupPost(CreateGroupPostRequestDto(groupId, body)).data
        GroupPost(dto.id, dto.groupId, dto.authorId, dto.body, dto.createdAt)
    }

    private fun FeedPostDto.toDomain(): FeedPost = FeedPost(
        id = id,
        authorId = authorId,
        mode = ConnectionMode.entries.firstOrNull { it.name == mode } ?: ConnectionMode.FRIENDS,
        audience = SocialAudience.entries.firstOrNull { it.name == audience } ?: SocialAudience.PUBLIC,
        body = body,
        reactionsByUser = reactionsByUser.mapNotNull { (u, r) ->
            PrimaryReaction.entries.firstOrNull { it.name == r }?.let { u to it }
        }.toMap(),
        comments = comments.map { PostComment(it.id, it.postId, it.authorId, it.body, it.createdAt) },
        createdAt = createdAt,
    )

    private fun SocialStoryDto.toDomain(): SocialStory = SocialStory(
        id = id,
        authorId = authorId,
        mediaKey = mediaKey,
        caption = caption,
        audience = SocialAudience.entries.firstOrNull { it.name == audience } ?: SocialAudience.PUBLIC,
        expiresAtMs = expiresAtMs,
    )

    private fun CommunityGroupDto.toDomain(): CommunityGroup = CommunityGroup(
        id = id,
        name = name,
        description = description,
        privacy = GroupPrivacy.entries.firstOrNull { it.name == privacy } ?: GroupPrivacy.PUBLIC,
        mode = ConnectionMode.entries.firstOrNull { it.name == mode } ?: ConnectionMode.FRIENDS,
        membersCount = membersByUserId.size,
    )
}
