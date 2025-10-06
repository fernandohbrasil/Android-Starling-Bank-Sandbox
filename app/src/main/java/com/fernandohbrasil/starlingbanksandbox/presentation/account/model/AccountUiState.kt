package com.fernandohbrasil.starlingbanksandbox.presentation.account.model

import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account

data class AccountUiState(
    val accounts: List<Account> = emptyList(),
    val selected: Account? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)
