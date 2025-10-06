package com.fernandohbrasil.starlingbanksandbox.presentation.account.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.account.usecase.GetAccounts
import com.fernandohbrasil.starlingbanksandbox.presentation.account.model.AccountUiState
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AccountViewModel(
    private val getAccounts: GetAccounts,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AccountUiState(isLoading = true))
    val uiState: Flow<AccountUiState> = _uiState.asStateFlow()

    init {
        loadAccounts()
    }

    private fun loadAccounts() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            when (val result = getAccounts()) {
                is StarlingApiResult.Success -> handleGetAccountsSuccess(result)
                is StarlingApiResult.Failure -> handleGetAccountsError(result)
            }
            _uiState.update { it.copy(isLoading = false) }
        }
    }

    private fun handleGetAccountsSuccess(result: StarlingApiResult.Success<List<Account>>) {
        val firstAccount = result.value.firstOrNull()
        _uiState.update { it.copy(accounts = result.value, selected = firstAccount, error = null) }
    }

    fun selectAccount(account: Account) {
        _uiState.update { it.copy(selected = account) }
    }

    private fun handleGetAccountsError(result: StarlingApiResult.Failure<StarlingError>) {
        _uiState.update { it.copy(error = result.error.message) }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
