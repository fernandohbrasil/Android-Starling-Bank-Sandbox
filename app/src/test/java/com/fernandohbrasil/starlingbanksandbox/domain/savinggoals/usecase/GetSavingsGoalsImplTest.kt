package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class GetSavingsGoalsImplTest {

    private lateinit var sut: GetSavingsGoalsImpl

    @Mock
    private lateinit var repository: SavingsGoalsRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        sut = GetSavingsGoalsImpl(repository)
    }

    @Test
    fun invoke_should_returnSuccessResult() = runTest {
        val accountUid = "test-account-uid"
        val successResult = mock<StarlingApiResult.Success<List<SavingsGoal>>>()
        whenever(repository.getSavingsGoals(accountUid)).thenReturn(successResult)

        val result = sut.invoke(accountUid)

        assertThat(result).isEqualTo(successResult)
    }

    @Test
    fun invoke_should_returnFailureResult() = runTest {
        val accountUid = "test-account-uid"
        val failureResult = mock<StarlingApiResult.Failure<StarlingError>>()
        whenever(repository.getSavingsGoals(accountUid)).thenReturn(failureResult)

        val result = sut.invoke(accountUid)

        assertThat(result).isEqualTo(failureResult)
    }
}

