package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account

interface NetworkToDomainAccountsMapper {
    fun map(networkAccounts: NetworkAccounts): List<Account>
}
