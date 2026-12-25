package com.hamed.common.data.database

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BreedsDatabase =
        Room.databaseBuilder(context, BreedsDatabase::class.java, "breeds").build()

    @Provides
    fun provideBookmarkDao(database: BreedsDatabase): BookmarkDao = database.bookmarkDao()
}
