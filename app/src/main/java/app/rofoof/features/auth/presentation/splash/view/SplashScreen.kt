package app.rofoof.features.auth.presentation.splash.view

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background

import androidx.compose.foundation.layout.*

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.R
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel

import kotlinx.coroutines.CoroutineScope


@Composable
fun SplashScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope
) {
    val context = LocalContext.current

    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))

    BackHandler(true) {
        (context as Activity).finish()
    }

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }


            else -> {}

        }
    }



    Content(
        navController = navController,
//        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )
}






@Composable
private fun Content(
    navController: NavController,
//    viewModel: SignInViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {

    val context = LocalContext.current

        val scale = remember { Animatable(0f) }
        val alpha = remember { Animatable(0f) }

        LaunchedEffect(true) {
            scale.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 100)
            )
            alpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 2000)
            )

            if (AppPreferences.getCurrentUser() != null) {
                navController.navigate(AppScreen.HomeScreen.route) {
                    popUpTo(AppScreen.SplashScreen.route) {
                        inclusive = true
                    }
                }
            } else {
                navController.navigate(AppScreen.OnBoardingScreen.route) {
                    popUpTo(AppScreen.SplashScreen.route) {
                        inclusive = true
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(colorPrimary),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_splash_logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(200.dp)
                    .scale(scale.value)
                    .alpha(alpha.value)
            )
        }
    }





