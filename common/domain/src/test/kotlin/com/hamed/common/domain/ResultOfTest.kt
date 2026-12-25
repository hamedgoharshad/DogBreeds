package com.hamed.common.domain

import kotlin.coroutines.cancellation.CancellationException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test

class ResultOfTest {
    @Test
    fun `wraps values and exceptions`() {
        val error = IllegalStateException()
        assertEquals(1, resultOf { 1 }.getOrNull())
        assertSame(error, resultOf { throw error }.exceptionOrNull())
    }

    @Test
    fun `does not swallow cancellation`() {
        assertThrows(CancellationException::class.java) {
            resultOf { throw CancellationException("cancelled") }
        }
    }
}
