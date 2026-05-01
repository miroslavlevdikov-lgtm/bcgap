package app.bcgap.store.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import app.bcgap.store.data.dao.CartItemDao
import app.bcgap.store.data.dao.OrderDao
import app.bcgap.store.data.database.converter.Converters
import app.bcgap.store.data.entity.CartItemEntity
import app.bcgap.store.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class BCGapDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}