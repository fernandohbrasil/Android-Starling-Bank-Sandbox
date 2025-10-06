package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model

data class CreateSavingsGoalRequest(
    val name: String,
    val currency: String,
)
