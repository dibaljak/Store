package com.storeflow.app.data.model

/**
 * A store assigned to the current sales promoter.
 *
 * Only the fields needed by the MVP live here. Worker assignment, coordinates,
 * opening hours, and other store metadata can be added later without changing
 * the screen APIs, because screens receive IDs rather than whole objects.
 */
data class Store(
    val id: String,
    val name: String,
    val address: String,
    val city: String,
)
