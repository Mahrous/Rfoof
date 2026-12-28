package app.rofoof.features.stores.presentation.products.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorGray
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.stores.domain.model.Product
import coil.compose.AsyncImage

@Composable
fun ProductItemCard(
    product: Product,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(AppCornerShape.corner12),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth().clickable { onClick() }
                .padding(AppMargin.dim8),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Product Image
            AsyncImage(
                model = product.image,
                contentDescription = product.name,
                modifier = Modifier
                    .size(AppSize.size65)
                    .clip(RoundedCornerShape(AppCornerShape.corner12)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(AppMargin.dim16))

            // Product Information
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {

                // Product Name
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = colorBlack,
                    fontWeight = FontWeight.Black,

                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(AppMargin.dim8))

                // Prices and Discount
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    // Current Price
                    Text(
                        text = "AED "+product.price,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = colorPrimary,
                        maxLines = 1
                    )

                    Spacer(modifier = Modifier.width(AppMargin.dim4))

                    // Old Price and Discount
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(AppMargin.dim10)
                    ) {

                        Text(
                            text =  "AED "+product.originalPrice,
                            style = MaterialTheme.typography.bodyLarge,
                            color = colorGray,
                            textDecoration = TextDecoration.LineThrough,
                            maxLines = 1
                        )

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(AppCornerShape.corner10))
                                .background(Color(0xFFF2F0FF))
                                .padding(
                                    horizontal = AppMargin.dim8,
                                    vertical = AppMargin.dim4
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = product.discountPercent.toString() + "%",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF5C00BF)
                            )
                        }
                    }
                }
            }
        }
    }
}
