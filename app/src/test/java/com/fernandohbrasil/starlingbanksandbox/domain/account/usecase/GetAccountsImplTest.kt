package com.fernandohbrasil.starlingbanksandbox.domain.account.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.account.repository.AccountRepository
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

class GetAccountsImplTest {

    private lateinit var sut: GetAccountsImpl

    @Mock
    private lateinit var repository: AccountRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = GetAccountsImpl(repository)
    }

    @Test
    fun invoke_should_returnSuccessResult() = runTest {
        val accounts = mock<List<Account>>()
        val successResult = mock<StarlingApiResult.Success<List<Account>>>()
        whenever(repository.getAccounts()).thenReturn(successResult)

        val result = sut.invoke()

        assertThat(result).isEqualTo(successResult)
    }

    @Test
    fun invoke_should_returnFailureResult() = runTest {
        val failureResult = mock<StarlingApiResult.Failure<StarlingError>>()
        whenever(repository.getAccounts()).thenReturn(failureResult)

        val result = sut.invoke()

        assertThat(result).isEqualTo(failureResult)
    }
}

