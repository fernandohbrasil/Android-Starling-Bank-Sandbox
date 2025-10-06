package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.NetworkToDomainCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionDirection
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.TransactionStatus
import java.time.LocalDateTime
import java.time.LocalDateTime.parse
import java.time.format.DateTimeFormatter

class NetworkToDomainTransactionMapperImpl(
    private val networkToDomainCurrencyAndAmount: NetworkToDomainCurrencyAndAmount,
) : NetworkToDomainTransactionMapper {

    private companion object {
        const val UNKNOWN_KEY = "UNKNOWN"
    }

    override fun map(networkTransaction: NetworkTransaction): Transaction {
        return Transaction(
            feedItemUid = networkTransaction.feedItemUid.orEmpty(),
            categoryUid = networkTransaction.categoryUid.orEmpty(),
            amount = networkToDomainCurrencyAndAmount.map(networkTransaction.amount),
            sourceAmount = networkToDomainCurrencyAndAmount.map(networkTransaction.sourceAmount),
            direction = TransactionDirection.valueOf(networkTransaction.direction ?: UNKNOWN_KEY),
            updatedAt = networkTransaction.updatedAt?.let { parse(it, DateTimeFormatter.ISO_DATE_TIME) } ?: defaultTime(),
            transactionTime = networkTransaction.transactionTime?.let { parse(it, DateTimeFormatter.ISO_DATE_TIME) } ?: defaultTime(),
            settlementTime = networkTransaction.settlementTime?.let { parse(it, DateTimeFormatter.ISO_DATE_TIME) } ?: defaultTime(),
            source = networkTransaction.source.orEmpty(),
            status = TransactionStatus.valueOf(networkTransaction.status ?: UNKNOWN_KEY),
            counterPartyType = networkTransaction.counterPartyType.orEmpty(),
            counterPartyName = networkTransaction.counterPartyName.orEmpty(),
            counterPartySubEntityName = networkTransaction.counterPartySubEntityName.orEmpty(),
            counterPartySubEntityIdentifier = networkTransaction.counterPartySubEntityIdentifier.orEmpty(),
            counterPartySubEntitySubIdentifier = networkTransaction.counterPartySubEntitySubIdentifier.orEmpty(),
            reference = networkTransaction.reference.orEmpty(),
            country = networkTransaction.country.orEmpty(),
            spendingCategory = networkTransaction.spendingCategory.orEmpty(),
            hasAttachment = networkTransaction.hasAttachment ?: false,
            hasReceipt = networkTransaction.hasReceipt ?: false,
            batchPaymentDetails = networkTransaction.batchPaymentDetails.orEmpty(),
        )
    }

}

private fun defaultTime(): LocalDateTime = LocalDateTime.of(1970, 1, 1, 0, 0, 0)
