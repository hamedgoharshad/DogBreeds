package com.hamed.bookmark.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamed.bookmark.domain.Bookmark
import com.hamed.bookmark.domain.BookmarkRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class BookmarksViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val repository: BookmarkRepository,
) : ViewModel() {
    /** The chosen breed survives process death; null shows all. */
    private val filter: StateFlow<String?> = savedStateHandle.getStateFlow(FILTER, null)

    val uiState: StateFlow<BookmarksUiState> =
        combine(repository.observeBookmarks(), filter) { bookmarks, filter ->
            val breeds = bookmarks.map(Bookmark::breed).distinct().sorted()
            // The last bookmark of the selected breed may just have been removed.
            val selected = filter?.takeIf { it in breeds }
            BookmarksUiState.Loaded(
                breeds = breeds,
                selectedBreed = selected,
                bookmarks = bookmarks.filter { selected == null || it.breed == selected },
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), BookmarksUiState.Loading)

    fun showOnly(breed: String?) {
        savedStateHandle[FILTER] = breed
    }

    fun remove(bookmark: Bookmark) {
        viewModelScope.launch { repository.remove(bookmark.imageUrl) }
    }

    private companion object {
        const val FILTER = "filter"
    }
}

sealed interface BookmarksUiState {
    data object Loading : BookmarksUiState
    data class Loaded(
        val breeds: List<String>,
        val selectedBreed: String?,
        val bookmarks: List<Bookmark>,
    ) : BookmarksUiState
}
