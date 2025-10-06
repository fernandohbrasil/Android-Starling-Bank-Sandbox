package com.fernandohbrasil.starlingbanksandbox.data.shared.mapper

import com.fernandohbrasil.starlingbanksandbox.data.shared.model.NetworkCurrencyAndAmount
import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount

interface NetworkToDomainCurrencyAndAmount {
    fun map(networkCurrencyAndAmount: NetworkCurrencyAndAmount?): CurrencyAndAmount
}
