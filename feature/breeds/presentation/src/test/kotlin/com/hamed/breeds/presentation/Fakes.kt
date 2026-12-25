package com.hamed.breeds.presentation

import com.hamed.bookmark.domain.Bookmark
import com.hamed.bookmark.domain.BookmarkRepository
import com.hamed.breeds.domain.Breed
import com.hamed.breeds.domain.BreedsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class FakeBreedsRepository(
    private val breeds: suspend () -> List<Breed> = { emptyList() },
    private val images: suspend (String) -> List<String> = { emptyList() },
) : BreedsRepository {
    override suspend fun getBreeds() = breeds()
    override suspend fun getImages(breed: String) = images(breed)
}

class FakeBookmarkRepository(vararg initial: Bookmark) : BookmarkRepository {
    private val bookmarks = MutableStateFlow(initial.toList())

    override fun observeBookmarks() = bookmarks

    override suspend fun add(bookmark: Bookmark) = bookmarks.update { it + bookmark }

    override suspend fun remove(imageUrl: String) =
        bookmarks.update { all -> all.filterNot { it.imageUrl == imageUrl } }
}
