package app.rofoof.features.stores.presentation.store_details.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppSize

@Composable
fun PaymentBadge(
    text: String, bgColor: Color = Color(0xFFF5F5F5), textColor: Color = Color.Black
) {
    Box(
        modifier = Modifier
            .height(AppSize.size32)
            .width(AppSize.size55)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .background(bgColor)
            .border(AppSize.size1, Color(0xFFEAEAEA), RoundedCornerShape(AppCornerShape.corner8)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}
