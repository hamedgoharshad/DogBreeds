package com.hamed.bookmark.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.hamed.bookmark.domain.Bookmark
import com.hamed.common.presentation.BackButton
import com.hamed.common.presentation.DogImage
import com.hamed.common.presentation.LoadingScreen
import com.hamed.common.presentation.MessageScreen

@Composable
internal fun BookmarksRoute(onBack: () -> Unit, viewModel: BookmarksViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    BookmarksScreen(uiState, onBack, viewModel::showOnly, viewModel::remove)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun BookmarksScreen(
    uiState: BookmarksUiState,
    onBack: () -> Unit,
    onFilterChange: (String?) -> Unit,
    onRemove: (Bookmark) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.bookmarks_title)) },
                navigationIcon = { BackButton(onBack) },
            )
        },
    ) { padding ->
        val modifier = Modifier.padding(padding)
        when (uiState) {
            BookmarksUiState.Loading -> LoadingScreen(modifier)
            is BookmarksUiState.Loaded ->
                if (uiState.breeds.isEmpty()) {
                    MessageScreen(stringResource(R.string.no_bookmarks), modifier)
                } else {
                    Column(modifier) {
                        BreedFilter(uiState.breeds, uiState.selectedBreed, onFilterChange)
                        BookmarkGrid(uiState.bookmarks, onRemove)
                    }
                }
        }
    }
}

@Composable
private fun BreedFilter(breeds: List<String>, selected: String?, onChange: (String?) -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item {
            FilterChip(selected == null, { onChange(null) }, { Text(stringResource(R.string.all_breeds)) })
        }
        items(breeds, key = { it }) { breed ->
            FilterChip(selected == breed, { onChange(breed) }, { Text(breed) })
        }
    }
}

@Composable
private fun BookmarkGrid(bookmarks: List<Bookmark>, onRemove: (Bookmark) -> Unit) {
    LazyVerticalGrid(
        GridCells.Adaptive(minSize = 120.dp),
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(bookmarks, key = Bookmark::imageUrl) { bookmark ->
            Card {
                Box {
                    DogImage(bookmark.imageUrl, bookmark.breed, Modifier.fillMaxWidth().aspectRatio(1f))
                    FilledTonalIconButton({ onRemove(bookmark) }, Modifier.align(Alignment.TopEnd)) {
                        Icon(Icons.Default.Delete, stringResource(R.string.remove_bookmark))
                    }
                }
                Text(bookmark.breed, Modifier.padding(8.dp), style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}
