package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkTransactions(
    val feedItems: List<NetworkTransaction>?,
)