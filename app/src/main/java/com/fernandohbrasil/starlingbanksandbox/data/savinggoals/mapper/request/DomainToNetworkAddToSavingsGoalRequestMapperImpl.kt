package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.request.NetworkAddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalRequest

class DomainToNetworkAddToSavingsGoalRequestMapperImpl : DomainToNetworkAddToSavingsGoalRequestMapper {

    override fun map(addToSavingsGoalRequest: AddToSavingsGoalRequest): NetworkAddToSavingsGoalRequest {
        return NetworkAddToSavingsGoalRequest(
            amount = NetworkCurrencyAndAmount(
                currency = addToSavingsGoalRequest.amount.currency,
                minorUnits = addToSavingsGoalRequest.amount.minorUnits,
            )
        )
    }
}
