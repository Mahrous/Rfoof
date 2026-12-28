package app.rofoof.features.stores.presentation.store_details.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.stores.domain.model.Store


@Composable
fun TagRow(storeDetails: Store?) {
    val tags = mutableListOf<String>().apply {
        if (storeDetails?.isOnline == true) add(stringResource(R.string.strOnline))
        if (storeDetails?.isInStore == true) add(stringResource(R.string.strInStore))
        if (storeDetails?.isRecommended == true) add(stringResource(R.string.strRecommended))
        if (storeDetails?.isTrending == true) add(stringResource(R.string.strTrending))
        if (storeDetails?.isRecentlyAdded == true) add(stringResource(R.string.strRecentlyAdded))
        if (storeDetails?.hasDeals == true) add(stringResource(R.string.strDeals))
    }

    if (tags.isEmpty()) return

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(AppMargin.dim8),
        verticalAlignment = Alignment.CenterVertically
    ) {
        tags.forEach { tag ->
            Surface(
                shape = RoundedCornerShape(AppCornerShape.corner16),
                color = Color(0xFFF5F5FA),
                border = BorderStroke(AppMargin.dim1, Color(0xFFEBEBF0))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal =AppMargin.dim12, vertical = AppMargin.dim6),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(AppMargin.dim6)
                            .background(colorPrimary, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(AppMargin.dim6))
                    Text(
                        text = tag,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}