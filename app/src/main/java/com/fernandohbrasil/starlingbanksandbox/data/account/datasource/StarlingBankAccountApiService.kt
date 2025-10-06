package com.fernandohbrasil.starlingbanksandbox.data.account.datasource

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface StarlingBankAccountApiService {

    suspend fun getAccounts(): StarlingApiResult<NetworkAccounts, StarlingError>
}
