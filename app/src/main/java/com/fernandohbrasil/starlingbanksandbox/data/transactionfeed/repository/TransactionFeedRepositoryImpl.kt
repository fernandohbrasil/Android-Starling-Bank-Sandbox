package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.repository

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource.StarlingBankTransactionFeedApiService
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.DomainToNetworkTransactionsRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionListResultMapper
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.repository.TransactionFeedRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class TransactionFeedRepositoryImpl(
    private val apiService: StarlingBankTransactionFeedApiService,
    private val domainToNetworkTransactionsRequestMapper: DomainToNetworkTransactionsRequestMapper,
    private val networkToDomainTransactionListResultMapper: NetworkToDomainTransactionListResultMapper,
) : TransactionFeedRepository {

    override suspend fun getTransactionsBetween(
        transactionsRequest: TransactionsRequest,
    ): StarlingApiResult<List<Transaction>, StarlingError> {
        return networkToDomainTransactionListResultMapper.map(
            apiService.getTransactionsBetween(domainToNetworkTransactionsRequestMapper.map(transactionsRequest)),
        )
    }
}
