package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface SavingsGoalsRepository {

    suspend fun getSavingsGoals(
        accountUid: String,
    ): StarlingApiResult<List<SavingsGoal>, StarlingError>

    suspend fun createSavingsGoal(
        accountUid: String,
        createSavingsGoalRequest: CreateSavingsGoalRequest,
    ): StarlingApiResult<CreateSavingsGoalResponse, StarlingError>

    suspend fun transferToSavingsGoal(
        accountUid: String,
        savingsGoalUid: String,
        transferUid: String,
        addToSavingsGoalRequest: AddToSavingsGoalRequest,
    ): StarlingApiResult<AddToSavingsGoalResponse, StarlingError>
}
