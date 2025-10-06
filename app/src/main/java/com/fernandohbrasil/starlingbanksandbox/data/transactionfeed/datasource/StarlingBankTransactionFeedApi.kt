package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface StarlingBankTransactionFeedApi {

    @GET("feed/account/{accountUid}/settled-transactions-between")
    suspend fun getTransactionsBetween(
        @Path("accountUid") accountUid: String,
        @Query("minTransactionTimestamp") minTransactionTimestamp: String,
        @Query("maxTransactionTimestamp") maxTransactionTimestamp: String,
    ): NetworkTransactions
}
