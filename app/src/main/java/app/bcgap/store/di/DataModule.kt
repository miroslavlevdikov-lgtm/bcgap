package app.bcgap.store.di

import app.bcgap.store.data.repository.CartRepository
import app.bcgap.store.data.repository.OnboardingRepository
import app.bcgap.store.data.repository.OrderRepository
import app.bcgap.store.data.repository.ProductRepository
import app.bcgap.store.data.repository.ArticleRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        OnboardingRepository(
            onboardingDataStoreManager = get(),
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

    single { ArticleRepository() }
}