package app.rofoof.features.stores.presentation.store_details.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize

import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorMineShaft

@Composable
fun AttributeCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    iconRes: Int
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(AppCornerShape.corner16),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(AppMargin.dim1, Color(0xFFF0F0F0)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim8),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(AppSize.size26),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    tint = colorMineShaft
                )
            }
            Spacer(modifier = Modifier.height(AppMargin.dim10))
            Text(
                text = title,
                maxLines = 1,
                modifier = Modifier.basicMarquee(Int.MAX_VALUE),
                style = MaterialTheme.typography.titleMedium,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(AppMargin.dim2))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = colorBlack,
                textAlign = TextAlign.Center
            )
        }
    }
}