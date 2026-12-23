package app.rofoof.features.stores.presentation.stores.view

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
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.features.stores.presentation.stores.viewmodel.CategoriesViewModel

@Composable
fun StoresScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: CategoriesViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(1))



    ComposableLifecycle { _, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }


            else -> {}

        }
    }


    Content(
        navController = navController,
        viewModel = viewModel,

    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: CategoriesViewModel
) {



}


