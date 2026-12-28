package app.rofoof.features.categories.presentation.stores_by_category.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppElevation
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorGray
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.presentation.stores.component.StoreTag
import coil.compose.AsyncImage

@Composable
fun StoreListItem(
    store: Store, onStoreClick: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onStoreClick(store.id) },
        shape = RoundedCornerShape(AppCornerShape.corner25),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = AppElevation.elevation0),
        border = BorderStroke(AppSize.size1, Color(0xFFF5F5F5))
    ) {
        Row(
            modifier = Modifier
                .padding(AppMargin.dim12)
                .fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
        ) {
            // Store Logo Container
            Box(
                modifier = Modifier
                    .size(AppSize.size80)
                    .clip(RoundedCornerShape(AppCornerShape.corner16)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = store.logo,
                    contentDescription = store.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.ic_shop_icon)
                )
            }

            Spacer(modifier = Modifier.width(AppMargin.dim16))

            Column(modifier = Modifier.weight(1f)) {
                // Name and Online Status Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = store.name ?: "",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        maxLines = 2,
                        modifier = Modifier.weight(0.7f),
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(AppMargin.dim8))

                    if (store.isOnline == true) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(0.3f),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(AppSize.size8)
                                    .clip(CircleShape)
                                    .background(Color(0xFF43A047))
                            )
                            Spacer(modifier = Modifier.width(AppMargin.dim4))
                            Text(
                                text = stringResource(R.string.strOnline),
                                style = MaterialTheme.typography.bodyLarge,
                                color = colorGray
                            )
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(0.3f),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(AppSize.size8)
                                    .clip(CircleShape)
                                    .background(Color(0xFFF44336))
                            )
                            Spacer(modifier = Modifier.width(AppMargin.dim4))
                            Text(
                                text = stringResource(R.string.strOffline),
                                style = MaterialTheme.typography.bodyLarge,
                                color = colorGray
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(AppMargin.dim4))

                // Rating Row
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
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(AppMargin.dim12))

                // Horizontal Scrollable Tags Section
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(AppMargin.dim6),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (store.isTop == true) item { StoreTag(stringResource(R.string.strTopStor)) }
                    if (store.isRecommended == true) item { StoreTag(stringResource(R.string.strRecommended)) }
                    if (store.isRecentlyAdded == true) item { StoreTag(stringResource(R.string.strRecentlyAdded)) }
                    if (store.isTrending == true) item { StoreTag(stringResource(R.string.strTrending)) }

                    if (store.hasDeals == true) {
                        item {
                            Surface(
                                shape = RoundedCornerShape(AppCornerShape.corner10), color = Color(0xFFEEF2FF)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal =AppMargin.dim8, vertical = AppMargin.dim4),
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
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = Color(0xFF4B66EA),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }


            }

        }
    }
}
