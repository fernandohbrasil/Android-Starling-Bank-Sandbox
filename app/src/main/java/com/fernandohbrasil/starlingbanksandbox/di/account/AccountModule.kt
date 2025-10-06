package com.fernandohbrasil.starlingbanksandbox.di.account

import com.fernandohbrasil.starlingbanksandbox.data.account.datasource.StarlingBankAccountApi
import com.fernandohbrasil.starlingbanksandbox.data.account.datasource.StarlingBankAccountApiService
import com.fernandohbrasil.starlingbanksandbox.data.account.datasource.StarlingBankAccountApiServiceImpl
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountMapper
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountsMapper
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountsMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountsResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.account.mapper.NetworkToDomainAccountsResultMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.account.repository.AccountRepositoryImpl
import com.fernandohbrasil.starlingbanksandbox.domain.account.repository.AccountRepository
import com.fernandohbrasil.starlingbanksandbox.domain.account.usecase.GetAccounts
import com.fernandohbrasil.starlingbanksandbox.domain.account.usecase.GetAccountsImpl
import com.fernandohbrasil.starlingbanksandbox.presentation.account.viewmodel.AccountViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val accountModule = module {
    single<StarlingBankAccountApi> { get<Retrofit>().create(StarlingBankAccountApi::class.java) }

    factory<StarlingBankAccountApiService> { StarlingBankAccountApiServiceImpl(get()) }

    factory<AccountRepository> { AccountRepositoryImpl(get(), get()) }

    factory<NetworkToDomainAccountsResultMapper> { NetworkToDomainAccountsResultMapperImpl(get()) }
    factory<NetworkToDomainAccountsMapper> { NetworkToDomainAccountsMapperImpl(get()) }
    factory<NetworkToDomainAccountMapper> { NetworkToDomainAccountMapperImpl() }

    factory<GetAccounts> { GetAccountsImpl(get()) }

    viewModel { AccountViewModel(get()) }
}
