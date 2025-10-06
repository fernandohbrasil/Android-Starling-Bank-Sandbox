package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response

import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkSavingsGoal(
    val savingsGoalUid: String?,
    val name: String?,
    val totalSaved: NetworkCurrencyAndAmount?,
    val state: String?,
)
