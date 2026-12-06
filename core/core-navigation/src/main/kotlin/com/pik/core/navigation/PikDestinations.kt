package com.pik.core.navigation

import kotlinx.serialization.Serializable

/**
 * Locked 6-Tab Navigation Architecture (GAP-PROD-007 / ADR-019):
 * Home, Discover, Create, Inbox, Explore, You — plus Auth & Onboarding entry routes.
 */
sealed interface PikRoute {
    @Serializable data object Auth : PikRoute
    @Serializable data object Onboarding : PikRoute

    @Serializable data object Home : PikRoute
    @Serializable data object Discover : PikRoute
    @Serializable data object Create : PikRoute
    @Serializable data object Inbox : PikRoute
    @Serializable data object Explore : PikRoute
    @Serializable data object You : PikRoute
}

enum class PikTopLevelTab(val label: String, val route: PikRoute) {
    HOME("Home", PikRoute.Home),
    DISCOVER("Discover", PikRoute.Discover),
    CREATE("Create", PikRoute.Create),
    INBOX("Inbox", PikRoute.Inbox),
    EXPLORE("Explore", PikRoute.Explore),
    YOU("You", PikRoute.You),
}
