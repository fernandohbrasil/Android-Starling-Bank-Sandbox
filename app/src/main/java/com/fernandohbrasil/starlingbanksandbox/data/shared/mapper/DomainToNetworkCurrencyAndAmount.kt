package com.fernandohbrasil.starlingbanksandbox.data.shared.mapper

import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount

interface DomainToNetworkCurrencyAndAmount {
    fun map(currencyAndAmount: CurrencyAndAmount): NetworkCurrencyAndAmount
}
