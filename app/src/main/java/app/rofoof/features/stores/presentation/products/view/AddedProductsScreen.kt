package app.rofoof.features.stores.presentation.products.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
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
import app.rofoof.core.common.DataState
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.component.shimer.ProductListShimmer
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import app.rofoof.features.stores.presentation.products.component.ProductItemCard
import app.rofoof.features.stores.presentation.products.viewmodel.AddedProductsEvent
import app.rofoof.features.stores.presentation.products.viewmodel.AddedProductsViewModel
import kotlinx.coroutines.CoroutineScope


@Composable
fun AddedProductsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    shopId: String,
    viewModel: AddedProductsViewModel = hiltViewModel(),

    ) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))


    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(AddedProductsEvent.SetShopId(shopId))
            }

            else -> {}
        }
    }


    Content(
        navController = navController,
        viewModel = viewModel,
        shopId = shopId

    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: AddedProductsViewModel,
    shopId: String
) {

    val getProductsState = viewModel.registeredStoresState.value

    Box(modifier = Modifier.fillMaxWidth()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()


        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
            ) {
                Spacer(modifier = Modifier.height(AppMargin.dim16))

                MainAppBar(
                    horizontalPadding = AppMargin.dim0,
                    title = stringResource(id = R.string.strAddedProducts),
                    onBackClick = { navController.popBackStack() }
                )
                Spacer(modifier = Modifier.size(AppSize.size24))

                when (getProductsState) {
                    is DataState.Failure -> {
                        ErrorScreen()
                    }

                    is DataState.Loading -> {
                        ProductListShimmer()

                    }

                    is DataState.Success -> {
                        if (getProductsState.data.isEmpty()) {

                        } else {


                            getProductsState.data.forEach {

                                ProductItemCard(it, onClick = {
                                    navController.navigate(AppScreen.AddAndUpdateProductScreen.route + "/${it.id}/${shopId}")
                                })
                                Spacer(modifier = Modifier.size(AppSize.size16))

                            }

                        }
                    }

                    else -> Unit
                }

                Spacer(modifier = Modifier.size(AppSize.size50))

            }


        }



        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = AppMargin.dim16)
        )
        {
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


}