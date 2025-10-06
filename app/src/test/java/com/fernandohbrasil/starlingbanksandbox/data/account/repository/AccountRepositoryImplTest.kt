package com.fernandohbrasil.starlingbanksandbox.data.account.repository

import com.fernandohbrasil.starlingbanksandbox.data.account.datasource.StarlingBankAccountApiService
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountsResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.AccountType
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class AccountRepositoryImplTest {

    private lateinit var sut: AccountRepositoryImpl

    @Mock
    private lateinit var apiService: StarlingBankAccountApiService

    @Mock
    private lateinit var networkToDomainAccountsResultMapper: NetworkToDomainAccountsResultMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = AccountRepositoryImpl(
            apiService = apiService,
            networkToDomainAccountsResultMapper = networkToDomainAccountsResultMapper,
        )
    }

    @Test
    fun getAccounts_should_returnAccountsResult() = runTest {
        val networkApiResult = mock<StarlingApiResult<NetworkAccounts, StarlingError>>()
        whenever(apiService.getAccounts()).thenReturn(networkApiResult)
        val accountsResultSuccess = mock<StarlingApiResult.Success<List<Account>>>()
        whenever(networkToDomainAccountsResultMapper.map(networkApiResult)).thenReturn(accountsResultSuccess)

        val result = sut.getAccounts()

        verify(apiService).getAccounts()
        verify(networkToDomainAccountsResultMapper).map(networkApiResult)
        assertThat(result).isEqualTo(accountsResultSuccess)
    }
}

