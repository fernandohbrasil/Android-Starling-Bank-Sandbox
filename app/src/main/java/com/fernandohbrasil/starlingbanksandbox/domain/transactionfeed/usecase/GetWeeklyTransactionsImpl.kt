package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.repository.TransactionFeedRepository
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class GetWeeklyTransactionsImpl(
    private val repository: TransactionFeedRepository,
) : GetWeeklyTransactions {

    override suspend fun invoke(
        accountUid: String,
        startDateTime: LocalDateTime,
        endDateTime: LocalDateTime,
    ): StarlingApiResult<List<Transaction>, StarlingError> {
        val formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
        val minTimestamp = startDateTime.format(formatter) + "Z"
        val maxTimestamp = endDateTime.format(formatter) + "Z"
        
        val transactionsRequest = TransactionsRequest(
            accountUid = accountUid,
            minTransactionTimestamp = minTimestamp,
            maxTransactionTimestamp = maxTimestamp,
        )
        
        return repository.getTransactionsBetween(transactionsRequest)
    }
}
