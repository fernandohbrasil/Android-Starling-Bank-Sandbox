package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalRequest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class DomainToNetworkCreateSavingsGoalRequestMapperImplTest {

    private lateinit var sut: DomainToNetworkCreateSavingsGoalRequestMapperImpl

    @Mock
    private lateinit var createSavingsGoalRequest: CreateSavingsGoalRequest

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = DomainToNetworkCreateSavingsGoalRequestMapperImpl()
    }

    @Test
    fun map_should_mapCreateSavingsGoalRequest() {
        whenever(createSavingsGoalRequest.name).thenReturn("Test Savings Goal")
        whenever(createSavingsGoalRequest.currency).thenReturn("GBP")

        val result = sut.map(createSavingsGoalRequest)

        assertThat(result.name).isEqualTo("Test Savings Goal")
        assertThat(result.currency).isEqualTo("GBP")
    }
}

