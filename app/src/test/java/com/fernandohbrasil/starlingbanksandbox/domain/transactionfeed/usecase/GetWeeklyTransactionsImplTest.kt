package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.repository.TransactionFeedRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.time.LocalDateTime

class GetWeeklyTransactionsImplTest {

    private lateinit var sut: GetWeeklyTransactionsImpl

    @Mock
    private lateinit var repository: TransactionFeedRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = GetWeeklyTransactionsImpl(repository)
    }

    @Test
    fun invoke_should_formatDatesAndReturnSuccessResult() = runTest {
        val accountUid = "test-account-uid"
        val startDateTime = LocalDateTime.of(2024, 1, 1, 0, 0, 0)
        val endDateTime = LocalDateTime.of(2024, 1, 7, 23, 59, 59)
        val successResult = mock<StarlingApiResult.Success<List<Transaction>>>()
        whenever(repository.getTransactionsBetween(any())).thenReturn(successResult)

        val result = sut.invoke(accountUid, startDateTime, endDateTime)

        verify(repository).getTransactionsBetween(
            TransactionsRequest(
                accountUid = accountUid,
                minTransactionTimestamp = "2024-01-01T00:00:00Z",
                maxTransactionTimestamp = "2024-01-07T23:59:59Z"
            )
        )
        assertThat(result).isEqualTo(successResult)
    }

    @Test
    fun invoke_should_returnFailureResult() = runTest {
        val accountUid = "test-account-uid"
        val startDateTime = LocalDateTime.of(2024, 1, 1, 0, 0, 0)
        val endDateTime = LocalDateTime.of(2024, 1, 7, 23, 59, 59)
        val failureResult = mock<StarlingApiResult.Failure<StarlingError>>()
        whenever(repository.getTransactionsBetween(any())).thenReturn(failureResult)

        val result = sut.invoke(accountUid, startDateTime, endDateTime)

        assertThat(result).isEqualTo(failureResult)
    }
}