package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount

data class AddToSavingsGoalRequest(
    val amount: CurrencyAndAmount,
)