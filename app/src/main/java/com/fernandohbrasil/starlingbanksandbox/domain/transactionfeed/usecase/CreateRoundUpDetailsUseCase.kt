package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionRoundUp

interface CreateRoundUpDetailsUseCase {
    operator fun invoke(transactions: List<Transaction>): List<TransactionRoundUp>
}
