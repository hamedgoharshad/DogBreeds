package com.hamed.platform.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.hamed.bookmark.presentation.bookmarksGraph
import com.hamed.bookmark.presentation.navigateToBookmarks
import com.hamed.breeds.presentation.BREEDS_ROUTE
import com.hamed.breeds.presentation.breedsGraph
import com.hamed.common.presentation.DogBreedsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            DogBreedsTheme {
                val navController = rememberNavController()
                NavHost(navController, startDestination = BREEDS_ROUTE) {
                    breedsGraph(navController, onBookmarksClick = navController::navigateToBookmarks)
                    bookmarksGraph(navController)
                }
            }
        }
    }
}
