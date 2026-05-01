package app.bcgap.store.di

import androidx.room.Room
import app.bcgap.store.data.database.BCGapDatabase
import org.koin.dsl.module

private const val DB_NAME = "bcgap_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = BCGapDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<BCGapDatabase>().cartItemDao() }

    single { get<BCGapDatabase>().orderDao() }
}