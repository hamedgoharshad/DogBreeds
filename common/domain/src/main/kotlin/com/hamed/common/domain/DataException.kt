package com.hamed.common.domain

/** Failures the UI can explain, independent of the library that caused them. */
sealed class DataException(cause: Throwable? = null) : Exception(cause) {
    /** The server could not be reached. */
    class Offline(cause: Throwable? = null) : DataException(cause)

    /** The server answered with an error status or an unreadable body. */
    class Server(cause: Throwable? = null) : DataException(cause)

    /** The request succeeded but there is nothing to show. */
    class Empty : DataException()
}
