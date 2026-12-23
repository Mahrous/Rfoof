package app.rofoof.features.stores.presentation.registered_shops.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.component.buttons.CustomRectangleButtonWithIcon
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.search.presentation.viewmodel.RxUploadViewModel
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.presentation.registered_shops.component.EmptyShopsView
import app.rofoof.features.stores.presentation.registered_shops.component.RegisteredShopItem
import app.rofoof.features.stores.presentation.registered_shops.viewmodel.RegisteredShopsEvent
import app.rofoof.features.stores.presentation.registered_shops.viewmodel.RegisteredShopsViewModel
import coil.compose.AsyncImage

@Composable
fun RegisteredShopsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: RegisteredShopsViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))


    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(RegisteredShopsEvent.GetRegisteredStores)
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
    viewModel: RegisteredShopsViewModel

) {
    val registeredStoresState = viewModel.registeredStoresState.value
    Scaffold(
        Modifier.safeDrawingPadding(),
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
                    .statusBarsPadding()
            ) {
                MainAppBar(
                    title = stringResource(id = R.string.strRegisteredShop),
                    onBackClick = { navController.popBackStack() }
                )
            }
        },
        bottomBar = {
        Column(modifier = Modifier.fillMaxWidth().padding(bottom = AppMargin.dim16)) {
            CustomRectangleButtonWithText(
                onClick = {
                    navController.navigate(AppScreen.AddShopScreen.route)
                },
                padding = AppMargin.dim16,
                backgroundColor = colorPrimary,
                textColor = colorWhite,
                text = stringResource(id = R.string.strRegisterNewShop),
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
        },
        containerColor = backgroundColor,

        ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = AppMargin.dim16)
                .background(backgroundColor)
                .padding(paddingValues)

        ) {
            Spacer(modifier = Modifier.height(AppMargin.dim24))

            // Banner Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(AppCornerShape.corner16),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(AppSize.size1, Color(0xFFEEEEEE))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(AppMargin.dim24),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_logo_icon),
                        contentDescription = "Rfoof Logo",
                        modifier = Modifier.height(AppSize.size40),
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.height(AppMargin.dim16))
                    Text(
                        text = stringResource(id = R.string.strRfoofBannerText),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleLarge,
                        color = colorPrimary,
//                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(AppMargin.dim32))

            Text(
                text = stringResource(id = R.string.strMyShops),
                style = MaterialTheme.typography.displaySmall,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(AppMargin.dim16))

            if (registeredStoresState is DataState.Loading) {
//Shimmer ToDO
            } else if (registeredStoresState is DataState.Success) {
                if (registeredStoresState.data.isEmpty()) {
                    EmptyShopsView()
                } else {
                    ShopsListView(
                        registeredStoresState.data,
                        onShopClick = {

                        }
                    )
                }
            } else if (registeredStoresState is DataState.Failure) {
                ErrorScreen(
                    modifier = Modifier.size(AppSize.size80), //Image Modifier
                    descResource = registeredStoresState.message
                        ?: stringResource(id = R.string.strThereIsNoInternetConnection),
                )

            }
        }
    }
}


@Composable
fun ShopsListView(
    shops: List<Store>, onShopClick: (Store) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(AppMargin.dim12)
    ) {
        items(shops, key = { it.id }) { shop ->
            RegisteredShopItem(
                shop = shop,
                onShopClick = onShopClick
            )
        }
    }
}

