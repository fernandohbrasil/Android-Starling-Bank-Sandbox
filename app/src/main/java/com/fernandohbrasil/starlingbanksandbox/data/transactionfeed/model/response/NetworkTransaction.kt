package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response

import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkTransaction(
    val feedItemUid: String?,
    val categoryUid: String?,
    val amount: NetworkCurrencyAndAmount?,
    val sourceAmount: NetworkCurrencyAndAmount?,
    val direction: String?,
    val updatedAt: String?,
    val transactionTime: String?,
    val settlementTime: String?,
    val source: String?,
    val status: String?,
    val counterPartyType: String?,
    val counterPartyName: String?,
    val counterPartySubEntityName: String?,
    val counterPartySubEntityIdentifier: String?,
    val counterPartySubEntitySubIdentifier: String?,
    val reference: String?,
    val country: String?,
    val spendingCategory: String?,
    val hasAttachment: Boolean?,
    val hasReceipt: Boolean?,
    val batchPaymentDetails: String?,
)
