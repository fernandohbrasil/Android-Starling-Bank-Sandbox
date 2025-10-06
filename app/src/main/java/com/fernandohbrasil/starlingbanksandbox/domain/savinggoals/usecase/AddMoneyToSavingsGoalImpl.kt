package com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import java.util.*

class AddMoneyToSavingsGoalImpl(
    private val repository: SavingsGoalsRepository,
) : AddMoneyToSavingsGoal {

    override suspend fun invoke(
        accountUid: String,
        savingsGoalUid: String,
        amount: CurrencyAndAmount
    ): StarlingApiResult<AddToSavingsGoalResponse, StarlingError> {
        val transferRequest = AddToSavingsGoalRequest(amount = amount)
        val transferUid = UUID.randomUUID().toString()
        
        return repository.transferToSavingsGoal(
            accountUid = accountUid,
            savingsGoalUid = savingsGoalUid,
            transferUid = transferUid,
            addToSavingsGoalRequest = transferRequest
        )
    }
}
