package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount

data class TransactionRoundUp(
    val transaction: Transaction,
    val originalAmount: CurrencyAndAmount,
    val roundUpAmount: CurrencyAndAmount,
)
