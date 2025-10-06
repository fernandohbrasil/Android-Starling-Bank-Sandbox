package com.fernandohbrasil.starlingbanksandbox.data.account.datasource

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import retrofit2.http.GET

interface StarlingBankAccountApi {

    @GET("accounts")
    suspend fun getAccounts(): NetworkAccounts
}
