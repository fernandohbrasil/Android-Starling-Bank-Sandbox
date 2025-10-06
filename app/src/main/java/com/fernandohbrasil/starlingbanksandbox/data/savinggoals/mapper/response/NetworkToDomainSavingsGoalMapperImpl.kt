package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.NetworkToDomainCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal

class NetworkToDomainSavingsGoalMapperImpl(
    private val networkToDomainCurrencyAndAmount: NetworkToDomainCurrencyAndAmount,
) : NetworkToDomainSavingsGoalMapper {

    override fun map(networkSavingsGoal: NetworkSavingsGoal): SavingsGoal {
        return SavingsGoal(
            savingsGoalUid = networkSavingsGoal.savingsGoalUid.orEmpty(),
            name = networkSavingsGoal.name.orEmpty(),
            totalSaved = networkToDomainCurrencyAndAmount.map(networkSavingsGoal.totalSaved),
            state = networkSavingsGoal.state.orEmpty(),
        )
    }
}
