package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.core.theme.softWhiteColor
import app.rofoof.features.stores.domain.model.Store
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun StoresSection(
    stores: List<Store>, onStoreClicked: (Store) -> Unit
) {
    val displayedStores = stores.take(8)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        verticalArrangement = Arrangement.spacedBy(AppMargin.dim24)
    ) {
        val rows = displayedStores.chunked(4)
        rows.forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
            ) {
                rowItems.forEach { store ->
                    HomeStoreItem(store = store, onClick = { onStoreClicked(store) })
                }
                // Fill empty slots to maintain alignment
                if (rowItems.size < 4) {
                    repeat(4 - rowItems.size) {
                        Spacer(modifier = Modifier.width(AppSize.size70))
                    }
                }
            }
        }
    }
}

@Composable
fun HomeStoreItem(
    store: Store, onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(AppSize.size72)
            .clickable { onClick() }) {
        Box(
            modifier = Modifier.size(AppSize.size70), contentAlignment = Alignment.Center
        ) {
            // Main Circle with Logo
            Box(
                modifier = Modifier
                    .size(AppSize.size78)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(
                        width = 1.dp, color = softWhiteColor, shape = CircleShape
                    ), contentAlignment = Alignment.Center
            ) {
                if (!store.logo.isNullOrBlank()) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(store.logo)
                            .crossfade(true)
                            .build(),
                        contentDescription = store.name,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(
                        text = store.name?.take(1) ?: "",
                        color = colorPrimary,
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (store.hasDeals == true) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(AppSize.size24)
                        .clip(CircleShape)
                        .background(colorWhite)
                        .border(2.dp, colorWhite, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = R.drawable.ic_deals_icon,
                        contentDescription = "Deals",
                        modifier = Modifier.size(AppSize.size20),
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(AppMargin.dim8))

        Text(
            text = store.name ?: "",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            maxLines = 2,
            minLines = 2,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Medium,
            lineHeight = 14.sp,
            color = Color.Black
        )
    }
}

