package app.rofoof.features.stores.presentation.shops_registered.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize

@Composable
fun EmptyShopsView() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = AppSize.size60),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = R.drawable.ic_shop_icon),
                contentDescription = null,
                modifier = Modifier.size(AppSize.size80),
                alpha = 0.3f
            )
        }

        Spacer(modifier = Modifier.height(AppMargin.dim20))

        Text(
            text = stringResource(id = R.string.strNoShopsFound),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
    }
}