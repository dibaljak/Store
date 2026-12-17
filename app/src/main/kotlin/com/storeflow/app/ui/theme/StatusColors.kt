package com.storeflow.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.storeflow.app.data.model.ProductStatus

/** Container and content colors for a product status badge. */
@Immutable
data class ProductStatusColor(
    val container: Color,
    val content: Color,
)

/** Status palette exposed through [LocalProductStatusColors]. */
@Immutable
data class ProductStatusColors(
    val active: ProductStatusColor,
    val inactive: ProductStatusColor,
    val outOfStock: ProductStatusColor,
) {
    fun colorFor(status: ProductStatus): ProductStatusColor = when (status) {
        ProductStatus.ACTIVE -> active
        ProductStatus.INACTIVE -> inactive
        ProductStatus.OUT_OF_STOCK -> outOfStock
    }
}

internal val LightProductStatusColors = ProductStatusColors(
    active = ProductStatusColor(
        container = Color(0xFFD7F5E4),
        content = Color(0xFF0B5D3B),
    ),
    inactive = ProductStatusColor(
        container = Color(0xFFE8EAED),
        content = Color(0xFF4A5058),
    ),
    outOfStock = ProductStatusColor(
        container = Color(0xFFFCE0DE),
        content = Color(0xFFA4221D),
    ),
)

internal val DarkProductStatusColors = ProductStatusColors(
    active = ProductStatusColor(
        container = Color(0xFF123D2B),
        content = Color(0xFF8FE3BB),
    ),
    inactive = ProductStatusColor(
        container = Color(0xFF30363C),
        content = Color(0xFFC7CDD4),
    ),
    outOfStock = ProductStatusColor(
        container = Color(0xFF4E1D1B),
        content = Color(0xFFFFB4AC),
    ),
)

internal val LocalProductStatusColors = staticCompositionLocalOf { LightProductStatusColors }
