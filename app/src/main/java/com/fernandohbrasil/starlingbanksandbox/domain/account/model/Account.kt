package com.fernandohbrasil.starlingbanksandbox.domain.account.model

import java.time.LocalDateTime

data class Account(
    val accountUid: String,
    val accountType: AccountType,
    val defaultCategory: String,
    val currency: String,
    val createdAt: LocalDateTime,
    val name: String,
)
