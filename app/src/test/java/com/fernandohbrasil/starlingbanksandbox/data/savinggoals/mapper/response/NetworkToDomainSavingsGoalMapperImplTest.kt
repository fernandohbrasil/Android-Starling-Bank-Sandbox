package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.NetworkToDomainCurrencyAndAmount
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.mockito.kotlin.any
import org.mockito.kotlin.isNull

class NetworkToDomainSavingsGoalMapperImplTest {

    private lateinit var sut: NetworkToDomainSavingsGoalMapperImpl

    @Mock
    private lateinit var networkToDomainCurrencyAndAmount: NetworkToDomainCurrencyAndAmount

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = NetworkToDomainSavingsGoalMapperImpl(networkToDomainCurrencyAndAmount)
    }

    @Test
    fun map_should_mapSavingsGoal() {
        val networkCurrencyAndAmount = NetworkCurrencyAndAmount(currency = "GBP", minorUnits = 1000L)
        val currencyAndAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 1000L)
        
        val networkSavingsGoal = NetworkSavingsGoal(
            savingsGoalUid = "test-uid",
            name = "Test Goal",
            totalSaved = networkCurrencyAndAmount,
            state = "ACTIVE"
        )
        
        whenever(networkToDomainCurrencyAndAmount.map(networkCurrencyAndAmount)).thenReturn(currencyAndAmount)

        val result = sut.map(networkSavingsGoal)
        assertThat(result.savingsGoalUid).isEqualTo("test-uid")
        assertThat(result.name).isEqualTo("Test Goal")
        assertThat(result.totalSaved).isEqualTo(currencyAndAmount)
        assertThat(result.state).isEqualTo("ACTIVE")
    }

    @Test
    fun map_should_handleNullValues() {
        val networkSavingsGoal = NetworkSavingsGoal(
            savingsGoalUid = null,
            name = null,
            totalSaved = null,
            state = null
        )
        
        val defaultAmount = CurrencyAndAmount(currency = "", minorUnits = 0L)
        whenever(networkToDomainCurrencyAndAmount.map(isNull())).thenReturn(defaultAmount)
        whenever(networkToDomainCurrencyAndAmount.map(any())).thenReturn(defaultAmount)

        val result = sut.map(networkSavingsGoal)
        assertThat(result.savingsGoalUid).isEmpty()
        assertThat(result.name).isEmpty()
        assertThat(result.state).isEmpty()
    }
}
