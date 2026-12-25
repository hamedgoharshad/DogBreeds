package com.hamed.breeds.presentation.images

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamed.bookmark.domain.Bookmark
import com.hamed.bookmark.domain.BookmarkRepository
import com.hamed.breeds.domain.GetBreedImagesUseCase
import com.hamed.breeds.presentation.BREED_ARGUMENT
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ImagesViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getBreedImages: GetBreedImagesUseCase,
    private val bookmarks: BookmarkRepository,
) : ViewModel() {
    val breed: String = checkNotNull(savedStateHandle[BREED_ARGUMENT])

    /** null while loading */
    private val images = MutableStateFlow<Result<List<String>>?>(null)
    private var loading: Job? = null

    val uiState: StateFlow<ImagesUiState> =
        combine(images, bookmarks.observeBookmarks()) { images, bookmarks ->
            val bookmarked = bookmarks.mapTo(HashSet(), Bookmark::imageUrl)
            images?.fold(
                onSuccess = { urls -> ImagesUiState.Success(urls.map { DogPicture(it, it in bookmarked) }) },
                onFailure = ImagesUiState::Failed,
            ) ?: ImagesUiState.Loading
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ImagesUiState.Loading)

    init {
        load()
    }

    fun load() {
        if (loading?.isActive == true) return
        loading = viewModelScope.launch {
            images.value = null
            images.value = getBreedImages(breed)
        }
    }

    fun setBookmarked(url: String, bookmarked: Boolean) {
        viewModelScope.launch {
            if (bookmarked) bookmarks.add(Bookmark(url, breed)) else bookmarks.remove(url)
        }
    }
}

data class DogPicture(val url: String, val isBookmarked: Boolean)

sealed interface ImagesUiState {
    data object Loading : ImagesUiState
    data class Success(val pictures: List<DogPicture>) : ImagesUiState
    data class Failed(val error: Throwable) : ImagesUiState
}
