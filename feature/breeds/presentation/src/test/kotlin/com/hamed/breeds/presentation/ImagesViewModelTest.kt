package com.hamed.breeds.presentation

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.hamed.bookmark.domain.Bookmark
import com.hamed.breeds.domain.GetBreedImagesUseCase
import com.hamed.breeds.presentation.images.DogPicture
import com.hamed.breeds.presentation.images.ImagesUiState
import com.hamed.breeds.presentation.images.ImagesViewModel
import com.hamed.common.domain.DataException
import com.hamed.common.test.MainDispatcherRule
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class ImagesViewModelTest {
    @get:Rule
    val mainDispatcher = MainDispatcherRule()

    @Test
    fun `marks bookmarked images and follows changes`() = runTest {
        val viewModel = viewModel(Bookmark("b", "pug")) { breed ->
            assertEquals("pug", breed)
            listOf("a", "b")
        }
        viewModel.uiState.test {
            assertEquals(pictures("a" to false, "b" to true), expectMostRecentItem())
            viewModel.setBookmarked("a", true)
            assertEquals(pictures("a" to true, "b" to true), awaitItem())
            viewModel.setBookmarked("b", false)
            assertEquals(pictures("a" to true, "b" to false), awaitItem())
        }
    }

    @Test
    fun `can retry after a failure`() = runTest {
        val error = DataException.Server()
        var broken = true
        val viewModel = viewModel { if (broken) throw error else listOf("a") }
        viewModel.uiState.test {
            assertEquals(ImagesUiState.Failed(error), expectMostRecentItem())
            broken = false
            viewModel.load()
            assertEquals(pictures("a" to false), expectMostRecentItem())
        }
    }

    private fun pictures(vararg pictures: Pair<String, Boolean>) =
        ImagesUiState.Success(pictures.map { (url, bookmarked) -> DogPicture(url, bookmarked) })

    private fun viewModel(vararg bookmarks: Bookmark, images: suspend (String) -> List<String>) =
        ImagesViewModel(
            SavedStateHandle(mapOf(BREED_ARGUMENT to "pug")),
            GetBreedImagesUseCase(FakeBreedsRepository(images = images)),
            FakeBookmarkRepository(*bookmarks),
        )
}
