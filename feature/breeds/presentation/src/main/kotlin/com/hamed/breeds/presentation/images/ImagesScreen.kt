package com.hamed.breeds.presentation.images

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconToggleButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hamed.breeds.presentation.R
import com.hamed.common.presentation.BackButton
import com.hamed.common.presentation.DogImage
import com.hamed.common.presentation.FailureScreen
import com.hamed.common.presentation.LoadingScreen

@Composable
internal fun ImagesRoute(
    onBack: () -> Unit,
    onBookmarksClick: () -> Unit,
    viewModel: ImagesViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ImagesScreen(viewModel.breed, uiState, onBack, onBookmarksClick, viewModel::load, viewModel::setBookmarked)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ImagesScreen(
    breed: String,
    uiState: ImagesUiState,
    onBack: () -> Unit,
    onBookmarksClick: () -> Unit,
    onRetry: () -> Unit,
    onBookmarkChange: (url: String, bookmarked: Boolean) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(breed) },
                navigationIcon = { BackButton(onBack) },
                actions = {
                    IconButton(onBookmarksClick) {
                        Icon(Icons.Default.Bookmarks, stringResource(R.string.open_bookmarks))
                    }
                },
            )
        },
    ) { padding ->
        val modifier = Modifier.padding(padding)
        when (uiState) {
            ImagesUiState.Loading -> LoadingScreen(modifier)
            is ImagesUiState.Failed -> FailureScreen(uiState.error, onRetry, modifier)
            is ImagesUiState.Success -> PictureGrid(breed, uiState.pictures, onBookmarkChange, modifier)
        }
    }
}

@Composable
private fun PictureGrid(
    breed: String,
    pictures: List<DogPicture>,
    onBookmarkChange: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyVerticalGrid(
        GridCells.Adaptive(minSize = 160.dp),
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(pictures, key = DogPicture::url) { picture ->
            Card {
                Box {
                    DogImage(picture.url, breed, Modifier.fillMaxSize().aspectRatio(1f))
                    FilledIconToggleButton(
                        checked = picture.isBookmarked,
                        onCheckedChange = { onBookmarkChange(picture.url, it) },
                        modifier = Modifier.align(Alignment.TopEnd),
                    ) {
                        if (picture.isBookmarked) {
                            Icon(Icons.Default.Bookmark, stringResource(R.string.remove_bookmark))
                        } else {
                            Icon(Icons.Default.BookmarkBorder, stringResource(R.string.add_bookmark))
                        }
                    }
                }
            }
        }
    }
}
