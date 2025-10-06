package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkSavingsGoals(
    val savingsGoalList: List<NetworkSavingsGoal>?
)
