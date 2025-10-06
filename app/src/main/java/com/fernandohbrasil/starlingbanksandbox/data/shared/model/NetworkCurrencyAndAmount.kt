package com.fernandohbrasil.starlingbanksandbox.data.shared.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkCurrencyAndAmount(
    val currency: String?,
    val minorUnits: Long?,
)
