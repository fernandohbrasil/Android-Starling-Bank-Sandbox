package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainAccountsResultMapperImplTest {

    private lateinit var sut: NetworkToDomainAccountsResultMapperImpl

    @Mock
    private lateinit var networkToDomainAccountsMapper: NetworkToDomainAccountsMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainAccountsResultMapperImpl(networkToDomainAccountsMapper)
    }

    @Test
    fun map_should_mapValue_when_resultIsSuccess() {
        val networkAccounts = mock<NetworkAccounts>()
        val origin = mock<StarlingApiResult.Success<NetworkAccounts>>().apply {
            whenever(value).thenReturn(networkAccounts)
        }
        val accounts = mock<List<Account>>()
        whenever(networkToDomainAccountsMapper.map(networkAccounts)).thenReturn(accounts)

        val result = sut.map(origin)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(accounts)
    }

    @Test
    fun map_should_mapError_when_resultIsFailure() {
        val origin = mock<StarlingApiResult.Failure<StarlingError>>()

        val result = sut.map(origin)

        assertThat(result).isEqualTo(origin)
    }
}

