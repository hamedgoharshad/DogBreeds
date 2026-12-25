package com.hamed.common.data.network

import com.hamed.common.domain.DataException
import com.squareup.moshi.JsonDataException
import com.squareup.moshi.JsonEncodingException
import java.io.IOException
import retrofit2.HttpException

/** Runs a Retrofit call and translates its failures into the domain's [DataException]. */
suspend fun <T> apiCall(block: suspend () -> T): T =
    try {
        block()
    } catch (e: HttpException) {
        throw DataException.Server(e)
    } catch (e: JsonDataException) {
        throw DataException.Server(e)
    } catch (e: JsonEncodingException) {
        // A subclass of IOException, but it means a broken body, not a broken connection.
        throw DataException.Server(e)
    } catch (e: IOException) {
        throw DataException.Offline(e)
    }
