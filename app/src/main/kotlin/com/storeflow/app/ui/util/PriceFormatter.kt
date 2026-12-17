package com.storeflow.app.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import com.storeflow.app.R
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Formats EUR amounts deterministically as a plain decimal string with two
 * fraction digits. The currency symbol comes from a string resource so the UI
 * never hardcodes it; [rememberPriceText] combines both pieces.
 */
object PriceFormatter {

    private const val EUR_SCALE = 2

    fun formatAmount(price: BigDecimal): String =
        price.setScale(EUR_SCALE, RoundingMode.HALF_UP).toPlainString()
}

/**
 * Returns the display price, for example "€12.99".
 *
 * The result is remembered per [price] value; if the locale changes, the
 * resource lookup still refreshes because it is read from the composition.
 */
@Composable
fun rememberPriceText(price: BigDecimal): String {
    val amount = remember(price) { PriceFormatter.formatAmount(price) }
    return stringResource(R.string.price_format_eur, amount)
}
