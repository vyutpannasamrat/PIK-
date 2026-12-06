package com.pik.feature.social

import com.pik.domain.discovery.ConnectionMode
import org.junit.Assert.assertEquals
import org.junit.Test

class SocialCirclePrivacyGuardTest {
    @Test
    fun `excludes blocked authors and cross-mode posts`() {
        val posts = listOf(
            SocialCirclePost("p1", "u2", ConnectionMode.FRIENDS, "Coffee", visibleToCircleOnly = true),
            SocialCirclePost("p2", "uBlocked", ConnectionMode.FRIENDS, "Blocked", visibleToCircleOnly = false),
            SocialCirclePost("p3", "u2", ConnectionMode.DATING, "Dating", visibleToCircleOnly = false),
        )
        val visible = SocialCirclePrivacyGuard.filterVisiblePosts(
            posts = posts,
            activeMode = ConnectionMode.FRIENDS,
            blockedUserIds = setOf("uBlocked"),
            circleMemberIds = setOf("u2"),
            viewerUserId = "u1",
        )
        assertEquals(listOf("p1"), visible.map { it.postId })
    }
}
