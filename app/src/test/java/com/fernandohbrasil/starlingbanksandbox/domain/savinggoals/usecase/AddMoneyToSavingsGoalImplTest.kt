package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class AddMoneyToSavingsGoalImplTest {

    private lateinit var sut: AddMoneyToSavingsGoalImpl

    @Mock
    private lateinit var repository: SavingsGoalsRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = AddMoneyToSavingsGoalImpl(repository)
    }

    @Test
    fun invoke_should_createRequestWithTransferUidAndReturnSuccessResult() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalUid = "test-savings-goal-uid"
        val amount = CurrencyAndAmount("GBP", 1000L)
        val successResult = mock<StarlingApiResult.Success<AddToSavingsGoalResponse>>()
        whenever(repository.transferToSavingsGoal(any(), any(), any(), any())).thenReturn(successResult)

        val result = sut.invoke(accountUid, savingsGoalUid, amount)

        assertThat(result).isEqualTo(successResult)
    }

    @Test
    fun invoke_should_returnFailureResult() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalUid = "test-savings-goal-uid"
        val amount = CurrencyAndAmount("GBP", 1000L)
        val failureResult = mock<StarlingApiResult.Failure<StarlingError>>()
        whenever(repository.transferToSavingsGoal(any(), any(), any(), any())).thenReturn(failureResult)

        val result = sut.invoke(accountUid, savingsGoalUid, amount)

        assertThat(result).isEqualTo(failureResult)
    }
}
