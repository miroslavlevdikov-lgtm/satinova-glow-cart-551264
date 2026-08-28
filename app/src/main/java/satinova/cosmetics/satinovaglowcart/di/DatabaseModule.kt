package satinova.cosmetics.satinovaglowcart.di

import androidx.room.Room
import satinova.cosmetics.satinovaglowcart.data.database.YMIEKAppDatabase
import org.koin.dsl.module

private const val DB_NAME = "ymiek_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = YMIEKAppDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<YMIEKAppDatabase>().cartItemDao() }

    single { get<YMIEKAppDatabase>().orderDao() }
}