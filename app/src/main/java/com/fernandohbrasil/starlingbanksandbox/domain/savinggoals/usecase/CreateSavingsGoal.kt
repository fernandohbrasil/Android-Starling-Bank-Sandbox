package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface CreateSavingsGoal {
    suspend operator fun invoke(
        accountUid: String,
        savingsGoalName: String,
        currency: String
    ): StarlingApiResult<CreateSavingsGoalResponse, StarlingError>
}
