package com.hamed.breeds.domain

import com.hamed.common.domain.DataException
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class BreedsUseCasesTest {
    @Test
    fun `breeds are sorted by name`() = runTest {
        val repository = FakeBreedsRepository(breeds = { listOf(Breed("pug"), Breed("boxer")) })
        assertEquals(listOf(Breed("boxer"), Breed("pug")), GetBreedsUseCase(repository)().getOrThrow())
    }

    @Test
    fun `empty answers are failures`() = runTest {
        val repository = FakeBreedsRepository()
        assertTrue(GetBreedsUseCase(repository)().exceptionOrNull() is DataException.Empty)
        assertTrue(GetBreedImagesUseCase(repository)("pug").exceptionOrNull() is DataException.Empty)
    }

    @Test
    fun `repository errors are passed on`() = runTest {
        val error = DataException.Offline()
        val repository = FakeBreedsRepository(breeds = { throw error }, images = { throw error })
        assertSame(error, GetBreedsUseCase(repository)().exceptionOrNull())
        assertSame(error, GetBreedImagesUseCase(repository)("pug").exceptionOrNull())
    }

    @Test
    fun `duplicate images are removed`() = runTest {
        val repository = FakeBreedsRepository(images = { breed -> listOf("$breed/1", "$breed/1", "$breed/2") })
        assertEquals(listOf("pug/1", "pug/2"), GetBreedImagesUseCase(repository)("pug").getOrThrow())
    }

    private class FakeBreedsRepository(
        private val breeds: () -> List<Breed> = { emptyList() },
        private val images: (String) -> List<String> = { emptyList() },
    ) : BreedsRepository {
        override suspend fun getBreeds() = breeds()
        override suspend fun getImages(breed: String) = images(breed)
    }
}
