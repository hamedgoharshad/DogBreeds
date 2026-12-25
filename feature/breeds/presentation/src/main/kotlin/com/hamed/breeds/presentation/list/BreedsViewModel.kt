package com.hamed.breeds.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hamed.breeds.domain.Breed
import com.hamed.breeds.domain.GetBreedsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class BreedsViewModel @Inject constructor(
    private val getBreeds: GetBreedsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<BreedsUiState>(BreedsUiState.Loading)
    val uiState: StateFlow<BreedsUiState> = _uiState.asStateFlow()

    private var loading: Job? = null

    init {
        load()
    }

    fun load() {
        if (loading?.isActive == true) return
        loading = viewModelScope.launch {
            _uiState.value = BreedsUiState.Loading
            _uiState.value = getBreeds().fold(BreedsUiState::Success, BreedsUiState::Failed)
        }
    }
}

sealed interface BreedsUiState {
    data object Loading : BreedsUiState
    data class Success(val breeds: List<Breed>) : BreedsUiState
    data class Failed(val error: Throwable) : BreedsUiState
}
