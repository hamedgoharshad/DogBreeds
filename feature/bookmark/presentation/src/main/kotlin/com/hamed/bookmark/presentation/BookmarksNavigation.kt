package com.hamed.bookmark.presentation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

private const val BOOKMARKS_ROUTE = "bookmarks"

fun NavController.navigateToBookmarks() = navigate(BOOKMARKS_ROUTE) { launchSingleTop = true }

fun NavGraphBuilder.bookmarksGraph(navController: NavController) {
    composable(BOOKMARKS_ROUTE) {
        BookmarksRoute(onBack = { navController.popBackStack() })
    }
}
