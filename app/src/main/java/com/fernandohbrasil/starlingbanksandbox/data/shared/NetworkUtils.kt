package com.fernandohbrasil.starlingbanksandbox.data.shared

import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult

suspend fun <T> runSuspendCatching(
    starlingErrorMapper: (Throwable) -> StarlingError,
    action: suspend () -> T,
): StarlingApiResult<T, StarlingError> {
    return try {
        val result = action()
        StarlingApiResult.Success(result)
    } catch (throwable: Throwable) {
        StarlingApiResult.Failure(starlingErrorMapper(throwable))
    }
}

fun <I, O, E> mapApiResult(origin: StarlingApiResult<I, E>, mapper: (I) -> O): StarlingApiResult<O, E> {
    return when (origin) {
        is StarlingApiResult.Success -> StarlingApiResult.Success(mapper(origin.value))
        is StarlingApiResult.Failure -> origin
    }
}

fun networkThrowableToErrorMapper(throwable: Throwable): StarlingError {
    return StarlingError(
        message = throwable.message ?: "Unknown network error",
        code = null,
        throwable = throwable,
    )
}
