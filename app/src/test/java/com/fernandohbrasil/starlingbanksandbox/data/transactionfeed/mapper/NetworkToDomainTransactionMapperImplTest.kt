package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.NetworkToDomainCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransaction
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionDirection
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionStatus
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever
import org.mockito.kotlin.any
import org.mockito.kotlin.isNull
import java.time.LocalDateTime

class NetworkToDomainTransactionMapperImplTest {

    private lateinit var sut: NetworkToDomainTransactionMapperImpl

    @Mock
    private lateinit var networkToDomainCurrencyAndAmount: NetworkToDomainCurrencyAndAmount

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainTransactionMapperImpl(networkToDomainCurrencyAndAmount)
    }

    @Test
    fun map_should_mapTransaction() {
        val networkAmount = NetworkCurrencyAndAmount(currency = "GBP", minorUnits = 1000L)
        val networkSourceAmount = NetworkCurrencyAndAmount(currency = "GBP", minorUnits = 1000L)
        val amount = CurrencyAndAmount(currency = "GBP", minorUnits = 1000L)
        val sourceAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 1000L)

        val networkTransaction = NetworkTransaction(
            feedItemUid = "test-feed-item-uid",
            categoryUid = "test-category-uid",
            amount = networkAmount,
            sourceAmount = networkSourceAmount,
            direction = "IN",
            updatedAt = "2024-01-01T00:00:00Z",
            transactionTime = "2024-01-01T00:00:00Z",
            settlementTime = "2024-01-01T00:00:00Z",
            source = "test-source",
            status = "SETTLED",
            counterPartyType = "test-counter-party-type",
            counterPartyName = "test-counter-party-name",
            counterPartySubEntityName = "test-sub-entity-name",
            counterPartySubEntityIdentifier = "test-sub-entity-identifier",
            counterPartySubEntitySubIdentifier = "test-sub-entity-sub-identifier",
            reference = "test-reference",
            country = "GB",
            spendingCategory = "test-spending-category",
            hasAttachment = true,
            hasReceipt = false,
            batchPaymentDetails = "test-batch-payment-details"
        )

        whenever(networkToDomainCurrencyAndAmount.map(networkAmount)).thenReturn(amount)
        whenever(networkToDomainCurrencyAndAmount.map(networkSourceAmount)).thenReturn(sourceAmount)

        val result = sut.map(networkTransaction)
        assertThat(result.feedItemUid).isEqualTo("test-feed-item-uid")
        assertThat(result.categoryUid).isEqualTo("test-category-uid")
        assertThat(result.amount).isEqualTo(amount)
        assertThat(result.sourceAmount).isEqualTo(sourceAmount)
        assertThat(result.direction).isEqualTo(TransactionDirection.IN)
        assertThat(result.updatedAt).isEqualTo(LocalDateTime.of(2024, 1, 1, 0, 0, 0))
        assertThat(result.transactionTime).isEqualTo(LocalDateTime.of(2024, 1, 1, 0, 0, 0))
        assertThat(result.settlementTime).isEqualTo(LocalDateTime.of(2024, 1, 1, 0, 0, 0))
        assertThat(result.source).isEqualTo("test-source")
        assertThat(result.status).isEqualTo(TransactionStatus.SETTLED)
        assertThat(result.counterPartyType).isEqualTo("test-counter-party-type")
        assertThat(result.counterPartyName).isEqualTo("test-counter-party-name")
        assertThat(result.counterPartySubEntityName).isEqualTo("test-sub-entity-name")
        assertThat(result.counterPartySubEntityIdentifier).isEqualTo("test-sub-entity-identifier")
        assertThat(result.counterPartySubEntitySubIdentifier).isEqualTo("test-sub-entity-sub-identifier")
        assertThat(result.reference).isEqualTo("test-reference")
        assertThat(result.country).isEqualTo("GB")
        assertThat(result.spendingCategory).isEqualTo("test-spending-category")
        assertThat(result.hasAttachment).isTrue()
        assertThat(result.hasReceipt).isFalse()
        assertThat(result.batchPaymentDetails).isEqualTo("test-batch-payment-details")
    }

    @Test
    fun map_should_handleNullValues() {
        val networkTransaction = NetworkTransaction(
            feedItemUid = null,
            categoryUid = null,
            amount = null,
            sourceAmount = null,
            direction = null,
            updatedAt = null,
            transactionTime = null,
            settlementTime = null,
            source = null,
            status = null,
            counterPartyType = null,
            counterPartyName = null,
            counterPartySubEntityName = null,
            counterPartySubEntityIdentifier = null,
            counterPartySubEntitySubIdentifier = null,
            reference = null,
            country = null,
            spendingCategory = null,
            hasAttachment = null,
            hasReceipt = null,
            batchPaymentDetails = null
        )

        val defaultAmount = CurrencyAndAmount(currency = "", minorUnits = 0L)
        whenever(networkToDomainCurrencyAndAmount.map(isNull())).thenReturn(defaultAmount)
        whenever(networkToDomainCurrencyAndAmount.map(any())).thenReturn(defaultAmount)
        val result = sut.map(networkTransaction)
        assertThat(result.feedItemUid).isEmpty()
        assertThat(result.categoryUid).isEmpty()
        assertThat(result.direction).isEqualTo(TransactionDirection.UNKNOWN)
        assertThat(result.updatedAt).isEqualTo(LocalDateTime.of(1970, 1, 1, 0, 0, 0))
        assertThat(result.transactionTime).isEqualTo(LocalDateTime.of(1970, 1, 1, 0, 0, 0))
        assertThat(result.settlementTime).isEqualTo(LocalDateTime.of(1970, 1, 1, 0, 0, 0))
        assertThat(result.source).isEmpty()
        assertThat(result.status).isEqualTo(TransactionStatus.UNKNOWN)
        assertThat(result.counterPartyType).isEmpty()
        assertThat(result.counterPartyName).isEmpty()
        assertThat(result.counterPartySubEntityName).isEmpty()
        assertThat(result.counterPartySubEntityIdentifier).isEmpty()
        assertThat(result.counterPartySubEntitySubIdentifier).isEmpty()
        assertThat(result.reference).isEmpty()
        assertThat(result.country).isEmpty()
        assertThat(result.spendingCategory).isEmpty()
        assertThat(result.hasAttachment).isFalse()
        assertThat(result.hasReceipt).isFalse()
        assertThat(result.batchPaymentDetails).isEmpty()
    }
}
