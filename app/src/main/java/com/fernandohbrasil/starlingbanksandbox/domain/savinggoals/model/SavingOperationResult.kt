package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model

sealed class SavingOperationResult {
    data object Success : SavingOperationResult()
    data class Failure(val errorMessage: String) : SavingOperationResult()
    data object NoEligibleTransactions : SavingOperationResult()
}
