package com.pik.feature.social

import com.pik.domain.discovery.ConnectionMode

data class SocialCirclePost(
    val postId: String,
    val authorId: String,
    val mode: ConnectionMode,
    val caption: String,
    val visibleToCircleOnly: Boolean,
)

/**
 * Enforces mode isolation and block-list filtering for Social Circle posts (F-09).
 */
object SocialCirclePrivacyGuard {
    fun filterVisiblePosts(
        posts: List<SocialCirclePost>,
        activeMode: ConnectionMode,
        blockedUserIds: Set<String>,
        circleMemberIds: Set<String>,
        viewerUserId: String,
    ): List<SocialCirclePost> {
        return posts.filter { post ->
            post.mode == activeMode &&
                post.authorId !in blockedUserIds &&
                (!post.visibleToCircleOnly || post.authorId == viewerUserId || post.authorId in circleMemberIds)
        }
    }
}
