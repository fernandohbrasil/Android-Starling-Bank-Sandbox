package com.fernandohbrasil.starlingbanksandbox.data.shared.mapper

import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount

class DomainToNetworkCurrencyAndAmountImpl : DomainToNetworkCurrencyAndAmount {

    override fun map(currencyAndAmount: CurrencyAndAmount): NetworkCurrencyAndAmount {
        return NetworkCurrencyAndAmount(
            currency = currencyAndAmount.currency,
            minorUnits = currencyAndAmount.minorUnits,
        )
    }
}
