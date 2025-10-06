package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class GetSavingsGoalsImpl(
    private val repository: SavingsGoalsRepository,
) : GetSavingsGoals {

    override suspend fun invoke(accountUid: String): StarlingApiResult<List<SavingsGoal>, StarlingError> {
        return repository.getSavingsGoals(accountUid)
    }
}
