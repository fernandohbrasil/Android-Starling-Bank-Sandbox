package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkCreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalRequest

class DomainToNetworkCreateSavingsGoalRequestMapperImpl : DomainToNetworkCreateSavingsGoalRequestMapper {

    override fun map(createSavingsGoalRequest: CreateSavingsGoalRequest): NetworkCreateSavingsGoalRequest {
        return NetworkCreateSavingsGoalRequest(
            name = createSavingsGoalRequest.name,
            currency = createSavingsGoalRequest.currency,
        )
    }
}
