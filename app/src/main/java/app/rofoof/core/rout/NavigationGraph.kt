package app.rofoof.core.rout


import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import app.rofoof.features.auth.presentation.complete_info.view.CompleteInfoScreen
import app.rofoof.features.auth.presentation.on_boarding.view.OnBoardingScreen
import app.rofoof.features.auth.presentation.splash.view.SplashScreen
import app.rofoof.features.auth.presentation.verification.view.VerificationScreen
import app.rofoof.features.categories.presentation.category.view.CategoryScreen
import app.rofoof.features.categories.presentation.stores_by_category.view.StoresByCategoryScreen
import app.rofoof.features.stores.presentation.stores.view.StoresScreen
import app.rofoof.features.home.presentation.view.HomeScreen
import app.rofoof.features.main.MainViewModel
import app.rofoof.features.notification.presentation.view.NotificationScreen
import app.rofoof.features.profile.presentation.about.view.AboutScreen
import app.rofoof.features.profile.presentation.personal_info.view.PersonalInfoScreen
import app.rofoof.features.profile.presentation.profile.view.ProfileScreen
import app.rofoof.features.profile.presentation.recently_viewed.view.RecentlyViewedScreen
import app.rofoof.features.profile.presentation.support.view.SupportScreen
import app.rofoof.features.profile.presentation.terms.view.TermsScreen
import app.rofoof.features.search.presentation.view.SearchScreen
import app.rofoof.features.stores.presentation.products.view.AddedProductsScreen
import app.rofoof.features.stores.presentation.products_add.view.AddAndUpdateProductScreen
import app.rofoof.features.stores.presentation.shop_add_update.view.AddAndUpdateShopScreen
import app.rofoof.features.stores.presentation.shops_registered.view.RegisteredShopsScreen
import app.rofoof.features.stores.presentation.shop_details.view.ShopDetailsScreen
import app.rofoof.features.stores.presentation.store_details.view.StoreDetailsScreen

import kotlinx.coroutines.CoroutineScope


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavigationGraph(
    navHostController: NavHostController,
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    coroutineScope: CoroutineScope,
    snackbarHostState: SnackbarHostState
) {
    NavHost(
        navController = navHostController,
        startDestination = AppScreen.SplashScreen.route
    ) {


        //Auth
        composable(route = AppScreen.SplashScreen.route) {
            SplashScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }
        composable(route = AppScreen.OnBoardingScreen.route) {
            OnBoardingScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }
        composable(route = AppScreen.CompleteInfoScreen.route) {
            CompleteInfoScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }
        composable(route = AppScreen.VerificationScreen.route) {
            VerificationScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }


        //Profile
        composable(route = AppScreen.ProfileScreen.route) {
            ProfileScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }
        composable(route = AppScreen.PersonalInfoScreen.route) {
            PersonalInfoScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }

        composable(route = AppScreen.AboutScreen.route) {
            AboutScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }
        composable(route = AppScreen.TermsScreen.route) {
            TermsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,

                )
        }
        composable(route = AppScreen.SupportScreen.route) {
            SupportScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }
        composable(route = AppScreen.NotificationsScreen.route) {
            NotificationScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }
        composable(route = AppScreen.RecentViewedScreen.route) {
            RecentlyViewedScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }


        //Stores
        composable(route = AppScreen.StoresScreen.route) {
            StoresScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }

        composable(
            route = AppScreen.StoreDetailsScreen.route + "/{id}",
            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.StringType
                })
        ) {

            Log.e("TAG", "NavigationGraph:${it.arguments?.getString("id") ?: "0"}")
            StoreDetailsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope,
                storeID = it.arguments?.getString("id") ?: "0"
            )
        }

        composable(
            route = AppScreen.ShopDetailsScreen.route + "/{id}",
            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.StringType
                })
        ) {

            ShopDetailsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope,
                shopId = it.arguments?.getString("id") ?: "0"
            )
        }




        composable(route = AppScreen.RegisteredShopScreen.route) {
            RegisteredShopsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }



        composable(route = AppScreen.AddAndUpdateShopScreen.route + "/{id}",
            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.StringType
                })
        ) {
            AddAndUpdateShopScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope,
                shopID = it.arguments?.getString("id") ?: "0"
            )
        }





        //Search
        composable(route = AppScreen.SearchScreen.route) {
            SearchScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }


        //Home
        composable(route = AppScreen.HomeScreen.route) {
            HomeScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }

        //Cat
        composable(route = AppScreen.CategoriesScreen.route) {
            CategoryScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }

        composable(
            route = AppScreen.StoresByCategoryScreen.route + "/{id}",
            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.StringType
                })
        ) {

            Log.e("TAG", "NavigationGraph:${it.arguments?.getString("id") ?: "0"}")
            StoresByCategoryScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope,
                categoryID = it.arguments?.getString("id") ?: "0"
            )
        }

        composable(
            route = AppScreen.AddAndUpdateProductScreen.route
                    + "/{id}" + "/{shopId}"
            ,
            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.StringType
                },
                navArgument(name = "shopId") {
                    type = NavType.StringType
                })
        ) {

            AddAndUpdateProductScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope,
                productId = it.arguments?.getString("id") ?: "0",
                shopId = it.arguments?.getString("shopId") ?: "0"
            )
        }

        composable(
            route = AppScreen.AddedProductsScreen.route + "/{shopId}"
            ,
            arguments = listOf(
                navArgument(name = "shopId") {
                    type = NavType.StringType
                })
        ) {

           AddedProductsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope,
               shopId = it.arguments?.getString("shopId") ?: "0"
            )
        }



    }


}