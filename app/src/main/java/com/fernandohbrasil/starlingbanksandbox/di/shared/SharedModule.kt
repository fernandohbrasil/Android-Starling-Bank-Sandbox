package com.fernandohbrasil.starlingbanksandbox.di.shared

import com.fernandohbrasil.starlingbanksandbox.domain.shared.filter.OutTransactionFilter
import com.fernandohbrasil.starlingbanksandbox.domain.shared.filter.TransactionFilter
import org.koin.dsl.module

val sharedModule = module {
    factory<TransactionFilter> { OutTransactionFilter() }
}
