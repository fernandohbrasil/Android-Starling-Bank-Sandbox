package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccount
import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainAccountsMapperImplTest {

    private lateinit var sut: NetworkToDomainAccountsMapperImpl

    @Mock
    private lateinit var networkToDomainAccountMapper: NetworkToDomainAccountMapper

    @Mock
    private lateinit var networkAccounts: NetworkAccounts

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainAccountsMapperImpl(networkToDomainAccountMapper)
    }

    @Test
    fun map_should_mapAccountsAsEmptyList_when_accountsIsNull() {
        whenever(networkAccounts.accounts).thenReturn(null)

        val result = sut.map(networkAccounts)

        assertThat(result).isEmpty()
    }

    @Test
    fun map_should_mapAccounts_when_accountsIsNotNull() {
        val networkAccount = mock<NetworkAccount>()
        val account = mock<Account>()
        whenever(networkToDomainAccountMapper.map(networkAccount)).thenReturn(account)
        whenever(networkAccounts.accounts).thenReturn(listOf(networkAccount))

        val result = sut.map(networkAccounts)

        assertThat(result).isEqualTo(listOf(account))
    }
}

