package com.storeflow.app.ui.util

import java.math.BigDecimal
import org.junit.Assert.assertEquals
import org.junit.Test

class PriceFormatterTest {

    @Test
    fun formatsWholeEuroAmountsWithTwoDecimals() {
        assertEquals("12.00", PriceFormatter.formatAmount(BigDecimal("12")))
    }

    @Test
    fun formatsAmountsWithOneDecimalPlace() {
        assertEquals("7.50", PriceFormatter.formatAmount(BigDecimal("7.5")))
    }

    @Test
    fun roundsHalfUpToCents() {
        assertEquals("13.00", PriceFormatter.formatAmount(BigDecimal("12.995")))
        assertEquals("2.79", PriceFormatter.formatAmount(BigDecimal("2.785")))
    }

    @Test
    fun keepsTwoDecimalPricesUnchanged() {
        assertEquals("12.99", PriceFormatter.formatAmount(BigDecimal("12.99")))
        assertEquals("24.99", PriceFormatter.formatAmount(BigDecimal("24.99")))
    }
}
