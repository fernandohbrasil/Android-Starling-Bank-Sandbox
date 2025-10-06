package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainTransactionListResultMapperImplTest {

    private lateinit var sut: NetworkToDomainTransactionListResultMapperImpl

    @Mock
    private lateinit var networkToDomainTransactionsMapper: NetworkToDomainTransactionsMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainTransactionListResultMapperImpl(networkToDomainTransactionsMapper)
    }

    @Test
    fun map_should_mapValue_when_resultIsSuccess() {
        val networkTransactions = mock<NetworkTransactions>()
        val origin = mock<StarlingApiResult.Success<NetworkTransactions>>().apply {
            whenever(value).thenReturn(networkTransactions)
        }
        val transactions = mock<List<Transaction>>()
        whenever(networkToDomainTransactionsMapper.map(networkTransactions)).thenReturn(transactions)

        val result = sut.map(origin)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(transactions)
    }

    @Test
    fun map_should_mapError_when_resultIsFailure() {
        val origin = mock<StarlingApiResult.Failure<StarlingError>>()

        val result = sut.map(origin)

        assertThat(result).isEqualTo(origin)
    }
}

