package com.fernandohbrasil.starlingbanksandbox.util

data class StarlingError(
    val message: String,
    val code: String? = null,
    val throwable: Throwable? = null
)
