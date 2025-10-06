package com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model

sealed class TransactionFetchResult {
    data object SuccessWithRoundUps : TransactionFetchResult()
    data object SuccessNoTransactions : TransactionFetchResult()
    data object SuccessNoEligibleRoundUps : TransactionFetchResult()
    data class Failure(val message: String) : TransactionFetchResult()
}
