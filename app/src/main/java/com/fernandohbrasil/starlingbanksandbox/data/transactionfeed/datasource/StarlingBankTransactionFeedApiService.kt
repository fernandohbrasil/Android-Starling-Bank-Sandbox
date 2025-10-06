package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.request.NetworkTransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface StarlingBankTransactionFeedApiService {

    suspend fun getTransactionsBetween(
        networkTransactionsRequest: NetworkTransactionsRequest,
    ): StarlingApiResult<NetworkTransactions, StarlingError>
}
