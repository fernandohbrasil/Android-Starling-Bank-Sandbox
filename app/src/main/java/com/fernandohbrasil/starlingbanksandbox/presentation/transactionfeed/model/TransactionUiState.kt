package com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionRoundUp
import java.time.LocalDateTime

data class TransactionUiState(
    val rawTransactions: List<Transaction> = emptyList(),
    val weeklyTransactions: List<TransactionRoundUp> = emptyList(),
    val totalRoundUpMinorUnits: Long = 0,
    val selectedWeekStart: LocalDateTime? = null,
    val selectedWeekEnd: LocalDateTime? = null,
    val isLoading: Boolean = false,
    val hasSearched: Boolean = false,
    val lastFetchResult: TransactionFetchResult? = null,
)
