package com.hamed.breeds.presentation

import com.hamed.breeds.domain.Breed
import com.hamed.breeds.domain.GetBreedsUseCase
import com.hamed.breeds.presentation.list.BreedsUiState
import com.hamed.breeds.presentation.list.BreedsViewModel
import com.hamed.common.domain.DataException
import com.hamed.common.test.MainDispatcherRule
import kotlinx.coroutines.CompletableDeferred
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class BreedsViewModelTest {
    @get:Rule
    val mainDispatcher = MainDispatcherRule()

    @Test
    fun `shows loading until the breeds arrive`() {
        val answer = CompletableDeferred<List<Breed>>()
        val viewModel = viewModel { answer.await() }

        assertEquals(BreedsUiState.Loading, viewModel.uiState.value)
        answer.complete(listOf(Breed("pug")))
        assertEquals(BreedsUiState.Success(listOf(Breed("pug"))), viewModel.uiState.value)
    }

    @Test
    fun `can retry after a failure`() {
        val error = DataException.Offline()
        var online = false
        val viewModel = viewModel { if (online) listOf(Breed("pug")) else throw error }
        assertEquals(BreedsUiState.Failed(error), viewModel.uiState.value)

        online = true
        viewModel.load()
        assertEquals(BreedsUiState.Success(listOf(Breed("pug"))), viewModel.uiState.value)
    }

    @Test
    fun `repeated retries do not start parallel requests`() {
        var calls = 0
        val viewModel = viewModel { calls++; CompletableDeferred<List<Breed>>().await() }
        repeat(3) { viewModel.load() }
        assertEquals(1, calls)
    }

    private fun viewModel(breeds: suspend () -> List<Breed>) =
        BreedsViewModel(GetBreedsUseCase(FakeBreedsRepository(breeds = breeds)))
}
