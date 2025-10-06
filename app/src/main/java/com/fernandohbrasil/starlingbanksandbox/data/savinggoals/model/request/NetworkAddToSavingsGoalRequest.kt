package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request

import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkAddToSavingsGoalRequest(
    val amount: NetworkCurrencyAndAmount?,
)
