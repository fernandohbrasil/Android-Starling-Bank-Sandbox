package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface AddMoneyToSavingsGoal {
    suspend operator fun invoke(
        accountUid: String,
        savingsGoalUid: String,
        amount: CurrencyAndAmount
    ): StarlingApiResult<AddToSavingsGoalResponse, StarlingError>
}
