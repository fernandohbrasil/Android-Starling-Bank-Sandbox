package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionsRequest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class DomainToNetworkTransactionsRequestMapperImplTest {

    private lateinit var sut: DomainToNetworkTransactionsRequestMapperImpl

    @Mock
    private lateinit var transactionsRequest: TransactionsRequest

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = DomainToNetworkTransactionsRequestMapperImpl()
    }

    @Test
    fun map_should_mapTransactionsRequest() {
        whenever(transactionsRequest.accountUid).thenReturn("test-account-uid")
        whenever(transactionsRequest.minTransactionTimestamp).thenReturn("2024-01-01T00:00:00Z")
        whenever(transactionsRequest.maxTransactionTimestamp).thenReturn("2024-01-07T23:59:59Z")

        val result = sut.map(transactionsRequest)

        assertThat(result.accountUid).isEqualTo("test-account-uid")
        assertThat(result.minTransactionTimestamp).isEqualTo("2024-01-01T00:00:00Z")
        assertThat(result.maxTransactionTimestamp).isEqualTo("2024-01-07T23:59:59Z")
    }
}

