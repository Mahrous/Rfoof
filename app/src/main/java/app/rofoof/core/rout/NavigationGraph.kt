package app.rofoof.core.rout


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import app.rofoof.core.app.AppPreferences
import app.rofoof.features.auth.presentation.signin.view.SignInScreen
import app.rofoof.features.categories.presentation.view.CategoriesScreen
import app.rofoof.features.home.presentation.view.HomeScreen
import app.rofoof.features.main.MainViewModel
import app.rofoof.features.profile.presentation.view.ProfileScreen
import app.rofoof.features.rx_upload.presentation.view.RxUploadScreen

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
        startDestination = if (AppPreferences.getRememberMe() == true) AppScreen.HomeScreen.route else AppScreen.HomeScreen.route
    ) {


        composable(route = AppScreen.HomeScreen.route) {
            HomeScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }

        composable(route = AppScreen.SignInScreen.route) {
            SignInScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }


   composable(route = AppScreen.RxUploadScreen.route) {
            RxUploadScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }


   composable(route = AppScreen.ProfileScreen.route) {
            ProfileScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }


   composable(route = AppScreen.CategoriesScreen.route) {
            CategoriesScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                snackbarHostState = snackbarHostState,
                coroutineScope = coroutineScope
            )
        }




    }




}