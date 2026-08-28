package satinova.cosmetics.satinovaglowcart.di

import satinova.cosmetics.satinovaglowcart.data.repository.CartRepository
import satinova.cosmetics.satinovaglowcart.data.repository.OnboardingRepository
import satinova.cosmetics.satinovaglowcart.data.repository.OrderRepository
import satinova.cosmetics.satinovaglowcart.data.repository.ProductRepository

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
}