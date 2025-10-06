package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface NetworkToDomainAccountsResultMapper {
    fun map(result: StarlingApiResult<NetworkAccounts, StarlingError>): StarlingApiResult<List<Account>, StarlingError>
}
