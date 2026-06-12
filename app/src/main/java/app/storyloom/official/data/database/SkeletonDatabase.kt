package app.storyloom.official.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import app.storyloom.official.data.dao.CartItemDao
import app.storyloom.official.data.dao.OrderDao
import app.storyloom.official.data.database.converter.Converters
import app.storyloom.official.data.entity.CartItemEntity
import app.storyloom.official.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class STRYLDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}