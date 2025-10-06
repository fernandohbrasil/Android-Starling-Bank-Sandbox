package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import java.time.LocalDateTime

data class Transaction(
    val feedItemUid: String,
    val categoryUid: String,
    val amount: CurrencyAndAmount,
    val sourceAmount: CurrencyAndAmount,
    val direction: TransactionDirection,
    val updatedAt: LocalDateTime,
    val transactionTime: LocalDateTime,
    val settlementTime: LocalDateTime,
    val source: String,
    val status: TransactionStatus,
    val counterPartyType: String,
    val counterPartyName: String,
    val counterPartySubEntityName: String,
    val counterPartySubEntityIdentifier: String,
    val counterPartySubEntitySubIdentifier: String,
    val reference: String,
    val country: String,
    val spendingCategory: String,
    val hasAttachment: Boolean,
    val hasReceipt: Boolean,
    val batchPaymentDetails: String,
)
