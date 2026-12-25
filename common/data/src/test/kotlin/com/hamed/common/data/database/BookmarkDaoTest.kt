package com.hamed.common.data.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import app.cash.turbine.test
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class BookmarkDaoTest {
    private lateinit var database: BreedsDatabase
    private lateinit var dao: BookmarkDao

    @Before
    fun setUp() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext<Context>(),
            BreedsDatabase::class.java,
        ).build()
        dao = database.bookmarkDao()
    }

    @After
    fun tearDown() = database.close()

    @Test
    fun `observers see every change`() = runTest {
        val pug = BookmarkEntity("url-1", "pug")
        val boxer = BookmarkEntity("url-2", "boxer")
        dao.observeAll().test {
            assertEquals(emptyList<BookmarkEntity>(), awaitItem())
            dao.add(pug)
            assertEquals(listOf(pug), awaitItem())
            dao.add(boxer)
            assertEquals(listOf(boxer, pug), awaitItem())
            dao.delete(pug.id)
            assertEquals(listOf(boxer), awaitItem())
        }
    }
}
