package com.fernandohbrasil.starlingbanksandbox.presentation.roundup.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fernandohbrasil.starlingbanksandbox.presentation.account.model.AccountUiState
import com.fernandohbrasil.starlingbanksandbox.presentation.account.viewmodel.AccountViewModel
import com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.model.SavingsUiState
import com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.viewmodel.SavingsViewModel
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionUiState
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.viewmodel.TransactionViewModel
import com.fernandohbrasil.starlingbanksandbox.ui.theme.AndroidStarlingBankSandboxTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val accountViewModel: AccountViewModel by viewModel()
    private val transactionViewModel: TransactionViewModel by viewModel()
    private val savingsViewModel: SavingsViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val accountUiState by accountViewModel.uiState.collectAsStateWithLifecycle(AccountUiState(isLoading = true))
            val transactionUiState by transactionViewModel.uiState.collectAsStateWithLifecycle(TransactionUiState())
            val savingsUiState by savingsViewModel.uiState.collectAsStateWithLifecycle(SavingsUiState())

            AndroidStarlingBankSandboxTheme {
                Scaffold(modifier = Modifier.Companion.fillMaxSize()) { innerPadding ->
                    RoundUpScreen(
                        modifier = Modifier.Companion.padding(innerPadding),
                        accountUiState = accountUiState,
                        transactionUiState = transactionUiState,
                        savingsUiState = savingsUiState,
                        onAccountSelected = accountViewModel::selectAccount,
                        onPreviousWeek = transactionViewModel::selectPreviousWeek,
                        onNextWeek = transactionViewModel::selectNextWeek,
                        onCurrentWeek = transactionViewModel::selectCurrentWeek,
                        onSearchTransactions = transactionViewModel::loadTransactionsForSelectedWeek,
                        onClearErrors = ::onClearError,
                        onClearSavingsResult = savingsViewModel::clearResult,
                        onLoadSavingsGoals = savingsViewModel::loadSavingsGoals,
                        onExecuteRoundUpAndSave = savingsViewModel::executeRoundUpAndSave,
                        onTransferToExistingGoal = savingsViewModel::transferRoundUpToExistingSavingsGoal,
                    )
                }
            }
        }
    }

    private fun onClearError() {
        accountViewModel.clearError()
        transactionViewModel.clearFetchResult()
    }
}
