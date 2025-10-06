package com.fernandohbrasil.starlingbanksandbox.domain.account.repository

import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface AccountRepository {
    suspend fun getAccounts(): StarlingApiResult<List<Account>, StarlingError>
}
