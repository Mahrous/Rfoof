package app.rofoof.features.stores.presentation.shops_registered.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.softWhiteColor
import app.rofoof.features.stores.domain.model.Store
import coil.compose.AsyncImage

@Composable
fun RegisteredShopItem(
    shop: Store,
    onShopClick: (Store) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(AppCornerShape.corner16))
            .border(AppSize.size1, softWhiteColor, RoundedCornerShape(AppCornerShape.corner16))
            .clickable { onShopClick(shop) }
            .padding(horizontal = AppMargin.dim16 , vertical = AppMargin.dim10),
        verticalAlignment = Alignment.CenterVertically)
    {
        Box(
            modifier = Modifier
                .size(AppSize.size55)
                .clip(CircleShape)
                .background(Color.White)
                .border(AppSize.size1, softWhiteColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = shop.logo,
                contentDescription = shop.name,
                modifier = Modifier
                    .size(AppSize.size50)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.width(AppMargin.dim16))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = shop.name ?: "S",
                style = MaterialTheme.typography.titleLarge,
                color = Color.Black
            )

            if (shop.categories.isNotEmpty()) {
                Text(
                    text = shop.categories[0].name,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.Gray
                )
            }

        }

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color.Black,
            modifier = Modifier.size(AppSize.size24)
        )
    }
}