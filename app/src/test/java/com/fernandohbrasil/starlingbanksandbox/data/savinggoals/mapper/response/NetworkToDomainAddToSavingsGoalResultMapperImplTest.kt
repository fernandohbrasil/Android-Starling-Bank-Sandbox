package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainAddToSavingsGoalResultMapperImplTest {

    private lateinit var sut: NetworkToDomainAddToSavingsGoalResultMapperImpl

    @Mock
    private lateinit var networkToDomainAddToSavingsGoalMapper: NetworkToDomainAddToSavingsGoalMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainAddToSavingsGoalResultMapperImpl(networkToDomainAddToSavingsGoalMapper)
    }

    @Test
    fun map_should_mapValue_when_resultIsSuccess() {
        val networkAddToSavingsGoalResponse = mock<NetworkAddToSavingsGoalResponse>()
        val origin = mock<StarlingApiResult.Success<NetworkAddToSavingsGoalResponse>>().apply {
            whenever(value).thenReturn(networkAddToSavingsGoalResponse)
        }
        val addToSavingsGoalResponse = mock<AddToSavingsGoalResponse>()
        whenever(networkToDomainAddToSavingsGoalMapper.map(networkAddToSavingsGoalResponse)).thenReturn(addToSavingsGoalResponse)

        val result = sut.map(origin)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(addToSavingsGoalResponse)
    }

    @Test
    fun map_should_mapError_when_resultIsFailure() {
        val origin = mock<StarlingApiResult.Failure<StarlingError>>()

        val result = sut.map(origin)

        assertThat(result).isEqualTo(origin)
    }
}

