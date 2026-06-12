package app.storyloom.official.di

import androidx.room.Room
import app.storyloom.official.data.database.STRYLDatabase
import org.koin.dsl.module

private const val DB_NAME = "fttzk_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = STRYLDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<STRYLDatabase>().cartItemDao() }

    single { get<STRYLDatabase>().orderDao() }
}