package com.fernandohbrasil.starlingbanksandbox.data.account.datasource

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.data.shared.networkThrowableToErrorMapper
import com.fernandohbrasil.starlingbanksandbox.data.shared.runSuspendCatching
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class StarlingBankAccountApiServiceImpl(
    private val starlingBankAccountApi: StarlingBankAccountApi,
) : StarlingBankAccountApiService {

    override suspend fun getAccounts(): StarlingApiResult<NetworkAccounts, StarlingError> {
        return runSuspendCatching(::networkThrowableToErrorMapper) {
            starlingBankAccountApi.getAccounts()
        }
    }
}
