package com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.CreateRoundUpDetailsUseCase
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.GetWeeklyTransactions
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionFetchResult
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionUiState
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class TransactionViewModel(
    private val getWeeklyTransactions: GetWeeklyTransactions,
    private val createRoundUpDetailsUseCase: CreateRoundUpDetailsUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(TransactionUiState())
    val uiState: Flow<TransactionUiState> = _uiState.asStateFlow()

    init {
        selectCurrentWeek()
    }

    fun selectCurrentWeek() {
        val now = LocalDateTime.now()
        val startOfWeek = now.minusDays(now.dayOfWeek.value - 1L).withHour(0).withMinute(0).withSecond(0).withNano(0)
        val endOfWeek = startOfWeek.plusDays(6).withHour(23).withMinute(59).withSecond(59).withNano(999999999)

        _uiState.update { it.copy(selectedWeekStart = startOfWeek, selectedWeekEnd = endOfWeek) }
    }

    fun loadTransactionsForSelectedWeek(accountUid: String) {
        val startDate = _uiState.value.selectedWeekStart
        val endDate = _uiState.value.selectedWeekEnd

        if (startDate != null && endDate != null) {
            viewModelScope.launch {
                _uiState.update { it.copy(isLoading = true, lastFetchResult = null) }

                when (val result = getWeeklyTransactions(accountUid, startDate, endDate)) {
                    is StarlingApiResult.Success -> handleGetWeeklyTransactionsSuccess(result)
                    is StarlingApiResult.Failure -> _uiState.update {
                        it.copy(lastFetchResult = TransactionFetchResult.Failure(result.error.message))
                    }
                }
                _uiState.update { it.copy(isLoading = false, hasSearched = true) }
            }
        }
    }

    private fun handleGetWeeklyTransactionsSuccess(result: StarlingApiResult.Success<List<Transaction>>) {
        val transactions = result.value
        val roundUpDetails = createRoundUpDetailsUseCase(transactions)

        val total = roundUpDetails.sumOf { it.roundUpAmount.minorUnits }
        _uiState.update {
            it.copy(
                rawTransactions = transactions,
                weeklyTransactions = roundUpDetails,
                totalRoundUpMinorUnits = total,
                lastFetchResult = when {
                    transactions.isEmpty() -> TransactionFetchResult.SuccessNoTransactions
                    roundUpDetails.isEmpty() -> TransactionFetchResult.SuccessNoEligibleRoundUps
                    else -> TransactionFetchResult.SuccessWithRoundUps
                },
            )
        }
    }

    fun selectPreviousWeek() {
        val currentStart = _uiState.value.selectedWeekStart ?: return
        val newStart = currentStart.minusWeeks(1)
        val newEnd = newStart.plusDays(6).withHour(23).withMinute(59).withSecond(59).withNano(999999999)
        _uiState.update { it.copy(selectedWeekStart = newStart, selectedWeekEnd = newEnd) }
    }

    fun selectNextWeek() {
        val currentStart = _uiState.value.selectedWeekStart ?: return
        val newStart = currentStart.plusWeeks(1)
        val newEnd = newStart.plusDays(6).withHour(23).withMinute(59).withSecond(59).withNano(999999999)
        _uiState.update { it.copy(selectedWeekStart = newStart, selectedWeekEnd = newEnd) }
    }

    fun clearFetchResult() {
        _uiState.update { it.copy(lastFetchResult = null) }
    }
}