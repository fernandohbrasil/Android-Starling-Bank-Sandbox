package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.shared.mapApiResult
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class NetworkToDomainCreateSavingsGoalResultMapperImpl(
    private val savingsGoalMapper: NetworkToDomainCreateSavingsGoalResponseMapper
) : NetworkToDomainCreateSavingsGoalResultMapper {

    override fun map(
        result: StarlingApiResult<NetworkCreateSavingsGoalResponse, StarlingError>,
    ): StarlingApiResult<CreateSavingsGoalResponse, StarlingError> {
        return mapApiResult(
            result,
            savingsGoalMapper::map,
        )
    }
}
