package satinova.cosmetics.satinovaglowcart.di

import satinova.cosmetics.satinovaglowcart.ui.viewmodel.AppViewModel
import satinova.cosmetics.satinovaglowcart.ui.viewmodel.CartViewModel
import satinova.cosmetics.satinovaglowcart.ui.viewmodel.CheckoutViewModel
import satinova.cosmetics.satinovaglowcart.ui.viewmodel.OnboardingViewModel
import satinova.cosmetics.satinovaglowcart.ui.viewmodel.OrderViewModel
import satinova.cosmetics.satinovaglowcart.ui.viewmodel.ProductDetailsViewModel
import satinova.cosmetics.satinovaglowcart.ui.viewmodel.ProductViewModel
import satinova.cosmetics.satinovaglowcart.ui.viewmodel.SplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        SplashViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        OnboardingViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}