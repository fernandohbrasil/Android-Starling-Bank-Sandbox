package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkAddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkCreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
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

class StarlingBankSavingsGoalsApiServiceImplTest {

    private lateinit var sut: StarlingBankSavingsGoalsApiServiceImpl

    @Mock
    private lateinit var starlingBankSavingsGoalsApi: StarlingBankSavingsGoalsApi

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = StarlingBankSavingsGoalsApiServiceImpl(starlingBankSavingsGoalsApi)
    }

    @Test
    fun getSavingsGoals_should_returnSuccess_when_apiReturnsSuccess() = runTest {
        val accountUid = "test-account-uid"
        val networkSavingsGoals = mock<NetworkSavingsGoals>()
        whenever(starlingBankSavingsGoalsApi.getSavingsGoals(accountUid)).thenReturn(networkSavingsGoals)

        val result = sut.getSavingsGoals(accountUid)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(networkSavingsGoals)
    }

    @Test
    fun getSavingsGoals_should_returnFailure_when_apiReturnsError() = runTest {
        val accountUid = "test-account-uid"
        val throwable = mock<RuntimeException>()
        whenever(starlingBankSavingsGoalsApi.getSavingsGoals(accountUid)).thenThrow(throwable)

        val result = sut.getSavingsGoals(accountUid)

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        assertThat((result as StarlingApiResult.Failure).error).isInstanceOf(StarlingError::class.java)
    }

    @Test
    fun createSavingsGoal_should_returnSuccess_when_apiReturnsSuccess() = runTest {
        val accountUid = "test-account-uid"
        val request = mock<NetworkCreateSavingsGoalRequest>()
        val networkCreateSavingsGoalResponse = mock<NetworkCreateSavingsGoalResponse>()
        whenever(starlingBankSavingsGoalsApi.createSavingsGoal(accountUid, request)).thenReturn(networkCreateSavingsGoalResponse)

        val result = sut.createSavingsGoal(accountUid, request)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(networkCreateSavingsGoalResponse)
    }

    @Test
    fun createSavingsGoal_should_returnFailure_when_apiReturnsError() = runTest {
        val accountUid = "test-account-uid"
        val request = mock<NetworkCreateSavingsGoalRequest>()
        val throwable = mock<RuntimeException>()
        whenever(starlingBankSavingsGoalsApi.createSavingsGoal(accountUid, request)).thenThrow(throwable)

        val result = sut.createSavingsGoal(accountUid, request)

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        assertThat((result as StarlingApiResult.Failure).error).isInstanceOf(StarlingError::class.java)
    }

    @Test
    fun addToSavingsGoal_should_returnSuccess_when_apiReturnsSuccess() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalUid = "test-savings-goal-uid"
        val transferUid = "test-transfer-uid"
        val request = mock<NetworkAddToSavingsGoalRequest>()
        val networkAddToSavingsGoalResponse = mock<NetworkAddToSavingsGoalResponse>()
        whenever(starlingBankSavingsGoalsApi.addToSavingsGoal(accountUid, savingsGoalUid, transferUid, request)).thenReturn(networkAddToSavingsGoalResponse)

        val result = sut.addToSavingsGoal(accountUid, savingsGoalUid, transferUid, request)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(networkAddToSavingsGoalResponse)
    }

    @Test
    fun addToSavingsGoal_should_returnFailure_when_apiReturnsError() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalUid = "test-savings-goal-uid"
        val transferUid = "test-transfer-uid"
        val request = mock<NetworkAddToSavingsGoalRequest>()
        val throwable = mock<RuntimeException>()
        whenever(starlingBankSavingsGoalsApi.addToSavingsGoal(accountUid, savingsGoalUid, transferUid, request)).thenThrow(throwable)

        val result = sut.addToSavingsGoal(accountUid, savingsGoalUid, transferUid, request)

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        assertThat((result as StarlingApiResult.Failure).error).isInstanceOf(StarlingError::class.java)
    }

    @Test
    fun getSavingsGoals_should_returnFailure_when_connectionTimeout() = runTest {
        val accountUid = "test-account-uid"
        val throwable = mock<RuntimeException>()
        whenever(starlingBankSavingsGoalsApi.getSavingsGoals(accountUid)).thenThrow(throwable)

        val result = sut.getSavingsGoals(accountUid)

        assertThat(result).isInstanceOf(StarlingApiResult.Failure::class.java)
        assertThat((result as StarlingApiResult.Failure).error).isInstanceOf(StarlingError::class.java)
    }
}
