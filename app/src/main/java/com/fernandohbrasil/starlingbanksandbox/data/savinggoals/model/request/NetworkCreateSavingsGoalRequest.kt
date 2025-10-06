package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkCreateSavingsGoalRequest(
    val name: String?,
    val currency: String?,
)
