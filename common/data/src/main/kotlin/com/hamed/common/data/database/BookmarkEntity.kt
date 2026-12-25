package com.hamed.common.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

/** @param id URL of the bookmarked image */
@Entity(tableName = "bookmark")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val breed: String,
)
