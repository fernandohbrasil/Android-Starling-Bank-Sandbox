package com.fernandohbrasil.starlingbanksandbox.presentation.account.viewmodel

import app.cash.turbine.test
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.AccountType
import com.fernandohbrasil.starlingbanksandbox.domain.account.usecase.GetAccounts
import com.fernandohbrasil.starlingbanksandbox.testutils.CoroutinesTestRule
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever
import java.time.LocalDateTime

class AccountViewModelTest {

    @Rule
    @JvmField
    val coroutinesTestRule = CoroutinesTestRule()

    @Mock
    private lateinit var getAccounts: GetAccounts

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
    }

    @Test
    fun init_should_loadAccountsAndEmitLoadingState() = runTest {
        val accounts = listOf(createAccount("uid1", "Account 1"), createAccount("uid2", "Account 2"))
        whenever(getAccounts()).thenReturn(StarlingApiResult.Success(accounts))

        val sut = AccountViewModel(getAccounts)
        
        sut.uiState.test {
            val finalState = awaitItem()
            assertThat(finalState.isLoading).isFalse()
            assertThat(finalState.accounts).isEqualTo(accounts)
            assertThat(finalState.selected).isEqualTo(accounts.first())
            assertThat(finalState.error).isNull()
        }
    }

    @Test
    fun init_should_handleErrorAndEmitErrorState() = runTest {
        val error = StarlingError("Network error", null)
        whenever(getAccounts()).thenReturn(StarlingApiResult.Failure(error))

        val sut = AccountViewModel(getAccounts)
        
        sut.uiState.test {
            val finalState = awaitItem()
            assertThat(finalState.isLoading).isFalse()
            assertThat(finalState.accounts).isEmpty()
            assertThat(finalState.selected).isNull()
            assertThat(finalState.error).isEqualTo("Network error")
        }
    }

    @Test
    fun selectAccount_should_updateSelectedAccount() = runTest {
        val accounts = listOf(createAccount("uid1", "Account 1"), createAccount("uid2", "Account 2"))
        whenever(getAccounts()).thenReturn(StarlingApiResult.Success(accounts))

        val sut = AccountViewModel(getAccounts)
        
        sut.uiState.test {
            awaitItem()
            sut.selectAccount(accounts[1])
            awaitItem().apply {
                assertThat(selected).isEqualTo(accounts[1])
            }
        }
    }

    @Test
    fun clearError_should_clearErrorState() = runTest {
        val error = StarlingError("Network error", null)
        whenever(getAccounts()).thenReturn(StarlingApiResult.Failure(error))

        val sut = AccountViewModel(getAccounts)
        
        sut.uiState.test {
            val errorState = awaitItem()
            assertThat(errorState.error).isEqualTo("Network error")

            sut.clearError()

            awaitItem().apply {
                assertThat(this.error).isNull()
            }
        }
    }

    private fun createAccount(uid: String, name: String): Account {
        return Account(
            accountUid = uid,
            accountType = AccountType.PRIMARY,
            defaultCategory = "default-category",
            currency = "GBP",
            createdAt = LocalDateTime.now(),
            name = name
        )
    }
}
