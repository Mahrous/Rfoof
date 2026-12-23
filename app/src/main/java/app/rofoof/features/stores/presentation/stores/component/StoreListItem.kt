package app.rofoof.features.stores.presentation.stores.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorDivider
import app.rofoof.core.theme.colorGray
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorSilver
import app.rofoof.features.stores.domain.model.Store
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun StoreListItem(
    store: Store,
    onClick: () -> Unit,
    isLastItem: Boolean = false
) {
Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
    ) {

    Row(
            modifier = Modifier
                .padding(AppMargin.dim12)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        )
    {
            // Store Logo
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(store.logo)
                    .crossfade(true)
                    .build(),
                contentDescription = store.name,
                modifier = Modifier
                    .size(AppSize.size60)
                    .clip(CircleShape)
                    .background(colorDivider),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(app.rofoof.R.drawable.ic_shop_icon),
                error = painterResource(app.rofoof.R.drawable.ic_shop_icon)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = store.name ?: "",
                  style = MaterialTheme.typography.titleLarge,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(AppMargin.dim8))

                // Horizontal Scrollable Tags Section
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(AppMargin.dim6),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (store.isOnline == true) item { StoreTag(stringResource(R.string.strOnline)) }
                    if (store.isInStore == true) item { StoreTag(stringResource(R.string.strInStore)) }
                    if (store.isRecommended == true) item { StoreTag(stringResource(R.string.strRecommended)) }

                    if (store.hasDeals == true) {
                        item {
                            Surface(
                                shape = RoundedCornerShape(AppCornerShape.corner10),
                                color = Color(0xFFEEF2FF)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = AppMargin.dim8, vertical = AppMargin.dim4),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_discount_icon),
                                        contentDescription = null,
                                        modifier = Modifier.size(AppSize.size12),
                                        tint = Color(0xFF4B66EA)
                                    )
                                    Spacer(modifier = Modifier.width(AppMargin.dim4))
                                    Text(
                                        text = stringResource(R.string.strDeals),
                                        fontSize = 10.sp,
                                        color = Color(0xFF4B66EA),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Rating
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size16),
                        tint = Color(0xFFFFD700)
                    )
                    Spacer(modifier = Modifier.width(AppMargin.dim4))
                    Text(
                        text = "${store.rating ?: "0.00"} (${store.ratingCount ?: 0})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        Spacer(modifier = Modifier.width(8.dp))

            Icon(
                painter = painterResource(
                    if (store.isFavorited == true)
                        R.drawable.ic_favorit
                    else
                        R.drawable.ic_un_favorit
                ),
                contentDescription = null,
                modifier = Modifier.size(AppSize.size24),
                tint = if (store.isFavorited == true) colorPrimary else colorGray
            )
        }

        }

    Spacer(modifier = Modifier.height(AppMargin.dim8))
//    if (!isLastItem) {
        HorizontalDivider(
            color = colorSilver,
            thickness = 1.dp,
        )
        Spacer(modifier = Modifier.height(AppMargin.dim8))
//    }
}




@Composable
fun StoreTag(text: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFF2F0FA)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            fontSize = 11.sp,
            color = Color.Black,
            fontWeight = FontWeight.Medium
        )
    }
}