package com.fernandohbrasil.starlingbanksandbox.domain.shared.filter

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionDirection

class OutTransactionFilter : TransactionFilter {
    
    override fun filterForRoundUp(transactions: List<Transaction>): List<Transaction> {
        return transactions.filter { it.direction == TransactionDirection.OUT }
    }
}
