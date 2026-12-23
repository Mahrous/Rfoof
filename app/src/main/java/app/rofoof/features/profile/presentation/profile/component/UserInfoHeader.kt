package app.rofoof.features.profile.presentation.profile.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.auth.domain.model.User
import coil.compose.AsyncImage

@Composable
fun UserInfoHeader(
    user: User?,
    onEditClicked: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = user?.avatar ?: R.drawable.img_male_place_holder,
            contentDescription = user?.fullName,
            modifier = Modifier
                .size(AppSize.size55)
                .clip(CircleShape)
                .border(
                    width = AppSize.size2, color = Color.White, shape = CircleShape
                ),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(AppMargin.dim16))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = user?.fullName ?: "No Name",
                style = MaterialTheme.typography.displaySmall,
                color = Color.Black
            )
            Text(
                text = user?.phoneNumber ?: "No Number",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Gray
            )
        }
        IconButton(
            onClick = onEditClicked,
            modifier = Modifier
                .size(AppSize.size40)
                .clip(RoundedCornerShape(AppCornerShape.corner12))
                .border(
                    1.dp,
                    colorPrimary,
                    shape = RoundedCornerShape(AppCornerShape.corner12)
                )
                .background(colorWhite , RoundedCornerShape(AppCornerShape.corner12))
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_edit_icon),
                contentDescription = "edit",
                tint = colorPrimary,
                modifier = Modifier.height(20.dp).background(colorWhite)
            )
        }
    }
}

