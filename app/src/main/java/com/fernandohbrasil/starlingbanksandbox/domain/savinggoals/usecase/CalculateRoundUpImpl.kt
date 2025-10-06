package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.shared.extensions.plus
import com.fernandohbrasil.starlingbanksandbox.domain.shared.extensions.roundUpToPound
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.shared.filter.TransactionFilter
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction

class CalculateRoundUpImpl(
    private val transactionFilter: TransactionFilter,
) : CalculateRoundUp {

    override operator fun invoke(transactions: List<Transaction>): CurrencyAndAmount {
        return transactionFilter.filterForRoundUp(transactions)
            .map { transaction -> transaction.amount.roundUpToPound() }
            .fold(CurrencyAndAmount("GBP", 0)) { acc, roundUp -> acc + roundUp }
    }
}
