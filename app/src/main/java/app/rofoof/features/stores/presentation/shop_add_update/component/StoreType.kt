package app.rofoof.features.stores.presentation.shop_add_update.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.AppText
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorRed
import app.rofoof.features.stores.presentation.shop_add_update.viewmodel.AddShopEvent
import app.rofoof.features.stores.presentation.shop_add_update.viewmodel.AddUpdateShopViewModel

@Composable
fun StoreType(viewModel: AddUpdateShopViewModel) {
    val context = LocalContext.current
    Row {
        Text(
            text = stringResource(id = R.string.strType),
            style = MaterialTheme.typography.bodySmall.copy(fontSize = AppText.dim14),
            fontWeight = FontWeight.W900,
            modifier = Modifier,
            color = MaterialTheme.colorScheme.onBackground,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,

            )

        Text(
            text = " *",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = AppText.dim14),
            fontWeight = FontWeight.W900,
            modifier = Modifier
                .fillMaxWidth(),
            color = colorRed,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,

            )


    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = AppMargin.dim8 , start = AppMargin.dim8)
    )
    {
        Checkbox(
            modifier = Modifier
                .padding(AppMargin.dim0)
                .size(AppSize.size24),
            checked = viewModel.formState.isOnline,
            onCheckedChange = {
                viewModel.onEvent(AddShopEvent.ChangeIsOnline(it))
            },
            colors = CheckboxDefaults.colors(
                checkedColor = colorPrimary,
                uncheckedColor = Color.LightGray,
                checkmarkColor = Color.White

            )
        )
        Spacer(modifier = Modifier.width(AppMargin.dim8))
        Text(
            text = stringResource(id = R.string.strOnline),
            style = MaterialTheme.typography.titleMedium,
            color = Color.Black
        )
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = AppMargin.dim8 , start = AppMargin.dim8)
    )
    {
        Checkbox(
            modifier = Modifier
                .padding(AppMargin.dim0)
                .size(AppSize.size24),
            checked = viewModel.formState.isInStore,
            onCheckedChange = {
                viewModel.onEvent(AddShopEvent.ChangeIsInStore(it))
            },
            colors = CheckboxDefaults.colors(
                checkedColor = colorPrimary,
                uncheckedColor = Color.LightGray,
                checkmarkColor = Color.White
            )
        )
        Spacer(modifier = Modifier.width(AppMargin.dim8))
        Text(
            text = stringResource(id = R.string.strInStore),
            style = MaterialTheme.typography.titleMedium,
            color = Color.Black
        )
    }
    Text(
        text = viewModel.formState.isInStoreError?.asString(context) ?: "",
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier
            .fillMaxWidth()
    )
}