package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction

interface CalculateRoundUp {
    operator fun invoke(transactions: List<Transaction>): CurrencyAndAmount
}
