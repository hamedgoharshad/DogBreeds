package com.hamed.bookmark.presentation

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.hamed.bookmark.domain.Bookmark
import com.hamed.bookmark.domain.BookmarkRepository
import com.hamed.common.test.MainDispatcherRule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class BookmarksViewModelTest {
    @get:Rule
    val mainDispatcher = MainDispatcherRule()

    private val pug1 = Bookmark("1", "pug")
    private val pug2 = Bookmark("2", "pug")
    private val boxer = Bookmark("3", "boxer")
    // Lazy, because viewModelScope needs the dispatcher that the rule installs.
    private val viewModel by lazy {
        BookmarksViewModel(SavedStateHandle(), FakeBookmarkRepository(pug1, boxer, pug2))
    }

    @Test
    fun `filters by breed and back to all`() = runTest {
        viewModel.uiState.test {
            assertEquals(loaded(null, pug1, boxer, pug2), expectMostRecentItem())
            viewModel.showOnly("pug")
            assertEquals(loaded("pug", pug1, pug2), awaitItem())
            viewModel.showOnly(null)
            assertEquals(loaded(null, pug1, boxer, pug2), awaitItem())
        }
    }

    @Test
    fun `removing the last bookmark of the selected breed shows all again`() = runTest {
        viewModel.showOnly("boxer")
        viewModel.uiState.test {
            assertEquals(loaded("boxer", boxer), expectMostRecentItem())
            viewModel.remove(boxer)
            assertEquals(BookmarksUiState.Loaded(listOf("pug"), null, listOf(pug1, pug2)), awaitItem())
        }
    }

    private fun loaded(selected: String?, vararg bookmarks: Bookmark) =
        BookmarksUiState.Loaded(listOf("boxer", "pug"), selected, bookmarks.toList())

    private class FakeBookmarkRepository(vararg initial: Bookmark) : BookmarkRepository {
        private val bookmarks = MutableStateFlow(initial.toList())
        override fun observeBookmarks() = bookmarks
        override suspend fun add(bookmark: Bookmark) = bookmarks.update { it + bookmark }
        override suspend fun remove(imageUrl: String) =
            bookmarks.update { all -> all.filterNot { it.imageUrl == imageUrl } }
    }
}
