package com.hamed.breeds.data

import com.squareup.moshi.JsonClass
import retrofit2.http.GET
import retrofit2.http.Path

/** https://dog.ceo/dog-api/documentation */
internal interface BreedsService {
    @GET("breeds/list/all")
    suspend fun getBreeds(): BreedsResponse

    @GET("breed/{breed}/images")
    suspend fun getImages(@Path("breed") breed: String): ImagesResponse
}

/** @param message breed names mapped to their sub-breeds */
@JsonClass(generateAdapter = true)
internal data class BreedsResponse(val message: Map<String, List<String>>)

/** @param message image URLs */
@JsonClass(generateAdapter = true)
internal data class ImagesResponse(val message: List<String>)
