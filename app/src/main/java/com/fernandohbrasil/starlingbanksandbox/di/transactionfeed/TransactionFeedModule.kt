package com.fernandohbrasil.starlingbanksandbox.di.transactionfeed

import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.DomainToNetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.DomainToNetworkCurrencyAndAmountImpl
import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.NetworkToDomainCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.data.shared.mapper.NetworkToDomainCurrencyAndAmountImpl
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource.StarlingBankTransactionFeedApi
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource.StarlingBankTransactionFeedApiService
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.datasource.StarlingBankTransactionFeedApiServiceImpl
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.DomainToNetworkTransactionsRequestMapper
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.DomainToNetworkTransactionsRequestMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionListResultMapper
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionListResultMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionMapper
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionsMapper
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper.NetworkToDomainTransactionsMapperImpl
import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.repository.TransactionFeedRepositoryImpl
import com.fernandohbrasil.starlingbanksandbox.domain.shared.filter.OutTransactionFilter
import com.fernandohbrasil.starlingbanksandbox.domain.shared.filter.TransactionFilter
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.repository.TransactionFeedRepository
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.CreateRoundUpDetailsUseCase
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.CreateRoundUpDetailsUseCaseImpl
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.GetWeeklyTransactions
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase.GetWeeklyTransactionsImpl
import com.fernandohbrasil.starlingbanksandbox.presentation.transactionfeed.viewmodel.TransactionViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val transactionFeedModule = module {
    single<StarlingBankTransactionFeedApi> {
        get<Retrofit>().create(StarlingBankTransactionFeedApi::class.java)
    }

    factory<StarlingBankTransactionFeedApiService> { StarlingBankTransactionFeedApiServiceImpl(get()) }

    factory<NetworkToDomainTransactionMapper> { NetworkToDomainTransactionMapperImpl(get()) }
    factory<DomainToNetworkCurrencyAndAmount> { DomainToNetworkCurrencyAndAmountImpl() }
    factory<NetworkToDomainCurrencyAndAmount> { NetworkToDomainCurrencyAndAmountImpl() }
    factory<NetworkToDomainTransactionsMapper> { NetworkToDomainTransactionsMapperImpl(get()) }
    factory<DomainToNetworkTransactionsRequestMapper> { DomainToNetworkTransactionsRequestMapperImpl() }
    factory<NetworkToDomainTransactionListResultMapper> { NetworkToDomainTransactionListResultMapperImpl(get()) }

    factory<TransactionFeedRepository> { TransactionFeedRepositoryImpl(get(), get(), get()) }

    factory<GetWeeklyTransactions> { GetWeeklyTransactionsImpl(get<TransactionFeedRepository>()) }
    factory<TransactionFilter> { OutTransactionFilter() }
    factory<CreateRoundUpDetailsUseCase> { CreateRoundUpDetailsUseCaseImpl(get()) }

    viewModel { TransactionViewModel(get(), get()) }
}
