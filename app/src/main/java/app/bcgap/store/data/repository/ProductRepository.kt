package app.bcgap.store.data.repository

import app.bcgap.store.R
import app.bcgap.store.data.model.Product
import app.bcgap.store.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val commonSizes = listOf("38", "39", "40", "41", "42", "43", "44", "45")

    val products = listOf(
        Product(
            id = 1,
            title = "Urban Runner",
            description = "Lightweight sneakers designed for everyday city walking. The breathable mesh upper keeps your feet cool during long wear. The cushioned sole provides comfort even on hard surfaces.",
            category = ProductCategory.SNEAKERS,
            price = 89.99,
            imageRes = R.drawable.product_1,
            sizes = commonSizes
        ),
        Product(
            id = 2,
            title = "Street Flex",
            description = "Modern sneakers with flexible sole construction for natural movement. The reinforced heel adds stability during active use. Suitable for both casual wear and light workouts.",
            category = ProductCategory.SNEAKERS,
            price = 104.50,
            imageRes = R.drawable.product_2,
            sizes = commonSizes
        ),
        Product(
            id = 3,
            title = "CloudStep",
            description = "Soft cushioning technology makes every step feel light. The upper material adapts to foot shape over time. Ideal for long daily walks and commuting.",
            category = ProductCategory.SNEAKERS,
            price = 120.00,
            imageRes = R.drawable.product_3,
            sizes = commonSizes
        ),
        Product(
            id = 4,
            title = "Retro Pulse",
            description = "Retro-inspired sneakers with a modern comfort upgrade. Durable outsole ensures good grip on different surfaces. Stylish enough for casual outfits and streetwear looks.",
            category = ProductCategory.SNEAKERS,
            price = 95.75,
            imageRes = R.drawable.product_4,
            sizes = commonSizes
        ),

        // Boots (4)
        Product(
            id = 5,
            title = "Classic Leather Boots",
            description = "Premium leather boots built for durability and style. The reinforced stitching increases longevity even in harsh weather. Comfortable lining keeps feet warm during cold seasons.",
            category = ProductCategory.BOOTS,
            price = 149.99,
            imageRes = R.drawable.product_5,
            sizes = listOf("40", "41", "42", "43", "44", "45")
        ),
        Product(
            id = 6,
            title = "Urban Combat",
            description = "Rugged boots designed for city and outdoor environments. Thick sole provides excellent traction on uneven surfaces. The ankle support reduces strain during long walks.",
            category = ProductCategory.BOOTS,
            price = 132.00,
            imageRes = R.drawable.product_6,
            sizes = listOf("40", "41", "42", "43", "44", "45")
        ),
        Product(
            id = 7,
            title = "Winter Shield",
            description = "Insulated boots built for cold and wet weather conditions. Water-resistant coating protects from rain and snow. Soft inner lining ensures warmth throughout the day.",
            category = ProductCategory.BOOTS,
            price = 158.40,
            imageRes = R.drawable.product_7,
            sizes = listOf("40", "41", "42", "43", "44", "45")
        ),
        Product(
            id = 8,
            title = "Desert Trek",
            description = "Lightweight boots inspired by hiking footwear design. Breathable materials reduce overheating during activity. Durable outsole ensures stability on rough terrain.",
            category = ProductCategory.BOOTS,
            price = 138.90,
            imageRes = R.drawable.product_8,
            sizes = listOf("40", "41", "42", "43", "44", "45")
        ),

        // Sandals (4)
        Product(
            id = 9,
            title = "Beach Breeze",
            description = "Comfortable sandals perfect for summer days. Lightweight construction makes them easy to wear all day. The sole provides good grip on wet surfaces like pools or beaches.",
            category = ProductCategory.SANDALS,
            price = 35.99,
            imageRes = R.drawable.product_9,
            sizes = listOf("36", "37", "38", "39", "40", "41")
        ),
        Product(
            id = 10,
            title = "Urban Slide",
            description = "Minimalist slide sandals for casual everyday use. Soft strap material prevents skin irritation. The ergonomic sole supports natural foot positioning.",
            category = ProductCategory.SANDALS,
            price = 42.50,
            imageRes = R.drawable.product_10,
            sizes = listOf("36", "37", "38", "39", "40", "41")
        ),
        Product(
            id = 11,
            title = "Active Sandal",
            description = "Sport sandals designed for movement and outdoor activities. Adjustable straps ensure a secure fit. Shock-absorbing sole improves comfort during walking.",
            category = ProductCategory.SANDALS,
            price = 55.00,
            imageRes = R.drawable.product_11,
            sizes = listOf("36", "37", "38", "39", "40", "41")
        ),
        Product(
            id = 12,
            title = "Summer Comfort",
            description = "Everyday sandals with soft cushioning and flexible sole. Breathable design keeps feet cool in hot weather. Suitable for both indoor and outdoor use.",
            category = ProductCategory.SANDALS,
            price = 39.95,
            imageRes = R.drawable.product_12,
            sizes = listOf("36", "37", "38", "39", "40", "41")
        ),

        // Loafers (4)
        Product(
            id = 13,
            title = "Executive Loafers",
            description = "Elegant loafers designed for formal and business wear. High-quality leather gives a premium appearance. The padded insole provides comfort during long office hours.",
            category = ProductCategory.LOAFERS,
            price = 110.00,
            imageRes = R.drawable.product_13,
            sizes = listOf("39", "40", "41", "42", "43", "44")
        ),
        Product(
            id = 14,
            title = "Classic Slip-On",
            description = "Timeless loafers with easy slip-on design. Soft inner lining ensures all-day comfort. Suitable for both casual and semi-formal outfits.",
            category = ProductCategory.LOAFERS,
            price = 98.75,
            imageRes = R.drawable.product_14,
            sizes = listOf("39", "40", "41", "42", "43", "44")
        ),
        Product(
            id = 15,
            title = "Modern Comfort Loafer",
            description = "Updated loafer design with ergonomic sole structure. Lightweight build reduces fatigue during walking. Perfect balance of style and comfort.",
            category = ProductCategory.LOAFERS,
            price = 105.30,
            imageRes = R.drawable.product_15,
            sizes = listOf("39", "40", "41", "42", "43", "44")
        ),
        Product(
            id = 16,
            title = "Suede Relax Loafers",
            description = "Soft suede loafers with relaxed casual style. Flexible outsole improves walking comfort. Ideal for everyday wear in mild weather conditions.",
            category = ProductCategory.LOAFERS,
            price = 92.20,
            imageRes = R.drawable.product_16,
            sizes = listOf("39", "40", "41", "42", "43", "44")
        )
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}