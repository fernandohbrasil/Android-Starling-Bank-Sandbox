package com.fernandohbrasil.starlingbanksandbox.domain.shared.extensions

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import java.math.BigDecimal
import java.math.RoundingMode

fun CurrencyAndAmount.toMajorUnits(): BigDecimal {
    return BigDecimal(minorUnits).divide(BigDecimal(100), 2, RoundingMode.HALF_UP)
}

fun CurrencyAndAmount.roundUpToPound(): CurrencyAndAmount {
    val majorUnits = toMajorUnits()
    return if (majorUnits == majorUnits.setScale(0, RoundingMode.DOWN)) {
        CurrencyAndAmount(currency, 0)
    } else {
        val nextWholeUnit = majorUnits.setScale(0, RoundingMode.UP)
        val roundUpAmount = nextWholeUnit.subtract(majorUnits)
        CurrencyAndAmount(currency, roundUpAmount.multiply(BigDecimal(100)).toLong())
    }
}

fun CurrencyAndAmount.isPositive(): Boolean = minorUnits > 0

operator fun CurrencyAndAmount.plus(other: CurrencyAndAmount): CurrencyAndAmount {
    require(currency == other.currency) { "Cannot add different currencies" }
    return CurrencyAndAmount(currency, minorUnits + other.minorUnits)
}
