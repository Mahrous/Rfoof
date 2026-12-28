package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorOnBoardingBackground
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.softWhiteColor
import app.rofoof.features.home.domain.model.Offer
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun OffersSection(
    offers: List<Offer>, onOfferClicked: (Offer) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = AppMargin.dim16),
        horizontalArrangement = Arrangement.spacedBy(AppMargin.dim12)
    ) {
        items(
            items = offers, key = { it.id }) { offer ->
            Card(
                modifier = Modifier.width(AppSize.size160),
                shape = RoundedCornerShape(AppCornerShape.corner12),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                border = BorderStroke(1.dp, softWhiteColor),
                onClick = {
                    onOfferClicked(offer)
                }) {
                Column(modifier = Modifier.padding(AppMargin.dim8)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(AppSize.size120)
                            .clip(RoundedCornerShape(AppCornerShape.corner8))
                            .background(Color.White)
                            .border(
                                width = AppSize.size1,
                                color = softWhiteColor,
                                shape = RoundedCornerShape(AppCornerShape.corner8)
                            ), contentAlignment = Alignment.Center
                    ) {
                        if (!offer.image.isNullOrBlank()) {
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data(offer.image)
                                    .crossfade(true)
                                    .build(),
                                contentDescription = offer.name,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(AppCornerShape.corner8)),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(AppMargin.dim8))
                    Text(
                        text = offer.name ?: "",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Black,
                        minLines = 1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(AppMargin.dim4))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        offer.price?.let { price ->
                            Text(
                                text = "$price AED",
                                color = Color.Black,
                                style = MaterialTheme.typography.titleSmall,
                            )
                        }

                        Spacer(modifier = Modifier.width(4.dp))
                        Spacer(modifier = Modifier.weight(1f))

                        offer.discountPercent?.let { discount ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(colorOnBoardingBackground)
                                    .padding(horizontal = 4.dp, vertical = 2.dp),
                            ) {
                                Text(
                                    text = "$discount %",
                                    color = colorPrimary,
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


