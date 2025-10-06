package com.fernandohbrasil.starlingbanksandbox.data.account.repository

import com.fernandohbrasil.starlingbanksandbox.data.account.datasource.StarlingBankAccountApiService
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountsResultMapper
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.account.repository.AccountRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class AccountRepositoryImpl(
    private val apiService: StarlingBankAccountApiService,
    private val networkToDomainAccountsResultMapper: NetworkToDomainAccountsResultMapper,
) : AccountRepository {

    override suspend fun getAccounts(): StarlingApiResult<List<Account>, StarlingError> {
        return networkToDomainAccountsResultMapper.map(
            apiService.getAccounts(),
        )
    }
}
