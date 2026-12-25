package com.hamed.bookmark.data

import com.hamed.bookmark.domain.BookmarkRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal interface BookmarkDataModule {
    @Binds
    fun bindRepository(implementation: BookmarkRepositoryImpl): BookmarkRepository
}
