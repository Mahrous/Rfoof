package app.rofoof.features.stores.presentation.store_details.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.features.stores.presentation.store_details.component.AttributeCard
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.component.shimer.StoreDetailsShimmer
import app.rofoof.core.functions.openBrowser
import app.rofoof.core.functions.shareText
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppElevation
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.stores.presentation.store_details.component.AboutLinkRow
import app.rofoof.features.stores.presentation.store_details.component.LocationRowItem
import app.rofoof.features.stores.presentation.store_details.component.PaymentBadge
import app.rofoof.features.stores.presentation.store_details.component.TagRow
import app.rofoof.features.stores.presentation.store_details.viewmodel.StoreDetailsEvent
import app.rofoof.features.stores.presentation.store_details.viewmodel.StoreDetailsViewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun StoreDetailsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    storeID: String,
    viewModel: StoreDetailsViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))



    ComposableLifecycle { _, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(StoreDetailsEvent.SetStoreID(storeID))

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
    viewModel: StoreDetailsViewModel
) {

    val context = LocalContext.current
    val storeDetailsState = viewModel.storeDetailsState.value







    Box(modifier = Modifier.fillMaxSize()) {


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()

        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()

            ) {
                when (storeDetailsState) {
                    is DataState.Failure -> {

                        ErrorScreen()

                    }

                    DataState.Loading -> {
                        StoreDetailsShimmer()


                    }

                    is DataState.Success -> {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(AppSize.size250) //280
                                .background(Color(0xFFF3EFE6))
                        )
                        {
                            if (!storeDetailsState.data.cover.isNullOrBlank()) {
                                AsyncImage(
                                    model = ImageRequest.Builder(LocalContext.current)
                                        .data(storeDetailsState.data.cover)
                                        .crossfade(true).build(),
//                                model = store.cover,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }

                            // Top Actions
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(AppMargin.dim16),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {
                                        navController.popBackStack()
                                    },
                                    modifier = Modifier
                                        .size(AppSize.size40)
                                        .clip(RoundedCornerShape(AppCornerShape.corner12))
                                        .background(Color.White)
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back",
                                        tint = Color.Black
                                    )
                                }

                                IconButton(
                                    onClick = {
                                        context.shareText(
                                            storeDetailsState.data.websiteUrl ?: ""
                                        )
                                    },
                                    modifier = Modifier
                                        .size(AppSize.size40)
                                        .clip(RoundedCornerShape(AppCornerShape.corner12))
                                        .background(Color.White)
                                ) {
                                    Icon(
                                        Icons.Default.Share,
                                        contentDescription = "Share",
                                        tint = Color.Black
                                    )
                                }
                            }
                        }


                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = AppMargin.dim16)
                                .offset(y = (-70).dp),
                            shape = RoundedCornerShape(AppCornerShape.corner25),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = AppElevation.elevation4)
                        )
                        {
                            Column(modifier = Modifier.padding(AppMargin.dim20)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(AppSize.size72)
                                            .clip(CircleShape)
                                            .background(Color(0xFFF5F5F5))
                                            .border(
                                                AppMargin.dim1,
                                                Color(0xFFEEEEEE),
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (!storeDetailsState.data.logo.isNullOrBlank()) {
                                            AsyncImage(
                                                model = ImageRequest.Builder(LocalContext.current)
                                                    .data(storeDetailsState.data.logo)
                                                    .crossfade(true).build(),
//                                            model = store.logo,
                                                contentDescription = null,
                                                modifier = Modifier.fillMaxSize(),
                                                contentScale = ContentScale.Crop
                                            )
                                        } else {
                                            Image(
                                                painter = painterResource(id = R.drawable.ic_shop_icon),
                                                contentDescription = null,
                                                modifier = Modifier.size(AppSize.size36)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(AppMargin.dim16))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(
                                                AppMargin.dim8
                                            )
                                        ) {
                                            Text(
                                                text = storeDetailsState.data.name
                                                    ?: "Store Name",
                                                style = MaterialTheme.typography.displaySmall,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.Black
                                            )
                                            if (storeDetailsState.data.isTop == true) {
                                                Surface(
                                                    shape = RoundedCornerShape(
                                                        AppCornerShape.corner16
                                                    ),
                                                    color = Color(0xFFFFF9E6)
                                                ) {
                                                    Row(
                                                        modifier = Modifier.padding(
                                                            horizontal = AppMargin.dim8,
                                                            vertical = AppMargin.dim2
                                                        ),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Icon(
                                                            Icons.Default.Star,
                                                            contentDescription = null,
                                                            modifier = Modifier.size(AppSize.size12),
                                                            tint = Color(0xFFFFC107)
                                                        )
                                                        Spacer(
                                                            modifier = Modifier.width(
                                                                AppMargin.dim4
                                                            )
                                                        )
                                                        Text(
                                                            text = stringResource(R.string.strTopStor),
                                                            style = MaterialTheme.typography.titleSmall,
                                                            fontWeight = FontWeight.SemiBold,
                                                            color = Color(0xFFB28900)
                                                        )
                                                    }
                                                }
                                            }
                                        }

                                        val categoriesText =
                                            storeDetailsState.data.categories?.joinToString(
                                                " • "
                                            ) { it.name }
                                                ?: ""
                                        val locationText =
                                            if (storeDetailsState.data.isOnline == true) stringResource(
                                                R.string.strOnline
                                            ) else stringResource(R.string.strInStore)
                                        val subtitle =
                                            if (categoriesText.isNotBlank()) "$categoriesText • $locationText" else locationText

                                        Text(
                                            text = subtitle,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color.Gray,
                                            modifier = Modifier.padding(vertical = AppMargin.dim2)
                                        )

                                        // Rating & Views Row
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(
                                                AppMargin.dim14
                                            )
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(
                                                    imageVector = Icons.Default.Star,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(AppSize.size14),
                                                    tint = Color(0xFFFFC107)
                                                )
                                                Spacer(modifier = Modifier.width(AppMargin.dim2))
                                                Text(
                                                    text = "${storeDetailsState.data.rating ?: "0.0"} (${storeDetailsState.data.ratingCount ?: 0})",
                                                    style = MaterialTheme.typography.titleLarge,
                                                    fontWeight = FontWeight.Medium,
                                                    color = Color.DarkGray
                                                )
                                            }
                                            storeDetailsState.data.views?.let { views ->
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Icon(
                                                        painter = painterResource(id = R.drawable.ic_view_icon),
                                                        contentDescription = null,
                                                        modifier = Modifier.size(AppSize.size14),
                                                        tint = Color.Gray
                                                    )
                                                    Spacer(
                                                        modifier = Modifier.width(
                                                            AppMargin.dim4
                                                        )
                                                    )
                                                    Text(
                                                        text = "$views ${stringResource(R.string.strViews)}",
                                                        style = MaterialTheme.typography.titleLarge,
                                                        color = Color.Gray
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                // Tags Row (Online, Recommended, Trending, Recently Added)
                                Spacer(modifier = Modifier.height(AppMargin.dim14))
                                TagRow(storeDetailsState.data)

                                storeDetailsState.data.description?.let {
                                    Spacer(modifier = Modifier.height(AppMargin.dim14))
                                    Text(
                                        text = it,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black,
                                        maxLines = 2
                                    )
                                }

                                Spacer(modifier = Modifier.height(AppMargin.dim16))

                                // 2x2 Feature Cards Grid
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(AppMargin.dim14)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(
                                            AppMargin.dim14
                                        )
                                    ) {
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = stringResource(R.string.strLocalDelivery),
                                            value = if (storeDetailsState.data?.isInStore == true) stringResource(
                                                R.string.strYes
                                            ) else stringResource(R.string.strNA),
                                            iconRes = R.drawable.ic_truck_icon
                                        )
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = stringResource(R.string.strInternationalDelivery),
                                            value = stringResource(R.string.strNA),
                                            iconRes = R.drawable.ic_airplane_icon
                                        )
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(
                                            AppMargin.dim14
                                        )
                                    ) {
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = stringResource(R.string.strOpenHours),
                                            value = stringResource(R.string.strNA),
                                            iconRes = R.drawable.ic_timer_icon
                                        )
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = stringResource(R.string.strDeals),
                                            value = if (storeDetailsState.data?.hasDeals == true)
                                                stringResource(R.string.strYes)
                                            else stringResource(R.string.strNo),
                                            iconRes = R.drawable.ic_deal_icon
                                        )
                                    }
                                }

                                if (!storeDetailsState.data?.paymentMethods.isNullOrEmpty()) {
                                    Spacer(modifier = Modifier.height(AppMargin.dim16))
                                    Text(
                                        text = stringResource(R.string.strPaymentMethods),
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                    Spacer(modifier = Modifier.height(AppMargin.dim8))
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(
                                            AppMargin.dim8
                                        )
                                    ) {
                                        PaymentBadge(text = storeDetailsState.data.paymentMethods.firstNotNullOf { it.name }
                                            ?: "")
                                    }
                                }

                                Spacer(modifier = Modifier.height(AppMargin.dim16))
                                // 3. About Store Section
                                Column() {
                                    Text(
                                        text = stringResource(R.string.strAboutStore),
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                    Spacer(modifier = Modifier.height(AppMargin.dim14))
                                    if (!storeDetailsState.data?.websiteUrl.isNullOrBlank()) {
                                        AboutLinkRow(
                                            iconRes = R.drawable.ic_globe_icon,
                                            text = storeDetailsState.data.websiteUrl
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                    }
                                    if (!storeDetailsState.data?.instagramLink.isNullOrBlank()) {
                                        AboutLinkRow(
                                            iconRes = R.drawable.ic_instagram_logo_icon,
                                            text = storeDetailsState.data.instagramLink
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                    }
                                    if (!storeDetailsState.data?.whatsappLink.isNullOrBlank()) {
                                        AboutLinkRow(
                                            iconRes = R.drawable.ic_whatsapp_logo_icon,
                                            text = storeDetailsState.data.whatsappLink
                                        )
                                    }
                                }
                                // store branches section
                                if (!storeDetailsState.data?.branches.isNullOrEmpty()) {
                                    Spacer(modifier = Modifier.height(AppMargin.dim16))
                                    Column {
                                        Text(
                                            text = stringResource(R.string.strBranches),
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.Black
                                        )
                                        Spacer(modifier = Modifier.height(AppMargin.dim14))
                                        storeDetailsState.data.branches.forEachIndexed { index, branch ->
                                            LocationRowItem(
                                                name = branch.address
                                                    ?: "${stringResource(R.string.strBranch)} ${index + 1}",
                                                status = if (branch.isOpen == true) stringResource(R.string.strOpenNow) else stringResource(
                                                    R.string.strClosed
                                                ),
                                                time = branch.openHours ?: "",
                                                primaryColor = colorPrimary
                                            )
                                            if (index < storeDetailsState.data.branches.size - 1) {
                                                Spacer(modifier = Modifier.height(AppMargin.dim14))
                                                HorizontalDivider(color = Color(0xFFF5F5F5))
                                                Spacer(modifier = Modifier.height(AppMargin.dim14))
                                            }
                                        }
                                    }
                                }

                            }
                        }


                    }

                    else -> {}


                }

                Spacer(modifier = Modifier.height(AppMargin.dim36))
            }
        }




        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)


        ) {
            Spacer(modifier = Modifier.height(AppMargin.dim16))
            CustomRectangleButtonWithText(
                padding = AppMargin.dim16,
                onClick = {
                    if (storeDetailsState is DataState.Success) {
                        context.openBrowser(storeDetailsState.data.websiteUrl ?: "")
                    }
                },
                text = stringResource(R.string.strVisitOnlineStore),
                textColor = Color.White,
                backgroundColor = colorPrimary
            )
            Spacer(modifier = Modifier.height(AppMargin.dim16))
        }

    }


}









