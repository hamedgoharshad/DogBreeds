package com.hamed.breeds.domain

import com.hamed.common.domain.DataException
import com.hamed.common.domain.resultOf
import javax.inject.Inject

class GetBreedImagesUseCase @Inject constructor(private val repository: BreedsRepository) {
    suspend operator fun invoke(breed: String): Result<List<String>> = resultOf {
        // Urls are the keys of the image grid, and duplicate keys crash it.
        repository.getImages(breed).distinct().ifEmpty { throw DataException.Empty() }
    }
}
