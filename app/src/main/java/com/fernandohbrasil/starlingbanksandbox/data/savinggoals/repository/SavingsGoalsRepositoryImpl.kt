package com.fernandohbrasil.starlingbanksandbox.data.savinggoals.repository

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource.StarlingBankSavingsGoalsApiService
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkAddToSavingsGoalRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkCreateSavingsGoalRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainAddToSavingsGoalResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainCreateSavingsGoalResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalsMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalsResultMapper
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.AddToSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalRequest
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.CreateSavingsGoalResponse
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

class SavingsGoalsRepositoryImpl(
    private val apiService: StarlingBankSavingsGoalsApiService,
    private val domainToNetworkCreateSavingsGoalRequestMapper: DomainToNetworkCreateSavingsGoalRequestMapper,
    private val networkToDomainCreateSavingsGoalResultMapper: NetworkToDomainCreateSavingsGoalResultMapper,
    private val domainToNetworkAddToSavingsGoalRequestMapper: DomainToNetworkAddToSavingsGoalRequestMapper,
    private val networkToDomainAddToSavingsGoalResultMapper: NetworkToDomainAddToSavingsGoalResultMapper,
    private val networkToDomainSavingsGoalsResultMapper: NetworkToDomainSavingsGoalsResultMapper,
) : SavingsGoalsRepository {

    override suspend fun getSavingsGoals(
        accountUid: String,
    ): StarlingApiResult<List<SavingsGoal>, StarlingError> {
        val networkResult = apiService.getSavingsGoals(accountUid)
        return networkToDomainSavingsGoalsResultMapper.map(networkResult)
    }

    override suspend fun createSavingsGoal(
        accountUid: String,
        createSavingsGoalRequest: CreateSavingsGoalRequest,
    ): StarlingApiResult<CreateSavingsGoalResponse, StarlingError> {
        val networkRequest = domainToNetworkCreateSavingsGoalRequestMapper.map(createSavingsGoalRequest)
        val networkResult = apiService.createSavingsGoal(accountUid, networkRequest)
        return networkToDomainCreateSavingsGoalResultMapper.map(networkResult)
    }

    override suspend fun transferToSavingsGoal(
        accountUid: String,
        savingsGoalUid: String,
        transferUid: String,
        addToSavingsGoalRequest: AddToSavingsGoalRequest,
    ): StarlingApiResult<AddToSavingsGoalResponse, StarlingError> {
        val networkRequest = domainToNetworkAddToSavingsGoalRequestMapper.map(addToSavingsGoalRequest)
        val networkResult = apiService.addToSavingsGoal(accountUid, savingsGoalUid, transferUid, networkRequest)
        return networkToDomainAddToSavingsGoalResultMapper.map(networkResult)
    }
}
