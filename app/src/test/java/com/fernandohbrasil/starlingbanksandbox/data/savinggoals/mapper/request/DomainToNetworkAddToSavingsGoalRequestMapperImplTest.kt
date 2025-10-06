package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class DomainToNetworkAddToSavingsGoalRequestMapperImplTest {

    private lateinit var sut: DomainToNetworkAddToSavingsGoalRequestMapperImpl

    @Mock
    private lateinit var addToSavingsGoalRequest: AddToSavingsGoalRequest

    @Mock
    private lateinit var currencyAndAmount: CurrencyAndAmount

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = DomainToNetworkAddToSavingsGoalRequestMapperImpl()
    }

    @Test
    fun map_should_mapAddToSavingsGoalRequest() {
        whenever(currencyAndAmount.currency).thenReturn("GBP")
        whenever(currencyAndAmount.minorUnits).thenReturn(1000L)
        whenever(addToSavingsGoalRequest.amount).thenReturn(currencyAndAmount)

        val result = sut.map(addToSavingsGoalRequest)

        assertThat(result.amount?.currency).isEqualTo("GBP")
        assertThat(result.amount?.minorUnits).isEqualTo(1000L)
    }
}
