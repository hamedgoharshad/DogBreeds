package com.hamed.breeds.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.hamed.breeds.domain.Breed
import com.hamed.breeds.presentation.list.BreedsScreen
import com.hamed.breeds.presentation.list.BreedsUiState
import com.hamed.common.domain.DataException
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class BreedsScreenTest {
    @get:Rule
    val compose = createComposeRule()

    private var clicked: String? = null
    private var retries = 0

    @Test
    fun `clicking a breed opens it`() {
        show(BreedsUiState.Success(listOf(Breed("hound", listOf("afghan", "basset")), Breed("pug"))))
        compose.onNodeWithText("afghan, basset").assertIsDisplayed()
        compose.onNodeWithText("pug").performClick()
        assertEquals("pug", clicked)
    }

    @Test
    fun `a failure explains itself and offers a retry`() {
        show(BreedsUiState.Failed(DataException.Offline()))
        compose.onNodeWithText("No connection", substring = true).assertIsDisplayed()
        compose.onNodeWithText("Try again").performClick()
        assertEquals(1, retries)
    }

    private fun show(state: BreedsUiState) = compose.setContent {
        BreedsScreen(state, onBreedClick = { clicked = it }, onBookmarksClick = {}, onRetry = { retries++ })
    }
}
