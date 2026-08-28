package satinova.cosmetics.satinovaglowcart.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import satinova.cosmetics.satinovaglowcart.data.database.dao.CartItemDao
import satinova.cosmetics.satinovaglowcart.data.database.dao.OrderDao
import satinova.cosmetics.satinovaglowcart.data.database.converter.Converters
import satinova.cosmetics.satinovaglowcart.data.entity.CartItemEntity
import satinova.cosmetics.satinovaglowcart.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class YMIEKAppDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}