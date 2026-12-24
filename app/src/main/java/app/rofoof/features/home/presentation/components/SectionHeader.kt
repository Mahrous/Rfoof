package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SectionHeader(
    title: String,
    isViewAll: Boolean = true,
    onViewAllClicked: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black
        )
        if (isViewAll) {
            Text(
                text = "View all",
                fontSize = 12.sp,
                color = Color(0xFF5C00BF),
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable {
                    onViewAllClicked()
                }
            )
        }
    }
}


