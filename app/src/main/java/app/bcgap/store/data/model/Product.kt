package app.bcgap.store.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import app.bcgap.store.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    SNEAKERS(R.string.product_category_sneakers_title),
    BOOTS(R.string.product_category_boots_title),
    SANDALS(R.string.product_category_sandals_title),
    LOAFERS(R.string.product_category_loafers_title)
}

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: ProductCategory,
    val price: Double,
    @field:DrawableRes val imageRes: Int,
    val sizes: List<String>,
)