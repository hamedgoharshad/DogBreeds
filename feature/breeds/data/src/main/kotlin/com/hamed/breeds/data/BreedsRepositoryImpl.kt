package com.hamed.breeds.data

import com.hamed.breeds.domain.Breed
import com.hamed.breeds.domain.BreedsRepository
import com.hamed.common.data.network.apiCall
import javax.inject.Inject

internal class BreedsRepositoryImpl @Inject constructor(
    private val service: BreedsService,
) : BreedsRepository {
    override suspend fun getBreeds(): List<Breed> =
        apiCall { service.getBreeds() }.message.map { (name, subBreeds) -> Breed(name, subBreeds) }

    override suspend fun getImages(breed: String): List<String> =
        apiCall { service.getImages(breed) }.message
}
