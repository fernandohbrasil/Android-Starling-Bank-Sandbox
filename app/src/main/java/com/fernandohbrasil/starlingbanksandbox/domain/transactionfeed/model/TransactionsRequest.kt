package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model

data class TransactionsRequest(
    val accountUid: String,
    val minTransactionTimestamp: String,
    val maxTransactionTimestamp: String,
)
