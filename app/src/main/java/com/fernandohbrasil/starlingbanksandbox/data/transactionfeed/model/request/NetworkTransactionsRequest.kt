package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.request

data class NetworkTransactionsRequest(
    val accountUid: String,
    val minTransactionTimestamp: String,
    val maxTransactionTimestamp: String,
)
