package app.bcgap.store.data.entity

import androidx.room.Entity

@Entity(tableName = "cart_items", primaryKeys = ["productId", "size"])
data class CartItemEntity(
    val productId: Int,
    val size: String,
    val quantity: Int,
)