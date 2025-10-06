package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkCreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkAddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult

interface StarlingBankSavingsGoalsApiService {

    suspend fun getSavingsGoals(
        accountUid: String,
    ): StarlingApiResult<NetworkSavingsGoals, StarlingError>

    suspend fun createSavingsGoal(
        accountUid: String,
        networkCreateSavingsGoalRequest: NetworkCreateSavingsGoalRequest,
    ): StarlingApiResult<NetworkCreateSavingsGoalResponse, StarlingError>

    suspend fun addToSavingsGoal(
        accountUid: String,
        savingsGoalUid: String,
        transferUid: String,
        networkAddToSavingsGoalRequest: NetworkAddToSavingsGoalRequest,
    ): StarlingApiResult<NetworkAddToSavingsGoalResponse, StarlingError>
}
