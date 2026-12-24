package app.rofoof.features.stores.presentation.store_details.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.features.stores.presentation.store_details.component.AttributeCard
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.functions.shareText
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

    val primaryPurple = Color(0xFF5C00BF)
    val backgroundColor = Color(0xFFF8F7FF)

    Scaffold(
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                tonalElevation = 8.dp
            ) {
                Button(
                    onClick = {
                        if (storeDetailsState is DataState.Success) {
                            context.shareText(storeDetailsState.data.websiteUrl ?: "")
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = 8.dp,
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 36.dp
                        )
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = primaryPurple)
                ) {
                    Text(
                        text = "Visit Online Store",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }, containerColor = backgroundColor
    ) { paddingValues ->

        when (storeDetailsState) {
            is DataState.Failure -> {

                ErrorScreen()

            }

            DataState.Loading -> {


                Box(
                    modifier = Modifier
                        .background(app.rofoof.core.theme.backgroundColor),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()


                }
            }

            is DataState.Success -> {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
                {
                    // 1. Hero Image Section
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(280.dp)
                                .background(Color(0xFFF3EFE6)) // Cream background matching mockup
                        ) {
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
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {
                                        navController.popBackStack()
                                    },
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(RoundedCornerShape(12.dp))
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
                                        context.shareText(storeDetailsState.data.websiteUrl ?: "")
                                    },
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(RoundedCornerShape(12.dp))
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
                    }

                    // 2. Store Info Card
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .offset(y = (-70).dp),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(72.dp)
                                            .clip(CircleShape)
                                            .background(Color(0xFFF5F5F5))
                                            .border(1.dp, Color(0xFFEEEEEE), CircleShape),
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
                                                painter = painterResource(id = app.rofoof.R.drawable.ic_shop_icon),
                                                contentDescription = null,
                                                modifier = Modifier.size(36.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = storeDetailsState.data.name ?: "Store Name",
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.Black
                                            )
                                            if (storeDetailsState.data.isTop == true) {
                                                Surface(
                                                    shape = RoundedCornerShape(16.dp),
                                                    color = Color(0xFFFFF9E6)
                                                ) {
                                                    Row(
                                                        modifier = Modifier.padding(
                                                            horizontal = 8.dp, vertical = 2.dp
                                                        ),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Icon(
                                                            Icons.Default.Star,
                                                            contentDescription = null,
                                                            modifier = Modifier.size(12.dp),
                                                            tint = Color(0xFFFFC107)
                                                        )
                                                        Spacer(modifier = Modifier.width(4.dp))
                                                        Text(
                                                            text = "Top Store",
                                                            fontSize = 11.sp,
                                                            fontWeight = FontWeight.SemiBold,
                                                            color = Color(0xFFB28900)
                                                        )
                                                    }
                                                }
                                            }
                                        }

                                        val categoriesText =
                                            storeDetailsState.data.categories?.joinToString(" • ") { it.name }
                                                ?: ""
                                        val locationText =
                                            if (storeDetailsState.data.isOnline == true) "Online" else "In-Store"
                                        val subtitle =
                                            if (categoriesText.isNotBlank()) "$categoriesText • $locationText" else locationText

                                        Text(
                                            text = subtitle,
                                            fontSize = 13.sp,
                                            color = Color.Gray,
                                            modifier = Modifier.padding(vertical = 2.dp)
                                        )

                                        // Rating & Views Row
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(
                                                    imageVector = Icons.Default.Star,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(14.dp),
                                                    tint = Color(0xFFFFC107)
                                                )
                                                Spacer(modifier = Modifier.width(2.dp))
                                                Text(
                                                    text = "${storeDetailsState.data.rating ?: "0.0"} (${storeDetailsState.data.ratingCount ?: 0})",
                                                    fontSize = 13.sp,
                                                    fontWeight = FontWeight.Medium,
                                                    color = Color.DarkGray
                                                )
                                            }
                                            storeDetailsState.data.views?.let { views ->
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Icon(
                                                        painter = painterResource(id = app.rofoof.R.drawable.ic_view_icon),
                                                        contentDescription = null,
                                                        modifier = Modifier.size(14.dp),
                                                        tint = Color.Gray
                                                    )
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text(
                                                        text = "$views views",
                                                        fontSize = 13.sp,
                                                        color = Color.Gray
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                // Tags Row (Online, Recommended, Trending, Recently Added)
                                Spacer(modifier = Modifier.height(14.dp))
                                TagRow(storeDetailsState.data)

                                storeDetailsState.data.description?.let {
                                    Spacer(modifier = Modifier.height(14.dp))
                                    Text(
                                        text = it,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black,
                                        maxLines = 2
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // 2x2 Feature Cards Grid
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = "Local Delivery",
                                            value = if (storeDetailsState.data?.isInStore == true) "Yes" else "N/A",
                                            iconRes = R.drawable.ic_truck_icon
                                        )
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = "International Delivery",
                                            value = "N/A",
                                            iconRes = R.drawable.ic_airplane_icon
                                        )
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = "Open Hours",
                                            value = "N/A",
                                            iconRes = R.drawable.ic_timer_icon
                                        )
                                        AttributeCard(
                                            modifier = Modifier.weight(1f),
                                            title = "Deals",
                                            value = if (storeDetailsState.data?.hasDeals == true) "Yes" else "No",
                                            iconRes = R.drawable.ic_deal_icon
                                        )
                                    }
                                }

                                if (!storeDetailsState.data?.paymentMethods.isNullOrEmpty()) {
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "Payment Methods",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        PaymentBadge(text = storeDetailsState.data.paymentMethods.firstNotNullOf { it.name }
                                            ?: "")
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))
                                // 3. About Store Section
                                Column() {
                                    Text(
                                        text = "About Store",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    if (!storeDetailsState.data?.websiteUrl.isNullOrBlank()) {
                                        AboutLinkRow(
                                            iconRes = app.rofoof.R.drawable.ic_globe_icon,
                                            text = storeDetailsState.data.websiteUrl
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                    }
                                    if (!storeDetailsState.data?.instagramLink.isNullOrBlank()) {
                                        AboutLinkRow(
                                            iconRes = app.rofoof.R.drawable.ic_instagram_logo_icon,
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
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Column {
                                        Text(
                                            text = "Store Branches",
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.Black
                                        )
                                        Spacer(modifier = Modifier.height(12.dp))
                                        storeDetailsState.data.branches.forEachIndexed { index, branch ->
                                            LocationRowItem(
                                                name = branch.address ?: "Branch ${index + 1}",
                                                status = if (branch.isOpen == true) "Open now" else "Closed",
                                                time = branch.openHours ?: "",
                                                primaryColor = primaryPurple
                                            )
                                            if (index < storeDetailsState.data.branches.size - 1) {
                                                Spacer(modifier = Modifier.height(12.dp))
                                                HorizontalDivider(color = Color(0xFFF5F5F5))
                                                Spacer(modifier = Modifier.height(12.dp))
                                            }
                                        }
                                    }
                                }

                            }
                        }
                    }
                }
            }

            else -> {}


        }
    }
}

@Composable
private fun StoreTagChip(text: String, color: Color, textColor: Color) {
    Surface(
        shape = RoundedCornerShape(8.dp), color = color
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(textColor)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = text,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = textColor
            )
        }
    }
}

@Composable
private fun AboutLinkRow(iconRes: Int, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { }) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = Color.Gray
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = text, fontSize = 13.sp, color = Color(0xFF333333), maxLines = 1
        )
    }
}

@Composable
private fun LocationRowItem(name: String, status: String, time: String, primaryColor: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = name, color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    status,
                    color = Color(0xFF4CAF50),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = time,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )


            }
        }
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF5F2FF)), contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.AutoMirrored.Filled.Send,
                null,
                modifier = Modifier.size(18.dp),
                tint = primaryColor
            )
        }
    }
}

@Composable
private fun PaymentBadge(
    text: String, bgColor: Color = Color(0xFFF5F5F5), textColor: Color = Color.Black
) {
    Box(
        modifier = Modifier
            .height(32.dp)
            .width(58.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(bgColor)
            .border(1.dp, Color(0xFFEAEAEA), RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = textColor
        )
    }
}
