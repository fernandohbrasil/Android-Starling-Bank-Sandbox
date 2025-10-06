package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkCreateSavingsGoalResponse(
    val savingsGoalUid: String?,
    val success: Boolean?,
)
