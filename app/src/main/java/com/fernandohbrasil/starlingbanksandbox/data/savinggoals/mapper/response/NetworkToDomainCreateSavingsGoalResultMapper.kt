package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkCreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface NetworkToDomainCreateSavingsGoalResultMapper {

    fun map(
        result: StarlingApiResult<NetworkCreateSavingsGoalResponse, StarlingError>,
    ): StarlingApiResult<CreateSavingsGoalResponse, StarlingError>
}
