package com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingOperationResult
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.AddMoneyToSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CalculateRoundUp
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CreateSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.GetSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.model.SavingsUiState
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SavingsViewModel(
    private val calculateRoundUp: CalculateRoundUp,
    private val getSavingsGoals: GetSavingsGoals,
    private val createSavingsGoal: CreateSavingsGoal,
    private val addMoneyToSavingsGoal: AddMoneyToSavingsGoal,
) : ViewModel() {

    private companion object {
        const val ACTIVE = "ACTIVE"
    }

    private val _uiState = MutableStateFlow(SavingsUiState())
    val uiState: Flow<SavingsUiState> = _uiState.asStateFlow()

    fun executeRoundUpAndSave(
        accountUid: String,
        accountCurrency: String,
        transactions: List<Transaction>,
        savingsGoalName: String,
    ) {
        viewModelScope.launch {
            val roundUpAmount = startRoundUpOrAbort(transactions) ?: return@launch

            when (val createResult = createSavingsGoal(accountUid, savingsGoalName, accountCurrency)) {
                is StarlingApiResult.Success -> transferAmountToGoal(
                    accountUid = accountUid,
                    savingsGoalUid = createResult.value.savingsGoalUid,
                    amount = roundUpAmount,
                )
                is StarlingApiResult.Failure -> handleCreateSavingsGoalFailure(createResult)
            }
        }
    }

    private fun startRoundUpOrAbort(transactions: List<Transaction>): CurrencyAndAmount? {
        setSavingState()
        val amount = calculateRoundUp(transactions)
        if (amount.minorUnits <= 0) {
            _uiState.update { it.copy(lastResult = SavingOperationResult.NoEligibleTransactions, isSaving = false) }
            return null
        }
        return amount
    }

    private fun setSavingState() {
        _uiState.update { it.copy(isSaving = true, lastResult = null) }
    }

    private suspend fun transferAmountToGoal(
        accountUid: String,
        savingsGoalUid: String,
        amount: CurrencyAndAmount,
    ) {
        when (val result = addMoneyToSavingsGoal(accountUid, savingsGoalUid, amount)) {
            is StarlingApiResult.Success -> handleAddMoneyToSavingsGoalSuccess(accountUid)
            is StarlingApiResult.Failure -> {
                _uiState.update { it.copy(lastResult = SavingOperationResult.Failure(result.error.message)) }
            }
        }
        _uiState.update { it.copy(isSaving = false) }
    }

    private fun handleAddMoneyToSavingsGoalSuccess(accountUid: String) {
        _uiState.update { it.copy(lastResult = SavingOperationResult.Success) }
        loadSavingsGoals(accountUid)
    }

    fun loadSavingsGoals(accountUid: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingGoals = true) }
            when (val result = getSavingsGoals(accountUid)) {
                is StarlingApiResult.Success -> {
                    val goals = result.value.filter { it.state == ACTIVE }
                    _uiState.update { it.copy(goals = goals) }
                }
                is StarlingApiResult.Failure -> {
                    _uiState.update { it.copy(lastResult = SavingOperationResult.Failure(result.error.message)) }
                }
            }
            _uiState.update { it.copy(isLoadingGoals = false) }
        }
    }

    private fun handleCreateSavingsGoalFailure(createResult: StarlingApiResult.Failure<StarlingError>) {
        _uiState.update { it.copy(lastResult = SavingOperationResult.Failure(createResult.error.message), isSaving = false) }
    }

    fun transferRoundUpToExistingSavingsGoal(
        accountUid: String,
        savingsGoalUid: String,
        transactions: List<Transaction>,
    ) {
        viewModelScope.launch {
            val roundUpAmount = startRoundUpOrAbort(transactions) ?: return@launch
            transferAmountToGoal(accountUid, savingsGoalUid, roundUpAmount)
        }
    }

    fun clearResult() {
        _uiState.update { it.copy(lastResult = null) }
    }
}
