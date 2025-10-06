package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class NetworkToDomainSavingsGoalsMapperImplTest {

    private lateinit var sut: NetworkToDomainSavingsGoalsMapperImpl

    @Mock
    private lateinit var networkToDomainSavingsGoalMapper: NetworkToDomainSavingsGoalMapper

    @Mock
    private lateinit var networkSavingsGoals: NetworkSavingsGoals

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainSavingsGoalsMapperImpl(networkToDomainSavingsGoalMapper)
    }

    @Test
    fun map_should_mapSavingsGoalsAsEmptyList_when_savingsGoalListIsNull() {
        whenever(networkSavingsGoals.savingsGoalList).thenReturn(null)

        val result = sut.map(networkSavingsGoals)

        assertThat(result).isEmpty()
    }

    @Test
    fun map_should_mapSavingsGoals_when_savingsGoalListIsNotNull() {
        val networkSavingsGoal = mock<NetworkSavingsGoal>()
        val savingsGoal = mock<SavingsGoal>()
        whenever(networkToDomainSavingsGoalMapper.map(networkSavingsGoal)).thenReturn(savingsGoal)
        whenever(networkSavingsGoals.savingsGoalList).thenReturn(listOf(networkSavingsGoal))

        val result = sut.map(networkSavingsGoals)

        assertThat(result).isEqualTo(listOf(savingsGoal))
    }
}

