package app.rofoof.features.stores.presentation.store_details.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorGray
import app.rofoof.core.theme.colorMineShaft

@Composable
fun AboutLinkRow(iconRes: Int, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { }) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size18),
            tint = colorGray
        )
        Spacer(modifier = Modifier.width(AppMargin.dim10))
        Text(
            text = text,    style = MaterialTheme.typography.titleLarge, color = colorMineShaft, maxLines = 1
        )
    }
}