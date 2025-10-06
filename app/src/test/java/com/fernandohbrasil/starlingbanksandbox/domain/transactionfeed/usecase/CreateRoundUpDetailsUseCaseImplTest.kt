package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.shared.filter.TransactionFilter
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionDirection
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionRoundUp
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionStatus
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever
import java.time.LocalDateTime

class CreateRoundUpDetailsUseCaseImplTest {

    private lateinit var sut: CreateRoundUpDetailsUseCaseImpl

    @Mock
    private lateinit var transactionFilter: TransactionFilter

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = CreateRoundUpDetailsUseCaseImpl(transactionFilter)
    }

    @Test
    fun invoke_should_createRoundUpDetailsForOutTransactions() {
        val outTransaction1 = createTransaction("uid1", CurrencyAndAmount("GBP", 1234L), TransactionDirection.OUT)
        val outTransaction2 = createTransaction("uid2", CurrencyAndAmount("GBP", 1200L), TransactionDirection.OUT)
        val inTransaction = createTransaction("uid3", CurrencyAndAmount("GBP", 1000L), TransactionDirection.IN)
        val allTransactions = listOf(outTransaction1, outTransaction2, inTransaction)
        
        whenever(transactionFilter.filterForRoundUp(allTransactions)).thenReturn(listOf(outTransaction1, outTransaction2))

        val result = sut.invoke(allTransactions)

        assertThat(result).hasSize(1)
        assertThat(result[0].transaction).isEqualTo(outTransaction1)
        assertThat(result[0].originalAmount).isEqualTo(CurrencyAndAmount("GBP", 1234L))
        assertThat(result[0].roundUpAmount.minorUnits).isEqualTo(66L)
    }

    @Test
    fun invoke_should_returnEmptyListWhenNoOutTransactions() {
        val inTransaction = createTransaction("uid1", CurrencyAndAmount("GBP", 1000L), TransactionDirection.IN)
        val allTransactions = listOf(inTransaction)
        
        whenever(transactionFilter.filterForRoundUp(allTransactions)).thenReturn(emptyList())

        val result = sut.invoke(allTransactions)

        assertThat(result).isEmpty()
    }

    private fun createTransaction(uid: String, amount: CurrencyAndAmount, direction: TransactionDirection): Transaction {
        return Transaction(
            feedItemUid = uid,
            categoryUid = "category-uid",
            amount = amount,
            sourceAmount = amount,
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
}

