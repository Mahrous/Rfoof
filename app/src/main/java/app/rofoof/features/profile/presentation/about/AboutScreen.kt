package app.rofoof.features.profile.presentation.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.noColorBackGround

@Composable
fun AboutScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))


    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }

            else -> {}

        }
    }


    Content(
        navController = navController,
        paddingValues = paddingValues
    )
}


@Composable
private fun Content(
    navController: NavController,
    paddingValues: PaddingValues,

    ) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(noColorBackGround)
            .padding(bottom = paddingValues.calculateBottomPadding())
            .padding(horizontal = AppMargin.dim16),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {



    }

}
