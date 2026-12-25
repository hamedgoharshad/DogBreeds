package com.hamed.breeds.data

import com.hamed.breeds.domain.Breed
import com.hamed.common.domain.DataException
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.SocketPolicy
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Rule
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create

class BreedsRepositoryImplTest {
    @get:Rule
    val server = MockWebServer()

    private val repository by lazy {
        BreedsRepositoryImpl(
            Retrofit.Builder()
                .baseUrl(server.url("/api/"))
                .addConverterFactory(MoshiConverterFactory.create())
                .build()
                .create()
        )
    }

    @Test
    fun `reads breeds with their sub-breeds`() = runBlocking {
        server.enqueue(MockResponse().setBody("""{"message":{"hound":["afghan","basset"],"pug":[]},"status":"success"}"""))

        assertEquals(listOf(Breed("hound", listOf("afghan", "basset")), Breed("pug")), repository.getBreeds())
        assertEquals("/api/breeds/list/all", server.takeRequest().path)
    }

    @Test
    fun `reads the images of one breed`() = runBlocking {
        server.enqueue(MockResponse().setBody("""{"message":["https://a/1.jpg"],"status":"success"}"""))

        assertEquals(listOf("https://a/1.jpg"), repository.getImages("pug"))
        assertEquals("/api/breed/pug/images", server.takeRequest().path)
    }

    @Test
    fun `error statuses and broken bodies are server errors`() {
        for (response in listOf(
            MockResponse().setResponseCode(404).setBody("""{"message":"Breed not found","status":"error"}"""),
            MockResponse().setResponseCode(500),
            MockResponse().setBody("""{"message":"not a list"}"""),
            MockResponse().setBody("<html>"),
        )) {
            server.enqueue(response)
            assertThrows(DataException.Server::class.java) { runBlocking { repository.getImages("pug") } }
        }
    }

    @Test
    fun `a lost connection is an offline error`() {
        server.enqueue(MockResponse().setSocketPolicy(SocketPolicy.DISCONNECT_AT_START))
        assertThrows(DataException.Offline::class.java) { runBlocking { repository.getBreeds() } }
    }
}
