package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.data.shared.mapApiResult
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class NetworkToDomainAccountsResultMapperImpl(
    private val networkToDomainAccountsMapper: NetworkToDomainAccountsMapper
) : NetworkToDomainAccountsResultMapper {

    override fun map(result: StarlingApiResult<NetworkAccounts, StarlingError>): StarlingApiResult<List<Account>, StarlingError> {
        return mapApiResult(
            result,
            networkToDomainAccountsMapper::map,
        )
    }
}
