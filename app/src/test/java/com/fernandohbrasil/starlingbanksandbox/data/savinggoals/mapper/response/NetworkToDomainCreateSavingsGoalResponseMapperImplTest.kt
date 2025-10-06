package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainCreateSavingsGoalResponseMapperImplTest {

    private lateinit var sut: NetworkToDomainCreateSavingsGoalResponseMapperImpl

    @Mock
    private lateinit var networkCreateSavingsGoalResponse: NetworkCreateSavingsGoalResponse

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainCreateSavingsGoalResponseMapperImpl()
    }

    @Test
    fun map_should_mapCreateSavingsGoalResponse() {
        whenever(networkCreateSavingsGoalResponse.savingsGoalUid).thenReturn("test-uid")
        whenever(networkCreateSavingsGoalResponse.success).thenReturn(true)

        val result = sut.map(networkCreateSavingsGoalResponse)

        assertThat(result.savingsGoalUid).isEqualTo("test-uid")
        assertThat(result.success).isTrue()
    }

    @Test
    fun map_should_handleNullValues() {
        whenever(networkCreateSavingsGoalResponse.savingsGoalUid).thenReturn(null)
        whenever(networkCreateSavingsGoalResponse.success).thenReturn(null)

        val result = sut.map(networkCreateSavingsGoalResponse)

        assertThat(result.savingsGoalUid).isEmpty()
        assertThat(result.success).isFalse()
    }
}

