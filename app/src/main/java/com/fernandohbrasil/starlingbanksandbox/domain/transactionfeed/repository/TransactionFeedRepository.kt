package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.repository

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface TransactionFeedRepository {

    suspend fun getTransactionsBetween(
        transactionsRequest: TransactionsRequest,
    ): StarlingApiResult<List<Transaction>, StarlingError>
}
