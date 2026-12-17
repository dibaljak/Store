package com.storeflow.app.data.repository

import com.storeflow.app.data.model.Product
import com.storeflow.app.data.model.ProductStatus
import com.storeflow.app.data.model.Store
import java.math.BigDecimal

private fun eur(value: String): BigDecimal = BigDecimal(value)

/**
 * Realistic sample data for the in-memory MVP.
 *
 * There are four assigned stores with five products each. Every store has a
 * blend of ACTIVE, INACTIVE, and OUT_OF_STOCK items, and prices range from
 * low-cost impulse purchases to premium items.
 */
object SampleStoreData {

    val stores: List<Store> = listOf(
        Store(
            id = "store-001",
            name = "Arena Center Store",
            address = "Jadranska 2",
            city = "Zagreb",
        ),
        Store(
            id = "store-002",
            name = "Split City Market",
            address = "Marmontova 12",
            city = "Split",
        ),
        Store(
            id = "store-003",
            name = "Rijeka Korzo Shop",
            address = "Korzo 28",
            city = "Rijeka",
        ),
        Store(
            id = "store-004",
            name = "Osijek Riverside Store",
            address = "Županijska 9",
            city = "Osijek",
        ),
    )

    val products: List<Product> = listOf(
        // Arena Center Store
        Product(
            id = "prod-001",
            storeId = "store-001",
            name = "HydraGlow Face Serum 30 ml",
            sku = "HG-SERUM-30",
            description = "A lightweight daily serum with hyaluronic acid and vitamin B5. " +
                "It hydrates and smooths the skin without a sticky finish.",
            price = eur("24.99"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-002",
            storeId = "store-001",
            name = "HydraGlow Day Cream SPF 30",
            sku = "HG-CREAM-SPF30",
            description = "A nourishing day cream with SPF 30 that helps protect skin from UV " +
                "exposure while keeping it comfortable and hydrated.",
            price = eur("18.50"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-003",
            storeId = "store-001",
            name = "PureCare Micellar Water 400 ml",
            sku = "PC-MICELLAR-400",
            description = "A gentle no-rinse cleanser that lifts makeup and daily impurities. " +
                "Suitable for face, eyes, and lips.",
            price = eur("7.99"),
            status = ProductStatus.OUT_OF_STOCK,
        ),
        Product(
            id = "prod-004",
            storeId = "store-001",
            name = "Velvet Lip Balm - Rose",
            sku = "VL-LIP-ROSE",
            description = "A tinted lip balm with shea butter for everyday moisture and a " +
                "soft rose finish.",
            price = eur("4.49"),
            status = ProductStatus.INACTIVE,
        ),
        Product(
            id = "prod-005",
            storeId = "store-001",
            name = "Silk Repair Hair Mask 200 ml",
            sku = "SR-MASK-200",
            description = "An intensive weekly treatment with keratin and argan oil for " +
                "softer, easier-to-manage hair.",
            price = eur("12.99"),
            status = ProductStatus.ACTIVE,
        ),

        // Split City Market
        Product(
            id = "prod-006",
            storeId = "store-002",
            name = "Citrus Burst Shower Gel 500 ml",
            sku = "CB-SHOWER-500",
            description = "A refreshing shower gel with citrus extracts that cleanses gently " +
                "and leaves a bright, clean scent.",
            price = eur("6.75"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-007",
            storeId = "store-002",
            name = "Citrus Burst Hand Wash 300 ml",
            sku = "CB-HAND-300",
            description = "A mild liquid hand soap with glycerin, formulated for frequent " +
                "washing without drying out the skin.",
            price = eur("3.99"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-008",
            storeId = "store-002",
            name = "Fresh Mint Toothpaste 100 ml",
            sku = "FM-TOOTH-100",
            description = "A daily fluoride toothpaste with a cool mint flavor for fresh breath " +
                "and effective plaque removal.",
            price = eur("2.85"),
            status = ProductStatus.OUT_OF_STOCK,
        ),
        Product(
            id = "prod-009",
            storeId = "store-002",
            name = "Soft Touch Cotton Pads 100 pcs",
            sku = "ST-PADS-100",
            description = "Soft, lint-free cotton pads for makeup removal, toning, and " +
                "everyday facial care.",
            price = eur("2.49"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-010",
            storeId = "store-002",
            name = "Aloe Soothing Body Lotion 250 ml",
            sku = "AS-LOTION-250",
            description = "A fast-absorbing body lotion with aloe vera and panthenol that calms " +
                "dry, tight-feeling skin.",
            price = eur("8.20"),
            status = ProductStatus.INACTIVE,
        ),

        // Rijeka Korzo Shop
        Product(
            id = "prod-011",
            storeId = "store-003",
            name = "ThermoSteel Water Bottle 750 ml",
            sku = "TS-BOTTLE-750",
            description = "A double-walled stainless steel bottle that keeps drinks cold for up " +
                "to 24 hours or hot for up to 12 hours.",
            price = eur("19.90"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-012",
            storeId = "store-003",
            name = "Bamboo Kitchen Towel Set",
            sku = "BK-TOWEL-2",
            description = "A set of two absorbent kitchen towels made from a soft bamboo-cotton " +
                "blend. Machine washable.",
            price = eur("9.99"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-013",
            storeId = "store-003",
            name = "Aroma Diffuser Mini",
            sku = "AD-MINI-01",
            description = "A compact ultrasonic diffuser with a warm ambient light and two mist " +
                "settings for small rooms.",
            price = eur("29.99"),
            status = ProductStatus.INACTIVE,
        ),
        Product(
            id = "prod-014",
            storeId = "store-003",
            name = "Reusable Shopping Bag - Olive",
            sku = "RS-BAG-OLIVE",
            description = "A foldable, reusable shopping bag made from recycled fabric. Fits in " +
                "a pocket or glove box.",
            price = eur("1.99"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-015",
            storeId = "store-003",
            name = "Stainless Steel Lunch Box 1.2 L",
            sku = "SS-LUNCH-1200",
            description = "A leak-resistant lunch box with a removable divider and a secure clip " +
                "lid. Ideal for office lunches.",
            price = eur("16.50"),
            status = ProductStatus.OUT_OF_STOCK,
        ),

        // Osijek Riverside Store
        Product(
            id = "prod-016",
            storeId = "store-004",
            name = "Nordic Berry Muesli 500 g",
            sku = "NB-MUESLI-500",
            description = "A crunchy oat and rye muesli with dried berries and seeds. Serve with " +
                "milk, yogurt, or plant-based alternatives.",
            price = eur("5.49"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-017",
            storeId = "store-004",
            name = "Cold Brew Coffee 250 ml",
            sku = "CB-COFFEE-250",
            description = "A smooth, low-acid cold brew coffee with dark chocolate notes. " +
                "Ready to drink, chilled.",
            price = eur("2.99"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-018",
            storeId = "store-004",
            name = "Dark Chocolate 70% 100 g",
            sku = "DC-70-100",
            description = "A rich dark chocolate bar with 70% cocoa and a clean, slightly fruity " +
                "finish.",
            price = eur("2.79"),
            status = ProductStatus.OUT_OF_STOCK,
        ),
        Product(
            id = "prod-019",
            storeId = "store-004",
            name = "Organic Honey 500 g",
            sku = "OH-HONEY-500",
            description = "Raw, unfiltered wildflower honey from certified organic apiaries. " +
                "Delicate floral aroma and a creamy texture.",
            price = eur("12.99"),
            status = ProductStatus.ACTIVE,
        ),
        Product(
            id = "prod-020",
            storeId = "store-004",
            name = "Sea Salt Crackers 150 g",
            sku = "SS-CRACKER-150",
            description = "Thin, crisp oven-baked crackers with a light sea salt finish. A simple " +
                "snack for cheese and dips.",
            price = eur("3.20"),
            status = ProductStatus.INACTIVE,
        ),
    )
}
