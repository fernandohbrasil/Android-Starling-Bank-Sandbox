package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse

class NetworkToDomainCreateSavingsGoalResponseMapperImpl : NetworkToDomainCreateSavingsGoalResponseMapper {

    override fun map(networkCreateSavingsGoalResponse: NetworkCreateSavingsGoalResponse): CreateSavingsGoalResponse {
        return CreateSavingsGoalResponse(
            savingsGoalUid = networkCreateSavingsGoalResponse.savingsGoalUid.orEmpty(),
            success = networkCreateSavingsGoalResponse.success ?: false,
        )
    }
}
