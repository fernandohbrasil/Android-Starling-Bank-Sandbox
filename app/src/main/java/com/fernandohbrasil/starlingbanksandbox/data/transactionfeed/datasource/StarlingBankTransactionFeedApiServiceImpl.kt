package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource

import com.fernandohbrasil.starlingbanksandbox.data.shared.networkThrowableToErrorMapper
import com.fernandohbrasil.starlingbanksandbox.data.shared.runSuspendCatching
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.request.NetworkTransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class StarlingBankTransactionFeedApiServiceImpl(
    private val starlingBankTransactionFeedApi: StarlingBankTransactionFeedApi,
) : StarlingBankTransactionFeedApiService {

    override suspend fun getTransactionsBetween(
        networkTransactionsRequest: NetworkTransactionsRequest,
    ): StarlingApiResult<NetworkTransactions, StarlingError> {
        return runSuspendCatching(::networkThrowableToErrorMapper) {
            starlingBankTransactionFeedApi.getTransactionsBetween(
                accountUid = networkTransactionsRequest.accountUid,
                minTransactionTimestamp = networkTransactionsRequest.minTransactionTimestamp,
                maxTransactionTimestamp = networkTransactionsRequest.maxTransactionTimestamp,
            )
        }
    }
}
