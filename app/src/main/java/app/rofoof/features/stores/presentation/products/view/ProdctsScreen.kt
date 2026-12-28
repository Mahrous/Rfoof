package app.rofoof.features.stores.presentation.products.view

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.R
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope


@Composable
fun ProductsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    shopId: String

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
        shopId = shopId

    )
}


@Composable
private fun Content(
    navController: NavController,
//    viewModel: RegisteredShopsViewModel,
    shopId: String
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = AppMargin.dim16)
    ) {
        CustomRectangleButtonWithText(
            onClick = {
                navController.navigate(AppScreen.AddAndUpdateProductScreen.route + "/0/$shopId")
            },
            padding = AppMargin.dim16,
            backgroundColor = colorPrimary,
            textColor = colorWhite,
            text = stringResource(id = R.string.strAddProduct),
            modifier = Modifier.fillMaxWidth(),
            withIcon = true,
            icon = {
                Box(
                    modifier = Modifier
                        .size(AppSize.size22)
                        .border(AppSize.size1, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(AppSize.size16)
                    )
                }
            },
        )
    }


}