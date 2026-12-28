package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.colorPrimary

@Composable
fun SectionHeader(
    title: String,
    isViewAll: Boolean = true,
    onViewAllClicked: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = AppMargin.dim16, end = AppMargin.dim16, top = AppMargin.dim24, bottom = AppMargin.dim12),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,  style = MaterialTheme.typography.displaySmall,  color = Color.Black
        )
        if (isViewAll) {
            Text(
                text = stringResource(id = R.string.strViewAll),
              style = MaterialTheme.typography.titleLarge,
                color = colorPrimary,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable {
                    onViewAllClicked()
                }
            )
        }
    }
}


