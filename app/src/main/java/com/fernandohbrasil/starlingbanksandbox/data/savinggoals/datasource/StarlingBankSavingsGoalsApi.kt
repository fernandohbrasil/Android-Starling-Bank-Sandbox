package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkCreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkAddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface StarlingBankSavingsGoalsApi {

    @GET("account/{accountUid}/savings-goals")
    suspend fun getSavingsGoals(
        @Path("accountUid") accountUid: String,
    ): NetworkSavingsGoals

    @PUT("account/{accountUid}/savings-goals")
    suspend fun createSavingsGoal(
        @Path("accountUid") accountUid: String,
        @Body networkCreateSavingsGoalRequest: NetworkCreateSavingsGoalRequest,
    ): NetworkCreateSavingsGoalResponse

    @PUT("account/{accountUid}/savings-goals/{savingsGoalUid}/add-money/{transferUid}")
    suspend fun addToSavingsGoal(
        @Path("accountUid") accountUid: String,
        @Path("savingsGoalUid") savingsGoalUid: String,
        @Path("transferUid") transferUid: String,
        @Body networkAddToSavingsGoalRequest: NetworkAddToSavingsGoalRequest,
    ): NetworkAddToSavingsGoalResponse
}