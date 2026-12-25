package com.hamed.breeds.presentation

import android.net.Uri
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hamed.breeds.presentation.images.ImagesRoute
import com.hamed.breeds.presentation.list.BreedsRoute

const val BREEDS_ROUTE = "breeds"
internal const val BREED_ARGUMENT = "breed"
private const val IMAGES_ROUTE = "breeds/{$BREED_ARGUMENT}"

/** Everything the app needs to know about this feature's screens. */
fun NavGraphBuilder.breedsGraph(navController: NavController, onBookmarksClick: () -> Unit) {
    composable(BREEDS_ROUTE) {
        BreedsRoute(
            onBreedClick = { breed -> navController.navigate("breeds/${Uri.encode(breed)}") },
            onBookmarksClick = onBookmarksClick,
        )
    }
    composable(IMAGES_ROUTE) {
        ImagesRoute(onBack = { navController.popBackStack() }, onBookmarksClick = onBookmarksClick)
    }
}
