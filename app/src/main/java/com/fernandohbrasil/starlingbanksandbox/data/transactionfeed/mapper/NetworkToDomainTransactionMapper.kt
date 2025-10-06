package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction

interface NetworkToDomainTransactionMapper {
    fun map(networkTransaction: NetworkTransaction): Transaction
}
