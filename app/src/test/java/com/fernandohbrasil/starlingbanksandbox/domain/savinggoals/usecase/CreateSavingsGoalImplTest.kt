package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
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
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class CreateSavingsGoalImplTest {

    private lateinit var sut: CreateSavingsGoalImpl

    @Mock
    private lateinit var repository: SavingsGoalsRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = CreateSavingsGoalImpl(repository)
    }

    @Test
    fun invoke_should_createRequestAndReturnSuccessResult() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalName = "Test Goal"
        val currency = "GBP"
        val successResult = mock<StarlingApiResult.Success<CreateSavingsGoalResponse>>()
        whenever(repository.createSavingsGoal(any(), any())).thenReturn(successResult)

        val result = sut.invoke(accountUid, savingsGoalName, currency)

        verify(repository).createSavingsGoal(
            accountUid = accountUid,
            createSavingsGoalRequest = CreateSavingsGoalRequest(
                name = savingsGoalName,
                currency = currency
            )
        )
        assertThat(result).isEqualTo(successResult)
    }

    @Test
    fun invoke_should_returnFailureResult() = runTest {
        val accountUid = "test-account-uid"
        val savingsGoalName = "Test Goal"
        val currency = "GBP"
        val failureResult = mock<StarlingApiResult.Failure<StarlingError>>()
        whenever(repository.createSavingsGoal(any(), any())).thenReturn(failureResult)

        val result = sut.invoke(accountUid, savingsGoalName, currency)

        assertThat(result).isEqualTo(failureResult)
    }
}

