package com.hamed.bookmark.data

import com.hamed.bookmark.domain.Bookmark
import com.hamed.bookmark.domain.BookmarkRepository
import com.hamed.common.data.database.BookmarkDao
import com.hamed.common.data.database.BookmarkEntity
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class BookmarkRepositoryImpl @Inject constructor(
    private val dao: BookmarkDao,
) : BookmarkRepository {
    override fun observeBookmarks(): Flow<List<Bookmark>> =
        dao.observeAll().map { entities -> entities.map { Bookmark(imageUrl = it.id, breed = it.breed) } }

    override suspend fun add(bookmark: Bookmark) =
        dao.add(BookmarkEntity(id = bookmark.imageUrl, breed = bookmark.breed))

    override suspend fun remove(imageUrl: String) = dao.delete(imageUrl)
}
