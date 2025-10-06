package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainAddToSavingsGoalMapperImplTest {

    private lateinit var sut: NetworkToDomainAddToSavingsGoalMapperImpl

    @Mock
    private lateinit var networkAddToSavingsGoalResponse: NetworkAddToSavingsGoalResponse

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainAddToSavingsGoalMapperImpl()
    }

    @Test
    fun map_should_mapAddToSavingsGoalResponse() {
        whenever(networkAddToSavingsGoalResponse.transferUid).thenReturn("test-transfer-uid")
        whenever(networkAddToSavingsGoalResponse.success).thenReturn(true)

        val result = sut.map(networkAddToSavingsGoalResponse)

        assertThat(result.transferUid).isEqualTo("test-transfer-uid")
        assertThat(result.success).isTrue()
    }

    @Test
    fun map_should_handleNullValues() {
        whenever(networkAddToSavingsGoalResponse.transferUid).thenReturn(null)
        whenever(networkAddToSavingsGoalResponse.success).thenReturn(null)

        val result = sut.map(networkAddToSavingsGoalResponse)

        assertThat(result.transferUid).isEmpty()
        assertThat(result.success).isFalse()
    }
}

