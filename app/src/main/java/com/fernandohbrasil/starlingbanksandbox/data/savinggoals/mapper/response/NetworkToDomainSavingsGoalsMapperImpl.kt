package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal

class NetworkToDomainSavingsGoalsMapperImpl(
    private val networkToDomainSavingsGoalMapper: NetworkToDomainSavingsGoalMapper,
) : NetworkToDomainSavingsGoalsMapper {

    override fun map(networkSavingsGoals: NetworkSavingsGoals): List<SavingsGoal> {
        return networkSavingsGoals.savingsGoalList?.map {
            networkToDomainSavingsGoalMapper.map(it)
        } ?: emptyList()
    }
}
