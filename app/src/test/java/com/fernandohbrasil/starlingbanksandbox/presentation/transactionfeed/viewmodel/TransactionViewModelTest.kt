package com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.viewmodel

import app.cash.turbine.test
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionDirection
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionRoundUp
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionStatus
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.CreateRoundUpDetailsUseCase
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.GetWeeklyTransactions
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.model.TransactionFetchResult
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

class TransactionViewModelTest {

    @Rule
    @JvmField
    val coroutinesTestRule = CoroutinesTestRule()

    private lateinit var sut: TransactionViewModel

    @Mock
    private lateinit var getWeeklyTransactions: GetWeeklyTransactions

    @Mock
    private lateinit var createRoundUpDetailsUseCase: CreateRoundUpDetailsUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = TransactionViewModel(getWeeklyTransactions, createRoundUpDetailsUseCase)
    }

    @Test
    fun init_should_selectCurrentWeek() = runTest {
        sut.uiState.test {
            val initialState = awaitItem()
            assertThat(initialState.selectedWeekStart).isNotNull()
            assertThat(initialState.selectedWeekEnd).isNotNull()
            assertThat(initialState.isLoading).isFalse()
            assertThat(initialState.hasSearched).isFalse()
        }
    }

    @Test
    fun loadTransactionsForSelectedWeek_should_handleSuccessWithRoundUps() = runTest {
        val accountUid = "test-account-uid"
        val transactions = listOf(createTransaction("uid1", TransactionDirection.OUT))
        val roundUpDetails = listOf(createTransactionRoundUp("uid1"))

        whenever(getWeeklyTransactions(any(), any(), any())).thenReturn(StarlingApiResult.Success(transactions))
        whenever(createRoundUpDetailsUseCase(transactions)).thenReturn(roundUpDetails)

        sut.uiState.test {
            awaitItem()

            sut.loadTransactionsForSelectedWeek(accountUid)
            val finalState = awaitItem()
            assertThat(finalState.isLoading).isFalse()
            assertThat(finalState.hasSearched).isTrue()
            assertThat(finalState.rawTransactions).isEqualTo(transactions)
            assertThat(finalState.weeklyTransactions).isEqualTo(roundUpDetails)
            assertThat(finalState.totalRoundUpMinorUnits).isEqualTo(66L)
            assertThat(finalState.lastFetchResult).isEqualTo(TransactionFetchResult.SuccessWithRoundUps)
        }
    }

    @Test
    fun loadTransactionsForSelectedWeek_should_handleSuccessNoTransactions() = runTest {
        val accountUid = "test-account-uid"
        val transactions = emptyList<Transaction>()
        val roundUpDetails = emptyList<TransactionRoundUp>()

        whenever(getWeeklyTransactions(any(), any(), any())).thenReturn(StarlingApiResult.Success(transactions))
        whenever(createRoundUpDetailsUseCase(transactions)).thenReturn(roundUpDetails)

        sut.uiState.test {
            sut.loadTransactionsForSelectedWeek(accountUid)

            awaitItem()
            awaitItem().apply {
                assertThat(lastFetchResult).isEqualTo(TransactionFetchResult.SuccessNoTransactions)
            }
        }
    }

    @Test
    fun loadTransactionsForSelectedWeek_should_handleSuccessNoEligibleRoundUps() = runTest {
        val accountUid = "test-account-uid"
        val transactions = listOf(createTransaction("uid1", TransactionDirection.IN))
        val roundUpDetails = emptyList<TransactionRoundUp>()

        whenever(getWeeklyTransactions(any(), any(), any())).thenReturn(StarlingApiResult.Success(transactions))
        whenever(createRoundUpDetailsUseCase(transactions)).thenReturn(roundUpDetails)

        sut.uiState.test {
            sut.loadTransactionsForSelectedWeek(accountUid)

            awaitItem()
            awaitItem().apply {
                assertThat(lastFetchResult).isEqualTo(TransactionFetchResult.SuccessNoEligibleRoundUps)
            }
        }
    }

    @Test
    fun loadTransactionsForSelectedWeek_should_handleFailure() = runTest {
        val accountUid = "test-account-uid"
        val error = StarlingError("Network error", null)

        whenever(getWeeklyTransactions(any(), any(), any())).thenReturn(StarlingApiResult.Failure(error))

        sut.uiState.test {
            sut.loadTransactionsForSelectedWeek(accountUid)

            awaitItem()
            awaitItem().apply {
                assertThat(isLoading).isFalse()
                assertThat(hasSearched).isTrue()
                assertThat(lastFetchResult).isEqualTo(TransactionFetchResult.Failure("Network error"))
            }
        }
    }

    @Test
    fun selectPreviousWeek_should_updateWeekDates() = runTest {
        sut.uiState.test {
            val initialState = awaitItem()
            val initialStart = initialState.selectedWeekStart!!

            sut.selectPreviousWeek()

            awaitItem().apply {
                assertThat(selectedWeekStart).isEqualTo(initialStart.minusWeeks(1))
                assertThat(selectedWeekEnd).isNotNull()
            }
        }
    }

    @Test
    fun selectNextWeek_should_updateWeekDates() = runTest {
        sut.uiState.test {
            val initialState = awaitItem()
            val initialStart = initialState.selectedWeekStart!!

            sut.selectNextWeek()

            awaitItem().apply {
                assertThat(selectedWeekStart).isEqualTo(initialStart.plusWeeks(1))
                assertThat(selectedWeekEnd).isNotNull()
            }
        }
    }

    @Test
    fun clearFetchResult_should_clearLastFetchResult() = runTest {
        val accountUid = "test-account-uid"
        val error = StarlingError("Network error", null)

        whenever(getWeeklyTransactions(any(), any(), any())).thenReturn(StarlingApiResult.Failure(error))

        sut.uiState.test {
            sut.loadTransactionsForSelectedWeek(accountUid)
            awaitItem()
            awaitItem()

            sut.clearFetchResult()

            awaitItem().apply {
                assertThat(lastFetchResult).isNull()
            }
        }
    }

    private fun createTransaction(uid: String, direction: TransactionDirection): Transaction {
        return Transaction(
            feedItemUid = uid,
            categoryUid = "category-uid",
            amount = CurrencyAndAmount("GBP", 1234L),
            sourceAmount = CurrencyAndAmount("GBP", 1234L),
            direction = direction,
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

    private fun createTransactionRoundUp(uid: String): TransactionRoundUp {
        return TransactionRoundUp(
            transaction = createTransaction(uid, TransactionDirection.OUT),
            originalAmount = CurrencyAndAmount("GBP", 1234L),
            roundUpAmount = CurrencyAndAmount("GBP", 66L)
        )
    }
}
