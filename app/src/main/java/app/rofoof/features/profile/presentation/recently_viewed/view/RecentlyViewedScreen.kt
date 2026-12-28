package app.rofoof.features.profile.presentation.recently_viewed.view

import android.app.Activity
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.component.shimer.StoreListShimmer
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.features.profile.presentation.recently_viewed.viewmodel.RecentlyViewedViewModel
import app.rofoof.features.stores.presentation.stores.component.StoreListItem

@Composable
fun RecentlyViewedScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: RecentlyViewedViewModel = hiltViewModel()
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
        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: RecentlyViewedViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(backgroundColor)

    ) {
        val getStoresState = viewModel.getRecentlyViewedState.value

        Spacer(modifier = Modifier.height(AppMargin.dim24))
        MainAppBar(
            title = stringResource(id = R.string.strRecentViewed),
            onBackClick = { navController.popBackStack() },
            horizontalPadding = AppMargin.dim16
        )
        Spacer(modifier = Modifier.height(AppMargin.dim16))

        when (getStoresState) {
            is DataState.Success -> {
                // Stores List
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp),

                    ) {
                    Log.e("TAG", "Content: ${getStoresState.data}")
                    itemsIndexed(getStoresState.data.results) { index, store ->
                        StoreListItem(
                            store = store.store,
                            isLastItem = index == getStoresState.data.results.size - 1,
                            onClick = {

                            }
                        )
                    }
                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            is DataState.Failure -> {
                ErrorScreen()
            }
            is DataState.Loading -> {
                StoreListShimmer()
            }
            else -> Unit
        }

    }

}


