package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.repository

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource.StarlingBankTransactionFeedApiService
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.DomainToNetworkTransactionsRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionListResultMapper
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class TransactionFeedRepositoryImplTest {

    private lateinit var sut: TransactionFeedRepositoryImpl

    @Mock
    private lateinit var apiService: StarlingBankTransactionFeedApiService

    @Mock
    private lateinit var domainToNetworkTransactionsRequestMapper: DomainToNetworkTransactionsRequestMapper

    @Mock
    private lateinit var networkToDomainTransactionListResultMapper: NetworkToDomainTransactionListResultMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = TransactionFeedRepositoryImpl(
            apiService = apiService,
            domainToNetworkTransactionsRequestMapper = domainToNetworkTransactionsRequestMapper,
            networkToDomainTransactionListResultMapper = networkToDomainTransactionListResultMapper,
        )
    }

    @Test
    fun getTransactionsBetween_should_returnTransactionListResult() = runTest {
        val request = mock<TransactionsRequest>()
        val networkRequest = mock<com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.request.NetworkTransactionsRequest>()
        whenever(domainToNetworkTransactionsRequestMapper.map(request)).thenReturn(networkRequest)
        val networkApiResult = mock<StarlingApiResult<com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions, StarlingError>>()
        whenever(apiService.getTransactionsBetween(networkRequest)).thenReturn(networkApiResult)
        val transactionListResultSuccess = mock<StarlingApiResult.Success<List<Transaction>>>()
        whenever(networkToDomainTransactionListResultMapper.map(networkApiResult)).thenReturn(transactionListResultSuccess)

        val result = sut.getTransactionsBetween(request)

        verify(domainToNetworkTransactionsRequestMapper).map(request)
        verify(apiService).getTransactionsBetween(networkRequest)
        verify(networkToDomainTransactionListResultMapper).map(networkApiResult)
        assertThat(result).isEqualTo(transactionListResultSuccess)
    }
}

