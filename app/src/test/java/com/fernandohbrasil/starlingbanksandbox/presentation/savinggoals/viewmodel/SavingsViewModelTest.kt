package com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.viewmodel

import app.cash.turbine.test
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingOperationResult
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.AddMoneyToSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CalculateRoundUp
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CreateSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.GetSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionDirection
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionStatus
import com.fernandohbrasil.starlingbanksandbox.testutils.CoroutinesTestRule
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever
import java.time.LocalDateTime

class SavingsViewModelTest {

    @Rule
    @JvmField
    val coroutinesTestRule = CoroutinesTestRule()

    @Mock
    private lateinit var calculateRoundUp: CalculateRoundUp

    @Mock
    private lateinit var getSavingsGoals: GetSavingsGoals

    @Mock
    private lateinit var createSavingsGoal: CreateSavingsGoal

    @Mock
    private lateinit var addMoneyToSavingsGoal: AddMoneyToSavingsGoal

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
    }

    @Test
    fun executeRoundUpAndSave_should_handleSuccessFlow() = runTest {
        val accountUid = "test-account-uid"
        val accountCurrency = "GBP"
        val transactions = listOf(createTransaction("uid1", CurrencyAndAmount("GBP", 1234L), TransactionDirection.OUT))
        val savingsGoalName = "Test Goal"
        val roundUpAmount = CurrencyAndAmount("GBP", 66L)
        val createResponse = CreateSavingsGoalResponse("savings-goal-uid", true)

        whenever(calculateRoundUp(transactions)).thenReturn(roundUpAmount)
        whenever(
            createSavingsGoal.invoke(accountUid, savingsGoalName, accountCurrency)
        ).thenReturn(
            StarlingApiResult.Success(createResponse)
        )
        whenever(
            addMoneyToSavingsGoal(accountUid, "savings-goal-uid", roundUpAmount)
        ).thenReturn(
            StarlingApiResult.Success(AddToSavingsGoalResponse("transfer-uid", true))
        )
        whenever(getSavingsGoals(accountUid)).thenReturn(StarlingApiResult.Success(emptyList()))

        val sut = SavingsViewModel(calculateRoundUp, getSavingsGoals, createSavingsGoal, addMoneyToSavingsGoal)

        sut.uiState.test {
            sut.executeRoundUpAndSave(accountUid, accountCurrency, transactions, savingsGoalName)
            awaitItem()
            val finalState = awaitItem()
            assertThat(finalState.isSaving).isFalse()
            assertThat(finalState.lastResult).isEqualTo(SavingOperationResult.Success)
        }
    }

    @Test
    fun executeRoundUpAndSave_should_handleNoEligibleTransactions() = runTest {
        val accountUid = "test-account-uid"
        val accountCurrency = "GBP"
        val transactions = listOf(createTransaction("uid1", CurrencyAndAmount("GBP", 1200L), TransactionDirection.OUT))
        val savingsGoalName = "Test Goal"
        val roundUpAmount = CurrencyAndAmount("GBP", 0L)

        whenever(calculateRoundUp(transactions)).thenReturn(roundUpAmount)

        val sut = SavingsViewModel(calculateRoundUp, getSavingsGoals, createSavingsGoal, addMoneyToSavingsGoal)

        sut.uiState.test {
            sut.executeRoundUpAndSave(accountUid, accountCurrency, transactions, savingsGoalName)
            awaitItem()
            val finalState = awaitItem()
            assertThat(finalState.isSaving).isFalse()
            assertThat(finalState.lastResult).isEqualTo(SavingOperationResult.NoEligibleTransactions)
        }
    }

    @Test
    fun executeRoundUpAndSave_should_handleCreateSavingsGoalFailure() = runTest {
        val accountUid = "test-account-uid"
        val accountCurrency = "GBP"
        val transactions = listOf(createTransaction("uid1", CurrencyAndAmount("GBP", 1234L), TransactionDirection.OUT))
        val savingsGoalName = "Test Goal"
        val roundUpAmount = CurrencyAndAmount("GBP", 66L)
        val error = StarlingError("Create failed", null)

        whenever(calculateRoundUp(transactions)).thenReturn(roundUpAmount)
        whenever(
            createSavingsGoal.invoke(accountUid, savingsGoalName, accountCurrency)
        ).thenReturn(
            StarlingApiResult.Failure(error)
        )

        val sut = SavingsViewModel(calculateRoundUp, getSavingsGoals, createSavingsGoal, addMoneyToSavingsGoal)

        sut.uiState.test {
            sut.executeRoundUpAndSave(accountUid, accountCurrency, transactions, savingsGoalName)
            awaitItem()
            val finalState = awaitItem()
            assertThat(finalState.isSaving).isFalse()
            assertThat(finalState.lastResult).isEqualTo(SavingOperationResult.Failure("Create failed"))
        }
    }

    @Test
    fun loadSavingsGoals_should_loadAndFilterActiveGoals() = runTest {
        val accountUid = "test-account-uid"
        val activeGoal = createSavingsGoal("uid1", "Active Goal", "ACTIVE")
        val inactiveGoal = createSavingsGoal("uid2", "Inactive Goal", "INACTIVE")
        val allGoals = listOf(activeGoal, inactiveGoal)

        whenever(getSavingsGoals(accountUid)).thenReturn(StarlingApiResult.Success(allGoals))

        val sut = SavingsViewModel(calculateRoundUp, getSavingsGoals, createSavingsGoal, addMoneyToSavingsGoal)

        sut.uiState.test {
            sut.loadSavingsGoals(accountUid)
            awaitItem()
            val finalState = awaitItem()
            assertThat(finalState.isLoadingGoals).isFalse()
            assertThat(finalState.goals).containsExactly(activeGoal)
        }
    }

    @Test
    fun transferRoundUpToExistingSavingsGoal_should_handleSuccess() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalUid = "savings-goal-uid"
        val transactions = listOf(createTransaction("uid1", CurrencyAndAmount("GBP", 1234L), TransactionDirection.OUT))
        val roundUpAmount = CurrencyAndAmount("GBP", 66L)

        whenever(calculateRoundUp(transactions)).thenReturn(roundUpAmount)
        whenever(addMoneyToSavingsGoal(accountUid, savingsGoalUid, roundUpAmount))
            .thenReturn(StarlingApiResult.Success(AddToSavingsGoalResponse("transfer-uid", true)))
        whenever(getSavingsGoals(accountUid)).thenReturn(StarlingApiResult.Success(emptyList()))

        val sut = SavingsViewModel(calculateRoundUp, getSavingsGoals, createSavingsGoal, addMoneyToSavingsGoal)

        sut.uiState.test {
            sut.transferRoundUpToExistingSavingsGoal(accountUid, savingsGoalUid, transactions)
            awaitItem()
            val finalState = awaitItem()
            assertThat(finalState.isSaving).isFalse()
            assertThat(finalState.lastResult).isEqualTo(SavingOperationResult.Success)
        }
    }

    @Test
    fun clearResult_should_clearLastResult() = runTest {
        whenever(calculateRoundUp(any())).thenReturn(CurrencyAndAmount("GBP", 0L))
        val sut = SavingsViewModel(calculateRoundUp, getSavingsGoals, createSavingsGoal, addMoneyToSavingsGoal)
        sut.uiState.test {
            sut.executeRoundUpAndSave("test-account", "GBP", listOf(), "Test Goal")

            awaitItem()
            val resultState = awaitItem()
            assertThat(resultState.lastResult).isEqualTo(SavingOperationResult.NoEligibleTransactions)

            sut.clearResult()

            val clearState = awaitItem()
            assertThat(clearState.lastResult).isNull()
        }
    }

    private fun createTransaction(uid: String, amount: CurrencyAndAmount, transactionDirection: TransactionDirection): Transaction {
        return Transaction(
            feedItemUid = uid,
            categoryUid = "category-uid",
            amount = amount,
            sourceAmount = amount,
            direction = transactionDirection,
            updatedAt = LocalDateTime.now(),
            transactionTime = LocalDateTime.now(),
            settlementTime = LocalDateTime.now(),
            source = "test-source",
            status = TransactionStatus.SETTLED,
            counterPartyType = "test-type",
            counterPartyName = "test-name",
            counterPartySubEntityName = "test-sub-entity",
            counterPartySubEntityIdentifier = "test-identifier",
            counterPartySubEntitySubIdentifier = "test-sub-identifier",
            reference = "test-reference",
            country = "GB",
            spendingCategory = "test-category",
            hasAttachment = false,
            hasReceipt = false,
            batchPaymentDetails = "test-batch"
        )
    }

    private fun createSavingsGoal(uid: String, name: String, state: String): SavingsGoal {
        return SavingsGoal(
            savingsGoalUid = uid,
            name = name,
            totalSaved = CurrencyAndAmount("GBP", 5000L),
            state = state
        )
    }
}
