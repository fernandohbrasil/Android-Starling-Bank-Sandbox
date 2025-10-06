package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse

interface NetworkToDomainAddToSavingsGoalMapper {
    fun map(networkAddToSavingsGoalResponse: NetworkAddToSavingsGoalResponse): AddToSavingsGoalResponse
}
