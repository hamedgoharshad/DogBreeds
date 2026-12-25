package com.hamed.common.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [BookmarkEntity::class], version = 1)
abstract class BreedsDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
}
