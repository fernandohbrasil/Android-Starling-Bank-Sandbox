package com.fernandohbrasil.starlingbanksandbox.data.account.datasource

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccounts
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class StarlingBankAccountApiServiceImplTest {

    private lateinit var sut: StarlingBankAccountApiServiceImpl

    @Mock
    private lateinit var starlingBankAccountApi: StarlingBankAccountApi

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = StarlingBankAccountApiServiceImpl(starlingBankAccountApi)
    }

    @Test
    fun getAccounts_should_returnSuccess_when_apiReturnsSuccess() = runTest {
        val networkAccounts = mock<NetworkAccounts>()
        whenever(starlingBankAccountApi.getAccounts()).thenReturn(networkAccounts)

        val result = sut.getAccounts()

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(networkAccounts)
    }

    @Test
    fun getAccounts_should_returnFailure_when_apiReturnsError() = runTest {
        val throwable = mock<RuntimeException>()
        whenever(starlingBankAccountApi.getAccounts()).thenThrow(throwable)

        val result = sut.getAccounts()

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        assertThat((result as StarlingApiResult.Failure).error).isInstanceOf(StarlingError::class.java)
    }

    @Test
    fun getAccounts_should_returnFailure_when_runtimeException() = runTest {
        val runtimeException = RuntimeException("Generic Error")
        whenever(starlingBankAccountApi.getAccounts()).thenThrow(runtimeException)

        val result = sut.getAccounts()

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        val failure = result as StarlingApiResult.Failure
        assertThat(failure.error.message).isEqualTo("Generic Error")
        assertThat(failure.error.throwable).isEqualTo(runtimeException)
    }
}
