package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse

class NetworkToDomainAddToSavingsGoalMapperImpl : NetworkToDomainAddToSavingsGoalMapper {
    
    override fun map(networkAddToSavingsGoalResponse: NetworkAddToSavingsGoalResponse): AddToSavingsGoalResponse {
        return AddToSavingsGoalResponse(
            transferUid = networkAddToSavingsGoalResponse.transferUid.orEmpty(),
            success = networkAddToSavingsGoalResponse.success ?: false,
        )
    }
}
