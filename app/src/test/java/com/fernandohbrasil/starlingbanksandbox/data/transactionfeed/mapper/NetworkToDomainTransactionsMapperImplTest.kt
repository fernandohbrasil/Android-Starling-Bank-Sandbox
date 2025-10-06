package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransaction
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainTransactionsMapperImplTest {

    private lateinit var sut: NetworkToDomainTransactionsMapperImpl

    @Mock
    private lateinit var networkToDomainTransactionMapper: NetworkToDomainTransactionMapper

    @Mock
    private lateinit var networkTransactions: NetworkTransactions

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainTransactionsMapperImpl(networkToDomainTransactionMapper)
    }

    @Test
    fun map_should_mapTransactionsAsEmptyList_when_feedItemsIsNull() {
        whenever(networkTransactions.feedItems).thenReturn(null)

        val result = sut.map(networkTransactions)

        assertThat(result).isEmpty()
    }

    @Test
    fun map_should_mapTransactions_when_feedItemsIsNotNull() {
        val networkTransaction = mock<NetworkTransaction>()
        val transaction = mock<Transaction>()
        whenever(networkToDomainTransactionMapper.map(networkTransaction)).thenReturn(transaction)
        whenever(networkTransactions.feedItems).thenReturn(listOf(networkTransaction))

        val result = sut.map(networkTransactions)

        assertThat(result).isEqualTo(listOf(transaction))
    }
}

