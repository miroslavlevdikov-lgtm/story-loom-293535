package app.storyloom.official.di

import app.storyloom.official.ui.viewmodel.AppViewModel
import app.storyloom.official.ui.viewmodel.CartViewModel
import app.storyloom.official.ui.viewmodel.CheckoutViewModel
import app.storyloom.official.ui.viewmodel.STRYLOnboardingVM
import app.storyloom.official.ui.viewmodel.OrderViewModel
import app.storyloom.official.ui.viewmodel.ProductDetailsViewModel
import app.storyloom.official.ui.viewmodel.ProductViewModel
import app.storyloom.official.ui.viewmodel.STRYLSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        STRYLSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        STRYLOnboardingVM(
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