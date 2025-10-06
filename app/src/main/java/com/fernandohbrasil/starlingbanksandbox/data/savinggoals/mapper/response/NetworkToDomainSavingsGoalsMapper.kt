package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal

interface NetworkToDomainSavingsGoalsMapper {
    fun map(networkSavingsGoals: NetworkSavingsGoals): List<SavingsGoal>
}
