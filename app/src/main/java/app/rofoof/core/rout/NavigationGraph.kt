package app.rofoof.core.rout


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import app.rofoof.features.auth.presentation.complete_info.view.CompleteInfoScreen
import app.rofoof.features.auth.presentation.on_boarding.view.OnBoardingScreen
import app.rofoof.features.auth.presentation.splash.view.SplashScreen
import app.rofoof.features.auth.presentation.verification.view.VerificationScreen
import app.rofoof.features.stores.presentation.stores.view.StoresScreen
import app.rofoof.features.home.presentation.view.HomeScreen
import app.rofoof.features.main.MainViewModel
import app.rofoof.features.profile.presentation.personal_info.view.PersonalInfoScreen
import app.rofoof.features.profile.presentation.profile.view.ProfileScreen
import app.rofoof.features.search.presentation.view.SearchScreen
import app.rofoof.features.stores.presentation.registered_shops.view.RegisteredShopsScreen

import kotlinx.coroutines.CoroutineScope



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
        startDestination =AppScreen.SplashScreen.route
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
  composable(route = AppScreen.RegisteredShopScreen.route) {
            RegisteredShopsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }





        composable(route = AppScreen.HomeScreen.route) {
            HomeScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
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


        composable(route = AppScreen.SearchScreen.route) {
       SearchScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }





        composable(route = AppScreen.StoresScreen.route) {
            StoresScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }














    }




}