package com.storeflow.app.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.storeflow.app.R
import com.storeflow.app.data.model.ProductStatus
import com.storeflow.app.ui.theme.LocalProductStatusColors

/**
 * Pill-shaped product status indicator.
 *
 * The status is conveyed by a readable label as well as by color: green for
 * ACTIVE, gray for INACTIVE, and red for OUT_OF_STOCK. Colors come from the
 * light/dark status palette provided by StoreFlowTheme.
 */
@Composable
internal fun ProductStatusBadge(
    status: ProductStatus,
    modifier: Modifier = Modifier,
) {
    val label = stringResource(status.labelRes())
    val colors = LocalProductStatusColors.current.colorFor(status)

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(percent = 50),
        color = colors.container,
        contentColor = colors.content,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatusDot(color = colors.content)
            Spacer(Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun StatusDot(color: Color) {
    Box(
        modifier = Modifier
            .size(7.dp)
            .background(color = color, shape = CircleShape),
    )
}

@StringRes
private fun ProductStatus.labelRes(): Int = when (this) {
    ProductStatus.ACTIVE -> R.string.product_status_active
    ProductStatus.INACTIVE -> R.string.product_status_inactive
    ProductStatus.OUT_OF_STOCK -> R.string.product_status_out_of_stock
}
