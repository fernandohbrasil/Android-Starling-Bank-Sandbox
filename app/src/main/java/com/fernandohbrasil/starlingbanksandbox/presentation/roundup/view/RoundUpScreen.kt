package com.fernandohbrasil.starlingbanksandbox.presentation.roundup.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.fernandohbrasil.starlingbanksandbox.R
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingOperationResult.Failure
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingOperationResult.NoEligibleTransactions
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingOperationResult.Success
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.presentation.account.model.AccountUiState
import com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.model.SavingsUiState
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionFetchResult
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionFetchResult.SuccessNoEligibleRoundUps
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionFetchResult.SuccessNoTransactions
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionUiState
import java.util.Locale

@Composable
fun RoundUpScreen(
    modifier: Modifier = Modifier,
    accountUiState: AccountUiState,
    transactionUiState: TransactionUiState,
    savingsUiState: SavingsUiState,
    onAccountSelected: (Account) -> Unit,
    onPreviousWeek: () -> Unit,
    onNextWeek: () -> Unit,
    onCurrentWeek: () -> Unit,
    onSearchTransactions: (accountUid: String) -> Unit,
    onClearErrors: () -> Unit,
    onClearSavingsResult: () -> Unit,
    onLoadSavingsGoals: (accountUid: String) -> Unit,
    onExecuteRoundUpAndSave: (accountUid: String, currency: String, transactions: List<Transaction>, goalName: String) -> Unit,
    onTransferToExistingGoal: (accountUid: String, savingsGoalUid: String, transactions: List<Transaction>) -> Unit,
) {

    val showLoading = accountUiState.isLoading
    val showTransactionsLoading = transactionUiState.isLoading
    val snackbarHostState = remember { SnackbarHostState() }
    var showTransactionDetails by remember { mutableStateOf(false) }

    BuildSnackBar(
        accountUiState = accountUiState,
        transactionUiState = transactionUiState,
        savingsUiState = savingsUiState,
        showTransactionsLoading = showTransactionsLoading,
        onClearErrors = onClearErrors,
        onClearSavingsResult = onClearSavingsResult,
        snackbarHostState = snackbarHostState,
    )

    val scrollState = rememberScrollState()
    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.round_up_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            if (showLoading && accountUiState.accounts.isEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.loading_accounts),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    }
                }
            } else if (accountUiState.accounts.isNotEmpty()) {
                AccountSelectionCard(
                    accounts = accountUiState.accounts,
                    selectedAccount = accountUiState.selected,
                    onAccountSelected = onAccountSelected,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            WeekSelectorCard(
                selectedWeekStart = transactionUiState.selectedWeekStart,
                selectedWeekEnd = transactionUiState.selectedWeekEnd,
                onPreviousWeek = onPreviousWeek,
                onNextWeek = onNextWeek,
                onCurrentWeek = onCurrentWeek,
                modifier = Modifier.padding(bottom = 16.dp),
            )

            // search transactions
            Button(
                onClick = {
                    accountUiState.selected?.let { account ->
                        onSearchTransactions(account.accountUid)
                    }
                },
                enabled = accountUiState.selected != null
                    && transactionUiState.selectedWeekStart != null
                    && !transactionUiState.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                if (transactionUiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                } else {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(stringResource(R.string.search_transactions))
            }

            // Transaction Details
            if (transactionUiState.weeklyTransactions.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.transaction_details),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    TextButton(
                        onClick = { showTransactionDetails = !showTransactionDetails }
                    ) {
                        Text(
                            text = if (showTransactionDetails) stringResource(R.string.hide_details) else stringResource(R.string.show_details),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                if (showTransactionDetails) {
                    LazyColumn(
                        modifier = Modifier
                            .height(400.dp)
                            .padding(bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(transactionUiState.weeklyTransactions) { roundUp ->
                            TransactionRoundUpCard(roundUp = roundUp)
                        }
                    }
                }
            }

            // Round Up Summary
            RoundUpSummaryCard(
                totalRoundUp = "£" + String.format(Locale.UK, "%.2f", transactionUiState.totalRoundUpMinorUnits / 100.0),
                transactionCount = transactionUiState.weeklyTransactions.size,
                isLoading = showTransactionsLoading,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Savings Goal Selection
            if (transactionUiState.weeklyTransactions.isNotEmpty()) {
                SavingsGoalSelectionCard(
                    account = accountUiState.selected,
                    totalRoundUpAmount = "£" + String.format(
                        Locale.UK,
                        "%.2f",
                        transactionUiState.totalRoundUpMinorUnits / 100.0
                    ),
                    rawTransactions = transactionUiState.rawTransactions,
                    savingsUiState = savingsUiState,
                    onLoadSavingsGoals = onLoadSavingsGoals,
                    onExecuteRoundUpAndSave = onExecuteRoundUpAndSave,
                    onTransferToExistingGoal = onTransferToExistingGoal,
                    scrollState = scrollState,
                    modifier = Modifier.padding(bottom = 16.dp),
                )
            }
        }
    }
}

@Composable
private fun BuildSnackBar(
    accountUiState: AccountUiState,
    transactionUiState: TransactionUiState,
    savingsUiState: SavingsUiState,
    showTransactionsLoading: Boolean,
    onClearErrors: () -> Unit,
    onClearSavingsResult: () -> Unit,
    snackbarHostState: SnackbarHostState,
) {
    val context = LocalContext.current
    val combinedKey = Triple(
        accountUiState.error ?: (transactionUiState.lastFetchResult as? TransactionFetchResult.Failure)?.message,
        savingsUiState.lastResult,
        if (showTransactionsLoading) null else transactionUiState.lastFetchResult
    )
    LaunchedEffect(combinedKey) {
        var message: String? = null
        when {
            combinedKey.first != null -> {
                message = combinedKey.first
                onClearErrors()
            }
            combinedKey.second != null -> {
                val result = combinedKey.second
                message = when (result) {
                    is Success -> context.getString(R.string.round_up_saved_successfully)
                    is NoEligibleTransactions -> context.getString(R.string.no_eligible_transactions)
                    is Failure -> context.getString(R.string.failed_with_message, result.errorMessage)
                    else -> null
                }
                onClearSavingsResult()
            }
            combinedKey.third == SuccessNoTransactions -> message = context.getString(R.string.no_transactions_for_week)
            combinedKey.third == SuccessNoEligibleRoundUps -> message =
                context.getString(R.string.no_eligible_transactions_for_week)
        }
        message?.let {
            snackbarHostState.showSnackbar(
                message = it,
                duration = SnackbarDuration.Short
            )
        }
    }
}
