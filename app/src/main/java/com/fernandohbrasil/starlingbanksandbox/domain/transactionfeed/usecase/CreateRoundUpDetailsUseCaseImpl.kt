package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.shared.extensions.isPositive
import com.fernandohbrasil.starlingbanksandbox.domain.shared.extensions.roundUpToPound
import com.fernandohbrasil.starlingbanksandbox.domain.shared.filter.TransactionFilter
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionRoundUp

class CreateRoundUpDetailsUseCaseImpl(
    private val transactionFilter: TransactionFilter,
) : CreateRoundUpDetailsUseCase {

    override operator fun invoke(transactions: List<Transaction>): List<TransactionRoundUp> {
        return transactionFilter.filterForRoundUp(transactions)
            .map { transaction ->
                val roundUpAmount = transaction.amount.roundUpToPound()
                TransactionRoundUp(
                    transaction = transaction,
                    originalAmount = transaction.amount,
                    roundUpAmount = roundUpAmount,
                )
            }
            .filter { it.roundUpAmount.isPositive() }
    }
}
