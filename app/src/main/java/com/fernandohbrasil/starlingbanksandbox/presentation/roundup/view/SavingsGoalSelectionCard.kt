package com.fernandohbrasil.starlingbanksandbox.presentation.roundup.view

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.fernandohbrasil.starlingbanksandbox.R
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.shared.extensions.toMajorUnits
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.model.SavingsUiState

@Composable
fun SavingsGoalSelectionCard(
    account: Account?,
    totalRoundUpAmount: String,
    rawTransactions: List<Transaction>,
    savingsUiState: SavingsUiState,
    onLoadSavingsGoals: (accountUid: String) -> Unit,
    onExecuteRoundUpAndSave: (accountUid: String, currency: String, transactions: List<Transaction>, goalName: String) -> Unit,
    onTransferToExistingGoal: (accountUid: String, savingsGoalUid: String, transactions: List<Transaction>) -> Unit,
    scrollState: ScrollState,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    var showGoalsList by remember { mutableStateOf(false) }

    LaunchedEffect(showGoalsList) {
        if (showGoalsList) {
            scrollState.animateScrollTo(scrollState.maxValue)
        }
    }

    var showCreateNewDialog by remember { mutableStateOf(false) }
    var showTransferDialog by remember { mutableStateOf(false) }
    var selectedGoal by remember { mutableStateOf<SavingsGoal?>(null) }

    LaunchedEffect(account) {
        account?.let {
            onLoadSavingsGoals(it.accountUid)
        }
    }
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.save_amount_to_savings_goal, totalRoundUpAmount),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Text(
                text = stringResource(R.string.choose_where_to_save),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            if (savingsUiState.goals.isNotEmpty()) {
                OutlinedButton(
                    onClick = { showGoalsList = !showGoalsList },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Box(modifier = Modifier.size(16.dp)) {
                        if (savingsUiState.isLoadingGoals) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        if (showGoalsList) stringResource(R.string.hide_existing_goals) else stringResource(
                            R.string.select_existing_savings_goal,
                            savingsUiState.goals.size
                        )
                    )
                }

                if (showGoalsList) {
                    LazyColumn(
                        modifier = Modifier
                            .height(200.dp)
                            .padding(bottom = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(savingsUiState.goals) { goal ->
                            OutlinedButton(
                                onClick = {
                                    selectedGoal = goal
                                    showTransferDialog = true
                                    showGoalsList = false
                                },
                                enabled = !savingsUiState.isSaving,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Text(goal.name, fontWeight = FontWeight.Medium)
                                    Text(
                                        stringResource(R.string.saved_amount, "£${goal.totalSaved.toMajorUnits()}"),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    showCreateNewDialog = true
                },
                enabled = !savingsUiState.isSaving,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.size(16.dp)) {
                    if (savingsUiState.isSaving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.create_new_savings_goal))
            }
        }
    }

    if (showTransferDialog && selectedGoal != null) {
        AlertDialog(
            onDismissRequest = {
                showTransferDialog = false
                selectedGoal = null
            },
            confirmButton = {
                Button(
                    onClick = {
                        account?.let {
                            onTransferToExistingGoal(
                                it.accountUid,
                                selectedGoal!!.savingsGoalUid,
                                rawTransactions
                            )
                        }
                        showTransferDialog = false
                        selectedGoal = null
                    }
                ) {
                    Text(stringResource(R.string.add_money))
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        showTransferDialog = false
                        selectedGoal = null
                    }
                ) { Text(stringResource(R.string.cancel)) }
            },
            title = {
                Text(
                    text = stringResource(R.string.confirm_transfer),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.add_amount_to_goal, totalRoundUpAmount, selectedGoal!!.name),
                    style = MaterialTheme.typography.bodyLarge
                )
            },
        )
    }

    if (showCreateNewDialog) {
        var goalName by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showCreateNewDialog = false },
            confirmButton = {
                Button(
                    onClick = {
                        account?.let {
                            val defaultName =
                                context.getString(R.string.default_round_up_goal_name, savingsUiState.goals.size + 1)
                            val name = goalName.ifBlank { defaultName }
                            val accountCurrency = it.currency
                            onExecuteRoundUpAndSave(it.accountUid, accountCurrency, rawTransactions, name)
                        }
                        showCreateNewDialog = false
                    }
                ) {
                    Text(stringResource(R.string.create_goal))
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { showCreateNewDialog = false }) { Text(stringResource(R.string.cancel)) }
            },
            title = {
                Text(
                    text = stringResource(R.string.create_new_savings_goal),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        stringResource(R.string.create_new_goal_and_add, totalRoundUpAmount),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = goalName,
                        onValueChange = { goalName = it },
                        label = { Text(stringResource(R.string.goal_name_label)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
        )
    }
}
