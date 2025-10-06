package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.shared.mapApiResult
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkAddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class NetworkToDomainAddToSavingsGoalResultMapperImpl(
    private val networkToDomainAddToSavingsGoalMapper: NetworkToDomainAddToSavingsGoalMapper,
) : NetworkToDomainAddToSavingsGoalResultMapper {

    override fun map(
        result: StarlingApiResult<NetworkAddToSavingsGoalResponse, StarlingError>,
    ): StarlingApiResult<AddToSavingsGoalResponse, StarlingError> {
        return mapApiResult(
            result,
            networkToDomainAddToSavingsGoalMapper::map,
        )
    }
}
