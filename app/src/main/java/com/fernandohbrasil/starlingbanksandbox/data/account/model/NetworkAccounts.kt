package com.fernandohbrasil.starlingbanksandbox.data.account.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NetworkAccounts(
    val accounts: List<NetworkAccount>?,
)
