package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import coil.compose.AsyncImage


@Composable
fun HomeHeader(
    userName: String?, userImage: String?, onNotificationClicked: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(
                horizontal = AppMargin.dim16, vertical = AppMargin.dim12
            ), verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = userImage,
            contentDescription = userName,
            modifier = Modifier
                .size(AppSize.size55)
                .clip(CircleShape)
                .border(
                    AppSize.size3, Color.White, CircleShape
                ),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(AppMargin.dim12))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "${stringResource(id = R.string.strGoodEvening)} ${userName.orEmpty()}",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Black,
                color = Color.Black
            )
            Spacer(Modifier.height(AppMargin.dim4))

            Text(
                text = stringResource(id = R.string.strCheckOutTodaySHotDeals),
                style = MaterialTheme.typography.titleSmall,
                color = Color.Black
            )
        }

        IconButton(
            onClick = onNotificationClicked,
            modifier = Modifier
                .size(AppSize.size40)
                .clip(RoundedCornerShape(AppCornerShape.corner12))
                .background(Color.White)
                .border(
                    AppSize.size1, colorPrimary,
                    RoundedCornerShape(AppCornerShape.corner12)
                )
        ) {
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = "Notifications",
                tint = colorPrimary,
                modifier = Modifier.size(AppSize.size24)
            )
        }
    }
}

