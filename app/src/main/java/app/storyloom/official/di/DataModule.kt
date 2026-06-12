package app.storyloom.official.di

import app.storyloom.official.data.repository.CartRepository
import app.storyloom.official.data.repository.STRYLOnboardingRepo
import app.storyloom.official.data.repository.OrderRepository
import app.storyloom.official.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        STRYLOnboardingRepo(
            fttzkOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}