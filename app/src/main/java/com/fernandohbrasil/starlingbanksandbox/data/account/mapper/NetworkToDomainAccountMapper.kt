package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccount
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account

interface NetworkToDomainAccountMapper {
    fun map(networkAccount: NetworkAccount): Account
}
