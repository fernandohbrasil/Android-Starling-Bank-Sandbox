package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.request.NetworkTransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest

interface DomainToNetworkTransactionsRequestMapper {
    fun map(transactionsRequest: TransactionsRequest): NetworkTransactionsRequest
}
