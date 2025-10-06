package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainCreateSavingsGoalResultMapperImplTest {

    private lateinit var sut: NetworkToDomainCreateSavingsGoalResultMapperImpl

    @Mock
    private lateinit var savingsGoalMapper: NetworkToDomainCreateSavingsGoalResponseMapper

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainCreateSavingsGoalResultMapperImpl(savingsGoalMapper)
    }

    @Test
    fun map_should_mapValue_when_resultIsSuccess() {
        val networkCreateSavingsGoalResponse = mock<NetworkCreateSavingsGoalResponse>()
        val origin = mock<StarlingApiResult.Success<NetworkCreateSavingsGoalResponse>>().apply {
            whenever(value).thenReturn(networkCreateSavingsGoalResponse)
        }
        val createSavingsGoalResponse = mock<CreateSavingsGoalResponse>()
        whenever(savingsGoalMapper.map(networkCreateSavingsGoalResponse)).thenReturn(createSavingsGoalResponse)

        val result = sut.map(origin)

        assertThat(result).isInstanceOf(StarlingApiResult.Success::class.java)
        assertThat((result as StarlingApiResult.Success).value).isEqualTo(createSavingsGoalResponse)
    }

    @Test
    fun map_should_mapError_when_resultIsFailure() {
        val origin = mock<StarlingApiResult.Failure<StarlingError>>()

        val result = sut.map(origin)

        assertThat(result).isEqualTo(origin)
    }
}

