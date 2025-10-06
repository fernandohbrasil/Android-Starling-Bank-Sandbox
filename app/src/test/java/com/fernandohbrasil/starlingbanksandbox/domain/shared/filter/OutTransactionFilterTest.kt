package com.fernandohbrasil.starlingbanksandbox.domain.shared.filter

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionDirection
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionStatus
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime

class OutTransactionFilterTest {

    private lateinit var sut: OutTransactionFilter

    @Before
    fun setUp() {
        sut = OutTransactionFilter()
    }

    @Test
    fun filterForRoundUp_should_returnOnlyOutTransactions() {
        val outTransaction = Transaction(
            feedItemUid = "out-uid",
            categoryUid = "category-uid",
            amount = CurrencyAndAmount("GBP", 1000L),
            sourceAmount = CurrencyAndAmount("GBP", 1000L),
            direction = TransactionDirection.OUT,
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

        val inTransaction = Transaction(
            feedItemUid = "in-uid",
            categoryUid = "category-uid",
            amount = CurrencyAndAmount("GBP", 1000L),
            sourceAmount = CurrencyAndAmount("GBP", 1000L),
            direction = TransactionDirection.IN,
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

        val transactions = listOf(outTransaction, inTransaction)

        val result = sut.filterForRoundUp(transactions)

        assertThat(result).hasSize(1)
        assertThat(result[0].feedItemUid).isEqualTo("out-uid")
        assertThat(result[0].direction).isEqualTo(TransactionDirection.OUT)
    }

    @Test
    fun filterForRoundUp_should_returnEmptyListWhenNoOutTransactions() {
        val inTransaction = Transaction(
            feedItemUid = "in-uid",
            categoryUid = "category-uid",
            amount = CurrencyAndAmount("GBP", 1000L),
            sourceAmount = CurrencyAndAmount("GBP", 1000L),
            direction = TransactionDirection.IN,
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

        val transactions = listOf(inTransaction)

        val result = sut.filterForRoundUp(transactions)

        assertThat(result).isEmpty()
    }
}

