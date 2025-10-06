package com.fernandohbrasil.starlingbanksandbox.domain.account.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface GetAccounts {
    suspend operator fun invoke(): StarlingApiResult<List<Account>, StarlingError>
}