package com.hamed.breeds.domain

import com.hamed.common.domain.DataException
import com.hamed.common.domain.resultOf
import javax.inject.Inject

class GetBreedsUseCase @Inject constructor(private val repository: BreedsRepository) {
    suspend operator fun invoke(): Result<List<Breed>> = resultOf {
        repository.getBreeds().sortedBy(Breed::name).ifEmpty { throw DataException.Empty() }
    }
}
