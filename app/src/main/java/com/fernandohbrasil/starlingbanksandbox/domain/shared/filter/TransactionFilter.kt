package com.fernandohbrasil.starlingbanksandbox.domain.shared.filter

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction

interface TransactionFilter {
    fun filterForRoundUp(transactions: List<Transaction>): List<Transaction>
}
