package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.request.NetworkTransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest

class DomainToNetworkTransactionsRequestMapperImpl : DomainToNetworkTransactionsRequestMapper {

    override fun map(transactionsRequest: TransactionsRequest): NetworkTransactionsRequest {
        return NetworkTransactionsRequest(
            accountUid = transactionsRequest.accountUid,
            minTransactionTimestamp = transactionsRequest.minTransactionTimestamp,
            maxTransactionTimestamp = transactionsRequest.maxTransactionTimestamp,
        )
    }
}
