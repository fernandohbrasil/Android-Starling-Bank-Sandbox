package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkAddToSavingsGoalResponse(
    val transferUid: String?,
    val success: Boolean?,
)
