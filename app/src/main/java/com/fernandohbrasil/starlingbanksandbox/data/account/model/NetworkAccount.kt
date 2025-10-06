package com.fernandohbrasil.starlingbanksandbox.data.account.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkAccount(
    val accountUid: String?,
    val accountType: String?,
    val defaultCategory: String?,
    val currency: String?,
    val createdAt: String?,
    val name: String?,
)
