package app.rofoof.features.stores.presentation.shop_details.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppElevation
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.colorWhite

@Composable
fun ShopStatisticsCard(
    visitors: Int,
    conversionRate: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppCornerShape.corner20),
        elevation = CardDefaults.cardElevation(
            defaultElevation = AppElevation.elevation1
        ),
        colors = CardDefaults.cardColors(
            containerColor = colorWhite
        )
    )
    {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = AppMargin.dim16),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(id = R.string.strVisitors),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(AppMargin.dim8))

                Text(
                    text = visitors.toString(),
                    style = MaterialTheme.typography.displaySmall,
                    color = Color.Black
                )
            }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(65.dp)
                    .background(Color(0xFFEAEAEA))
            )

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(id = R.string.strConversionRate),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(AppMargin.dim8))

                Text(
                    text = if (conversionRate.isNotEmpty() && conversionRate != "0.00") conversionRate else "—",
                    style = MaterialTheme.typography.displaySmall,
                    color = Color.Black
                )
            }
        }
    }
}