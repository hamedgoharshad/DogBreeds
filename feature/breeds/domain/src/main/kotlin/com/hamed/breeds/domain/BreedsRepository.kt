package com.hamed.breeds.domain

/** Both calls throw a [com.hamed.common.domain.DataException] when they fail. */
interface BreedsRepository {
    suspend fun getBreeds(): List<Breed>

    /** URLs of the images of a breed. */
    suspend fun getImages(breed: String): List<String>
}
