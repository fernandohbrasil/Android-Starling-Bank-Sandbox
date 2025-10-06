package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account

class NetworkToDomainAccountsMapperImpl(
    private val networkToDomainAccountMapper: NetworkToDomainAccountMapper,
) : NetworkToDomainAccountsMapper {

    override fun map(networkAccounts: NetworkAccounts): List<Account> {
        return networkAccounts.accounts?.map {
            networkToDomainAccountMapper.map(it)
        } ?: emptyList()
    }
}
