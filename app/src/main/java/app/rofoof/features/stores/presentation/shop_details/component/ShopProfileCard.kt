package app.rofoof.features.stores.presentation.shop_details.component

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppElevation
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorGolden
import app.rofoof.core.theme.colorGray
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.stores.domain.model.Store
import coil.compose.AsyncImage

@Composable
 fun ShopProfileCard(
    store: Store,
    onShareClick: (String) -> Unit = {}
) {
    val shopType = when {
        store.isOnline!! && store.isInStore!! -> stringResource(id = R.string.strOnlineAndInStore)
        store.isOnline -> stringResource(id = R.string.strOnline)
        store.isInStore!! -> stringResource(id = R.string.strInStore)
        else -> ""
    }
    var categoryName = ""
    if (store.categories.isNotEmpty()) {
        for (cat in store.categories) {
            categoryName = if (categoryName.isEmpty())
                cat.name
            else
                categoryName + ", " + cat.name
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppCornerShape.corner20),
        elevation = CardDefaults.cardElevation(
            defaultElevation = AppElevation.elevation1),
        colors = CardDefaults.cardColors(
            containerColor = colorWhite
        )
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = AppMargin.dim12,
                        end = AppMargin.dim12,
                        top = AppMargin.dim12
                    )
            )
            {
                AsyncImage(
                    model = store.cover,
                    contentDescription = "Shop Cover",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )

                AsyncImage(
                    model = store.logo,
                    contentDescription = "Shop Logo",
                    modifier = Modifier
                        .size(65.dp)
                        .align(Alignment.BottomCenter)
                        .offset(y = 40.dp)
                        .clip(CircleShape)
                        .border(
                            width = 3.dp,
                            color = colorWhite,
                            shape = CircleShape
                        ),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = store.name!!,
                style = MaterialTheme.typography.displaySmall,
                color = colorBlack
            )

            Spacer(modifier = Modifier.height(AppMargin.dim8))

            Text(
                text = categoryName,
                style = MaterialTheme.typography.titleMedium,
                color = colorGray
            )

            Spacer(modifier = Modifier.height(AppMargin.dim4))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
              Icon(
                  imageVector = Icons.Default.Star,
                  contentDescription = null,
                  tint = Color(0xFFFFD700),
                  modifier = Modifier.size(AppSize.size20))

                Spacer(modifier = Modifier.width(AppMargin.dim8))

                Text(
                    text = store.rating.toString(),
                    color = colorBlack,
                    style = MaterialTheme.typography.titleMedium,
                )

                Spacer(modifier = Modifier.width(AppMargin.dim8))

                Text(
                    text = "•",
                    color = colorGray,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.width(AppMargin.dim8))

                Text(
                    text = shopType,
                    color = colorGray,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(AppMargin.dim24))

            Row(
                modifier = Modifier
                    .clickable {
                        onShareClick(store.deeplink ?: "")
                    }
                    .padding(bottom = AppMargin.dim24),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = androidx.compose.ui.res.painterResource(id = R.drawable.ic_upload_image),
                    contentDescription = null,
                    tint = colorPrimary,
                    modifier = Modifier.size(AppSize.size20)
                )

                Spacer(modifier = Modifier.width(AppMargin.dim8))

                Text(
                    text = stringResource(id = R.string.strShareShop),
                    color = colorPrimary,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black
                )
            }
        }
    }
}