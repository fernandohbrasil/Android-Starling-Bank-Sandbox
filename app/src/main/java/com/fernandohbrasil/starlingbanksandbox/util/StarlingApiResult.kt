package com.fernandohbrasil.starlingbanksandbox.util

sealed class StarlingApiResult<out T, out E> {
    data class Success<out T>(val value: T) : StarlingApiResult<T, Nothing>()
    data class Failure<out E>(val error: E) : StarlingApiResult<Nothing, E>()
}
