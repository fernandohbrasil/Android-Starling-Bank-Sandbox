package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class CreateSavingsGoalImpl(
    private val repository: SavingsGoalsRepository,
) : CreateSavingsGoal {

    override suspend fun invoke(
        accountUid: String,
        savingsGoalName: String,
        currency: String,
    ): StarlingApiResult<CreateSavingsGoalResponse, StarlingError> {
        val createRequest = CreateSavingsGoalRequest(
            name = savingsGoalName, 
            currency = currency,
        )
        return repository.createSavingsGoal(accountUid, createRequest)
    }
}
