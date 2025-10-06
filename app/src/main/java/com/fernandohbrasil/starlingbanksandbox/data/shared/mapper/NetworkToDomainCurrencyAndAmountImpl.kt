package com.fernandohbrasil.starlingbanksandbox.data.shared.mapper

import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount

class NetworkToDomainCurrencyAndAmountImpl : NetworkToDomainCurrencyAndAmount {

    override fun map(networkCurrencyAndAmount: NetworkCurrencyAndAmount?): CurrencyAndAmount {
        return CurrencyAndAmount(
            currency = networkCurrencyAndAmount?.currency.orEmpty(),
            minorUnits = networkCurrencyAndAmount?.minorUnits ?: 0L,
        )
    }
}
