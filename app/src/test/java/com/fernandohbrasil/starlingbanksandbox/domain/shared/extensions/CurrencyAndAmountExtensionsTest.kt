package com.fernandohbrasil.starlingbanksandbox.domain.shared.extensions

import com.fernandohbrasil.starlingbanksandbox.domain.shared.model.CurrencyAndAmount
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import java.math.BigDecimal

class CurrencyAndAmountExtensionsTest {

    @Test
    fun toMajorUnits_should_convertCorrectly() {
        val currencyAndAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 1234L)

        val result = currencyAndAmount.toMajorUnits()

        assertThat(result).isEqualTo(BigDecimal("12.34"))
    }

    @Test
    fun toMajorUnits_should_handleZero() {
        val currencyAndAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 0L)

        val result = currencyAndAmount.toMajorUnits()

        assertThat(result).isEqualTo(BigDecimal("0.00"))
    }

    @Test
    fun roundUpToPound_should_roundUpWhenNeeded() {
        val currencyAndAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 1234L)

        val result = currencyAndAmount.roundUpToPound()

        assertThat(result.currency).isEqualTo("GBP")
        assertThat(result.minorUnits).isEqualTo(66L)
    }

    @Test
    fun roundUpToPound_should_returnZeroWhenAlreadyWhole() {
        val currencyAndAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 1200L)

        val result = currencyAndAmount.roundUpToPound()

        assertThat(result.currency).isEqualTo("GBP")
        assertThat(result.minorUnits).isEqualTo(0L)
    }

    @Test
    fun isPositive_should_returnTrueForPositive() {
        val currencyAndAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 100L)

        val result = currencyAndAmount.isPositive()

        assertThat(result).isTrue()
    }

    @Test
    fun isPositive_should_returnFalseForZeroOrNegative() {
        val zeroAmount = CurrencyAndAmount(currency = "GBP", minorUnits = 0L)
        val negativeAmount = CurrencyAndAmount(currency = "GBP", minorUnits = -100L)

        assertThat(zeroAmount.isPositive()).isFalse()
        assertThat(negativeAmount.isPositive()).isFalse()
    }

    @Test
    fun plus_should_addSameCurrency() {
        val amount1 = CurrencyAndAmount(currency = "GBP", minorUnits = 1000L)
        val amount2 = CurrencyAndAmount(currency = "GBP", minorUnits = 500L)

        val result = amount1 + amount2

        assertThat(result.currency).isEqualTo("GBP")
        assertThat(result.minorUnits).isEqualTo(1500L)
    }

    @Test
    fun plus_should_throwExceptionForDifferentCurrencies() {
        val amount1 = CurrencyAndAmount(currency = "GBP", minorUnits = 1000L)
        val amount2 = CurrencyAndAmount(currency = "USD", minorUnits = 500L)

        try {
            amount1 + amount2
            assertThat(false).isTrue()
        } catch (e: IllegalArgumentException) {
            assertThat(e.message).isEqualTo("Cannot add different currencies")
        }
    }
}