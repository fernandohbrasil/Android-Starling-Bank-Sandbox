package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.request.NetworkTransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class StarlingBankTransactionFeedApiServiceImplTest {

    private lateinit var sut: StarlingBankTransactionFeedApiServiceImpl

    @Mock
    private lateinit var starlingBankTransactionFeedApi: StarlingBankTransactionFeedApi

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = StarlingBankTransactionFeedApiServiceImpl(starlingBankTransactionFeedApi)
    }

    @Test
    fun getTransactionsBetween_should_returnSuccess_when_apiReturnsSuccess() = runTest {
        val request = mock<NetworkTransactionsRequest>()
        val networkTransactions = mock<NetworkTransactions>()
        whenever(starlingBankTransactionFeedApi.getTransactionsBetween(
            accountUid = request.accountUid,
            minTransactionTimestamp = request.minTransactionTimestamp,
            maxTransactionTimestamp = request.maxTransactionTimestamp
        )).thenReturn(networkTransactions)

        val result = sut.getTransactionsBetween(request)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(networkTransactions)
    }

    @Test
    fun getTransactionsBetween_should_returnFailure_when_apiReturnsError() = runTest {
        val request = mock<NetworkTransactionsRequest>()
        val throwable = mock<RuntimeException>()
        whenever(starlingBankTransactionFeedApi.getTransactionsBetween(
            accountUid = request.accountUid,
            minTransactionTimestamp = request.minTransactionTimestamp,
            maxTransactionTimestamp = request.maxTransactionTimestamp
        )).thenThrow(throwable)

        val result = sut.getTransactionsBetween(request)

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        assertThat((result as StarlingApiResult.Failure).error).isInstanceOf(StarlingError::class.java)
    }

    @Test
    fun getTransactionsBetween_should_returnFailure_when_connectionTimeout() = runTest {
        val request = mock<NetworkTransactionsRequest>()
        val throwable = mock<RuntimeException>()
        whenever(starlingBankTransactionFeedApi.getTransactionsBetween(
            accountUid = request.accountUid,
            minTransactionTimestamp = request.minTransactionTimestamp,
            maxTransactionTimestamp = request.maxTransactionTimestamp
        )).thenThrow(throwable)

        val result = sut.getTransactionsBetween(request)

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        assertThat((result as StarlingApiResult.Failure).error).isInstanceOf(StarlingError::class.java)
    }
}
