package com.hamed.common.domain

import kotlin.coroutines.cancellation.CancellationException

/**
 * Like [runCatching], but lets [CancellationException] through. Turning cancellation into a
 * failure would keep a cancelled coroutine running and show an error nobody asked about.
 */
inline fun <T> resultOf(block: () -> T): Result<T> =
    try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
