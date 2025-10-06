package com.fernandohbrasil.starlingbanksandbox.di.savinggoals

import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource.StarlingBankSavingsGoalsApi
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource.StarlingBankSavingsGoalsApiService
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.datasource.StarlingBankSavingsGoalsApiServiceImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkAddToSavingsGoalRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkAddToSavingsGoalRequestMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkCreateSavingsGoalRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.request.DomainToNetworkCreateSavingsGoalRequestMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainAddToSavingsGoalMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainAddToSavingsGoalMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainAddToSavingsGoalResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainAddToSavingsGoalResultMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainCreateSavingsGoalResponseMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainCreateSavingsGoalResponseMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainCreateSavingsGoalResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainCreateSavingsGoalResultMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalsMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalsMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalsResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.mapper.response.NetworkToDomainSavingsGoalsResultMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.savinggoals.repository.SavingsGoalsRepositoryImpl
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.repository.SavingsGoalsRepository
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CalculateRoundUp
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CalculateRoundUpImpl
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CreateSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.CreateSavingsGoalImpl
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.GetSavingsGoals
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.GetSavingsGoalsImpl
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.AddMoneyToSavingsGoal
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.usecase.AddMoneyToSavingsGoalImpl
import com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.viewmodel.SavingsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val savingGoalsModule = module {

    single<StarlingBankSavingsGoalsApi> {
        get<Retrofit>().create(StarlingBankSavingsGoalsApi::class.java)
    }

    factory<StarlingBankSavingsGoalsApiService> { StarlingBankSavingsGoalsApiServiceImpl(get()) }

    factory<DomainToNetworkCreateSavingsGoalRequestMapper> { DomainToNetworkCreateSavingsGoalRequestMapperImpl() }
    factory<NetworkToDomainCreateSavingsGoalResponseMapper> { NetworkToDomainCreateSavingsGoalResponseMapperImpl() }
    factory<NetworkToDomainCreateSavingsGoalResultMapper> { NetworkToDomainCreateSavingsGoalResultMapperImpl(get()) }
    factory<DomainToNetworkAddToSavingsGoalRequestMapper> { DomainToNetworkAddToSavingsGoalRequestMapperImpl() }
    factory<NetworkToDomainAddToSavingsGoalMapper> { NetworkToDomainAddToSavingsGoalMapperImpl() }
    factory<NetworkToDomainAddToSavingsGoalResultMapper> { NetworkToDomainAddToSavingsGoalResultMapperImpl(get()) }
    factory<NetworkToDomainSavingsGoalsMapper> { NetworkToDomainSavingsGoalsMapperImpl(get()) }
    factory<NetworkToDomainSavingsGoalMapper> { NetworkToDomainSavingsGoalMapperImpl(get()) }
    factory<NetworkToDomainSavingsGoalsResultMapper> { NetworkToDomainSavingsGoalsResultMapperImpl(get()) }

    factory<SavingsGoalsRepository> { SavingsGoalsRepositoryImpl(get(), get(), get(), get(), get(), get()) }

    factory<CalculateRoundUp> { CalculateRoundUpImpl(get()) }
    factory<GetSavingsGoals> { GetSavingsGoalsImpl(get()) }
    factory<CreateSavingsGoal> { CreateSavingsGoalImpl(get()) }
    factory<AddMoneyToSavingsGoal> { AddMoneyToSavingsGoalImpl(get()) }

    viewModel { SavingsViewModel(get(), get(), get(), get()) }
}
