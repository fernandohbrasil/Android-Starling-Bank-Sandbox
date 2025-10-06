package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction

interface NetworkToDomainTransactionsMapper {
    fun map(networkTransactions: NetworkTransactions): List<Transaction>
}
