package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.model.response.NetworkSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface NetworkToDomainSavingsGoalsResultMapper {

    fun map(
        result: StarlingApiResult<NetworkSavingsGoals, StarlingError>,
    ): StarlingApiResult<List<SavingsGoal>, StarlingError>
}
