package com.storeflow.app.data.model

/**
 * Availability of a product in the context of the promoter's assignment.
 *
 * The UI maps each value to a human-readable label and a semantic status
 * color, so adding or renaming a case only requires updating that mapping.
 */
enum class ProductStatus {
    ACTIVE,
    INACTIVE,
    OUT_OF_STOCK,
}
