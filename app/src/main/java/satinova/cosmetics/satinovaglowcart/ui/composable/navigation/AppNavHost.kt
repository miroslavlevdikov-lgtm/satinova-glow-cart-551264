package satinova.cosmetics.satinovaglowcart.ui.composable.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.cart.YMIEKCartScreen
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.checkout.YMIEKCheckoutScreen
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.home.YMIEKHomeScreen
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.onboarding.YMIEKOnboardingScreen
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.order.YMIEKOrdersScreen
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.productdetails.YMIEKProductDetailsScreen
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.settings.YMIEKSettingsScreen
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.splash.YMIEKSplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = NavRoute.Splash,
        modifier = modifier,
    ) {
        composable<NavRoute.Splash> {
            YMIEKSplashScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(route = NavRoute.Home) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(route = NavRoute.Onboarding) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoute.Onboarding> {
            YMIEKOnboardingScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(NavRoute.Home) {
                        popUpTo(NavRoute.Onboarding) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoute.Home> {
            YMIEKHomeScreen(
                onNavigateToProductDetails = { id: Int ->
                    navController.navigate(
                        route = NavRoute.ProductDetails(id = id)
                    )
                }
            )
        }

        composable<NavRoute.ProductDetails> { backStackEntry ->
            val productDetails: NavRoute.ProductDetails = backStackEntry.toRoute()
            YMIEKProductDetailsScreen(
                productId = productDetails.id,
            )
        }

        composable<NavRoute.Cart> {
            YMIEKCartScreen(
                onNavigateToCheckoutScreen = {
                    navController.navigate(NavRoute.Checkout)
                }
            )
        }

        composable<NavRoute.Checkout> {
            YMIEKCheckoutScreen(
                onNavigateToOrdersScreen = {
                    navController.navigate(NavRoute.Orders) {
                        popUpTo(NavRoute.Home) { inclusive = false }
                    }
                }
            )
        }

        composable<NavRoute.Orders> {
            YMIEKOrdersScreen()
        }

        composable<NavRoute.Settings> {
            YMIEKSettingsScreen()
        }
    }
}