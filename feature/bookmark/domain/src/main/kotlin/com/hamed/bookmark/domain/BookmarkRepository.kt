package com.hamed.bookmark.domain

import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    /** Emits the current bookmarks and then again after every change. */
    fun observeBookmarks(): Flow<List<Bookmark>>

    suspend fun add(bookmark: Bookmark)

    suspend fun remove(imageUrl: String)
}
