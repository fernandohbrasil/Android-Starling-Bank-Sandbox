package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface GetSavingsGoals {
    suspend operator fun invoke(accountUid: String): StarlingApiResult<List<SavingsGoal>, StarlingError>
}
