package com.hamed.breeds.presentation.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hamed.breeds.domain.Breed
import com.hamed.breeds.presentation.R
import com.hamed.common.presentation.DogBreedsTheme
import com.hamed.common.presentation.FailureScreen
import com.hamed.common.presentation.LoadingScreen

@Composable
internal fun BreedsRoute(
    onBreedClick: (String) -> Unit,
    onBookmarksClick: () -> Unit,
    viewModel: BreedsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    BreedsScreen(uiState, onBreedClick, onBookmarksClick, onRetry = viewModel::load)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun BreedsScreen(
    uiState: BreedsUiState,
    onBreedClick: (String) -> Unit,
    onBookmarksClick: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.breeds_title)) },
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
            BreedsUiState.Loading -> LoadingScreen(modifier)
            is BreedsUiState.Failed -> FailureScreen(uiState.error, onRetry, modifier)
            is BreedsUiState.Success -> BreedList(uiState.breeds, onBreedClick, modifier)
        }
    }
}

@Composable
private fun BreedList(breeds: List<Breed>, onBreedClick: (String) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(breeds, key = Breed::name) { breed ->
            Card(onClick = { onBreedClick(breed.name) }, Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(breed.name, style = MaterialTheme.typography.titleLarge)
                    if (breed.subBreeds.isNotEmpty()) {
                        Text(breed.subBreeds.joinToString(), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun BreedsPreview() {
    DogBreedsTheme {
        BreedsScreen(
            BreedsUiState.Success(listOf(Breed("hound", listOf("afghan", "basset")), Breed("pug"))),
            onBreedClick = {}, onBookmarksClick = {}, onRetry = {},
        )
    }
}
