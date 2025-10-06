package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction

class NetworkToDomainTransactionsMapperImpl(
    private val networkToDomainTransactionMapper: NetworkToDomainTransactionMapper
) : NetworkToDomainTransactionsMapper {

    override fun map(networkTransactions: NetworkTransactions): List<Transaction> {
        return networkTransactions.feedItems?.map {
            networkToDomainTransactionMapper.map(it)
        } ?: emptyList()
    }
}
