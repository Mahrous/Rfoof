package app.rofoof.features.stores.presentation.shop_details.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.stores.presentation.shop_details.viewmodel.ShopDetailsEvent
import app.rofoof.features.stores.presentation.shop_details.viewmodel.ShopDetailsViewModel
import app.rofoof.features.stores.presentation.shop_details.component.ShopDetailsMenu
import app.rofoof.features.stores.presentation.shop_details.component.ShopProfileCard
import app.rofoof.features.stores.presentation.shop_details.component.ShopStatisticsCard

@Composable
fun ShopDetailsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    shopId: String,
    viewModel: ShopDetailsViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))


    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(ShopDetailsEvent.SetShopID(shopId = shopId))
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
    viewModel: ShopDetailsViewModel

) {
    val storeDetailsState = viewModel.shopDetailsState.value

    Column(
        modifier = Modifier
            .fillMaxSize()

            .background(backgroundColor)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()


    ) {

        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)) {
            Spacer(modifier = Modifier.height(AppMargin.dim16))
            MainAppBar(viewModel.formState.shopName, onBackClick = { navController.popBackStack() } ,
                withTrailingView = true,
                trailingView = {
                    IconButton(
                        onClick = { navController.navigate(AppScreen.AddAndUpdateShopScreen.route + "/${viewModel.formState.shopId}") },
                        modifier = Modifier
                            .background(
                                color = colorWhite,
                                shape = RoundedCornerShape(AppCornerShape.corner12)
                            )
                            .size(44.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_edit_icon),
                            tint = colorBlack,
                            contentDescription = "Back",
                            modifier = Modifier.size(AppSize.size20),
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(AppMargin.dim24))
            when ( storeDetailsState) {

                is DataState.Success -> {

                    val store = storeDetailsState.data

                    ShopProfileCard(store = store , onShareClick = {})

                    Spacer(modifier = Modifier.height(AppMargin.dim16))

                    ShopStatisticsCard(
                        visitors = store.views ?: 0 ,
                        conversionRate = store.rating ?: "0.0"
                    )

                    Spacer(modifier = Modifier.height(AppMargin.dim16))

                    ShopDetailsMenu(
                        onAddedProductClick = {
                            navController.navigate(AppScreen.AddedProductsScreen.route)
                        },
                        onEditClick = {
                            navController.navigate(AppScreen.AddAndUpdateShopScreen.route + "/${store.id}")
                        },
                        onPromotionClick = {
                            navController.navigate(AppScreen.PromotionScreen.route)
                        },
                        onBranchesClick = {
                            navController.navigate(AppScreen.BranchesScreen.route)
                        }
                    )

                    Spacer(modifier = Modifier.height(AppMargin.dim24))
                }

                is DataState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = colorPrimary)
                    }
                }

                else -> Unit
            }
        }
    }

        }







