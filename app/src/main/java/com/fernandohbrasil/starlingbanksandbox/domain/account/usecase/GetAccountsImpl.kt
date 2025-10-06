package com.fernandohbrasil.starlingbanksandbox.domain.account.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.account.repository.AccountRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class GetAccountsImpl(
    private val repository: AccountRepository,
) : GetAccounts {

    override suspend fun invoke(): StarlingApiResult<List<Account>, StarlingError> {
        return repository.getAccounts()
    }
}
