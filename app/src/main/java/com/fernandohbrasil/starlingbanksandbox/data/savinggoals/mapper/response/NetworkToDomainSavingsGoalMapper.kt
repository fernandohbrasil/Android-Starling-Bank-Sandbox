package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal

interface NetworkToDomainSavingsGoalMapper {
    fun map(networkSavingsGoal: NetworkSavingsGoal): SavingsGoal
}
