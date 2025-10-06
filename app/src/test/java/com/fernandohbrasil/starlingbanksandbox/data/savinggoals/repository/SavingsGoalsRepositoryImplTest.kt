package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.repository

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource.StarlingBankSavingsGoalsApiService
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkAddToSavingsGoalRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkCreateSavingsGoalRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainAddToSavingsGoalResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainCreateSavingsGoalResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalsResultMapper
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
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

class SavingsGoalsRepositoryImplTest {

    private lateinit var sut: SavingsGoalsRepositoryImpl

    @Mock
    private lateinit var apiService: StarlingBankSavingsGoalsApiService

    @Mock
    private lateinit var domainToNetworkCreateSavingsGoalRequestMapper: DomainToNetworkCreateSavingsGoalRequestMapper

    @Mock
    private lateinit var networkToDomainCreateSavingsGoalResultMapper: NetworkToDomainCreateSavingsGoalResultMapper

    @Mock
    private lateinit var domainToNetworkAddToSavingsGoalRequestMapper: DomainToNetworkAddToSavingsGoalRequestMapper

    @Mock
    private lateinit var networkToDomainAddToSavingsGoalResultMapper: NetworkToDomainAddToSavingsGoalResultMapper

    @Mock
    private lateinit var networkToDomainSavingsGoalsResultMapper: NetworkToDomainSavingsGoalsResultMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = SavingsGoalsRepositoryImpl(
            apiService = apiService,
            domainToNetworkCreateSavingsGoalRequestMapper = domainToNetworkCreateSavingsGoalRequestMapper,
            networkToDomainCreateSavingsGoalResultMapper = networkToDomainCreateSavingsGoalResultMapper,
            domainToNetworkAddToSavingsGoalRequestMapper = domainToNetworkAddToSavingsGoalRequestMapper,
            networkToDomainAddToSavingsGoalResultMapper = networkToDomainAddToSavingsGoalResultMapper,
            networkToDomainSavingsGoalsResultMapper = networkToDomainSavingsGoalsResultMapper,
        )
    }

    @Test
    fun getSavingsGoals_should_returnSavingsGoalsResult() = runTest {
        val accountUid = "test-account-uid"
        val networkApiResult = mock<StarlingApiResult<com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals, StarlingError>>()
        whenever(apiService.getSavingsGoals(accountUid)).thenReturn(networkApiResult)
        val savingsGoalsResultSuccess = mock<StarlingApiResult.Success<List<SavingsGoal>>>()
        whenever(networkToDomainSavingsGoalsResultMapper.map(networkApiResult)).thenReturn(savingsGoalsResultSuccess)

        val result = sut.getSavingsGoals(accountUid)

        verify(apiService).getSavingsGoals(accountUid)
        verify(networkToDomainSavingsGoalsResultMapper).map(networkApiResult)
        assertThat(result).isEqualTo(savingsGoalsResultSuccess)
    }

    @Test
    fun createSavingsGoal_should_returnCreateSavingsGoalResult() = runTest {
        val accountUid = "test-account-uid"
        val request = mock<CreateSavingsGoalRequest>()
        val networkRequest = mock<com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkCreateSavingsGoalRequest>()
        whenever(domainToNetworkCreateSavingsGoalRequestMapper.map(request)).thenReturn(networkRequest)
        val networkApiResult = mock<StarlingApiResult<com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse, StarlingError>>()
        whenever(apiService.createSavingsGoal(accountUid, networkRequest)).thenReturn(networkApiResult)
        val createSavingsGoalResultSuccess = mock<StarlingApiResult.Success<CreateSavingsGoalResponse>>()
        whenever(networkToDomainCreateSavingsGoalResultMapper.map(networkApiResult)).thenReturn(createSavingsGoalResultSuccess)

        val result = sut.createSavingsGoal(accountUid, request)

        verify(domainToNetworkCreateSavingsGoalRequestMapper).map(request)
        verify(apiService).createSavingsGoal(accountUid, networkRequest)
        verify(networkToDomainCreateSavingsGoalResultMapper).map(networkApiResult)
        assertThat(result).isEqualTo(createSavingsGoalResultSuccess)
    }

    @Test
    fun transferToSavingsGoal_should_returnAddToSavingsGoalResult() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalUid = "test-savings-goal-uid"
        val transferUid = "test-transfer-uid"
        val request = mock<AddToSavingsGoalRequest>()
        val networkRequest = mock<com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkAddToSavingsGoalRequest>()
        whenever(domainToNetworkAddToSavingsGoalRequestMapper.map(request)).thenReturn(networkRequest)
        val networkApiResult = mock<StarlingApiResult<com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse, StarlingError>>()
        whenever(apiService.addToSavingsGoal(accountUid, savingsGoalUid, transferUid, networkRequest)).thenReturn(networkApiResult)
        val addToSavingsGoalResultSuccess = mock<StarlingApiResult.Success<AddToSavingsGoalResponse>>()
        whenever(networkToDomainAddToSavingsGoalResultMapper.map(networkApiResult)).thenReturn(addToSavingsGoalResultSuccess)

        val result = sut.transferToSavingsGoal(accountUid, savingsGoalUid, transferUid, request)

        verify(domainToNetworkAddToSavingsGoalRequestMapper).map(request)
        verify(apiService).addToSavingsGoal(accountUid, savingsGoalUid, transferUid, networkRequest)
        verify(networkToDomainAddToSavingsGoalResultMapper).map(networkApiResult)
        assertThat(result).isEqualTo(addToSavingsGoalResultSuccess)
    }
}

