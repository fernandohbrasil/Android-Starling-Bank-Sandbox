package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainSavingsGoalsResultMapperImplTest {

    private lateinit var sut: NetworkToDomainSavingsGoalsResultMapperImpl

    @Mock
    private lateinit var networkToDomainSavingsGoalsMapper: NetworkToDomainSavingsGoalsMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainSavingsGoalsResultMapperImpl(networkToDomainSavingsGoalsMapper)
    }

    @Test
    fun map_should_mapValue_when_resultIsSuccess() {
        val networkSavingsGoals = mock<NetworkSavingsGoals>()
        val origin = mock<StarlingApiResult.Success<NetworkSavingsGoals>>().apply {
            whenever(value).thenReturn(networkSavingsGoals)
        }
        val savingsGoals = mock<List<SavingsGoal>>()
        whenever(networkToDomainSavingsGoalsMapper.map(networkSavingsGoals)).thenReturn(savingsGoals)

        val result = sut.map(origin)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(savingsGoals)
    }

    @Test
    fun map_should_mapError_when_resultIsFailure() {
        val origin = mock<StarlingApiResult.Failure<StarlingError>>()

        val result = sut.map(origin)

        assertThat(result).isEqualTo(origin)
    }
}

