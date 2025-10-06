package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource

import com.fernandohbrasil.starlingbanksandbox.data.shared.networkThrowableToErrorMapper
import com.fernandohbrasil.starlingbanksandbox.data.shared.runSuspendCatching
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkAddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkCreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class StarlingBankSavingsGoalsApiServiceImpl(
    private val starlingBankSavingsGoalsApi: StarlingBankSavingsGoalsApi,
) : StarlingBankSavingsGoalsApiService {

    override suspend fun getSavingsGoals(
        accountUid: String,
    ): StarlingApiResult<NetworkSavingsGoals, StarlingError> {
        return runSuspendCatching(::networkThrowableToErrorMapper) {
            starlingBankSavingsGoalsApi.getSavingsGoals(accountUid)
        }
    }

    override suspend fun createSavingsGoal(
        accountUid: String,
        networkCreateSavingsGoalRequest: NetworkCreateSavingsGoalRequest,
    ): StarlingApiResult<NetworkCreateSavingsGoalResponse, StarlingError> {
        return runSuspendCatching(::networkThrowableToErrorMapper) {
            starlingBankSavingsGoalsApi.createSavingsGoal(
                accountUid,
                networkCreateSavingsGoalRequest,
            )
        }
    }

    override suspend fun addToSavingsGoal(
        accountUid: String,
        savingsGoalUid: String,
        transferUid: String,
        networkAddToSavingsGoalRequest: NetworkAddToSavingsGoalRequest,
    ): StarlingApiResult<NetworkAddToSavingsGoalResponse, StarlingError> {
        return runSuspendCatching(::networkThrowableToErrorMapper) {
            starlingBankSavingsGoalsApi.addToSavingsGoal(
                accountUid,
                savingsGoalUid,
                transferUid,
                networkAddToSavingsGoalRequest,
            )
        }
    }
}
