package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount

data class SavingsGoal(
    val savingsGoalUid: String,
    val name: String,
    val totalSaved: CurrencyAndAmount,
    val state: String,
)
