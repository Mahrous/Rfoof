package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorGray
import app.rofoof.features.search.domain.model.Event
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun EventsSection(
    events: List<Event>, onEventClicked: (Event) -> Unit
) {
    Column {
        LazyRow(
            contentPadding = PaddingValues(horizontal = AppMargin.dim16),
            horizontalArrangement = Arrangement.spacedBy(AppMargin.dim16)
        ) {
            items(items = events, key = { it.id }) { event ->
                EventItem(event = event, onClick = { onEventClicked(event) })
            }
        }
    }
}

@Composable
fun EventItem(
    event: Event, onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(AppSize.size320)
            .height(AppSize.size220),
        shape = RoundedCornerShape(AppCornerShape.corner20),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            if (event.cover.isNotBlank()) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(event.cover)
                        .crossfade(true)
                        .build(),
                    contentDescription = "cover",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(AppSize.size135)
                        .clip(RoundedCornerShape(AppCornerShape.corner16)),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(AppSize.size135)
                        .clip(RoundedCornerShape(AppCornerShape.corner16))
                        .background(Color.Gray)
                )
            }

            Spacer(modifier = Modifier.height(AppMargin.dim12))

            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(AppSize.size48)
                        .clip(RoundedCornerShape(AppCornerShape.corner10))
                        .border(
                            1.dp,
                            Color(0xFFEEEEEE),
                            RoundedCornerShape(AppCornerShape.corner10)
                        )
                        .background(Color.White), contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = event.logo,
                        contentDescription = null, modifier = Modifier.size(AppSize.size35)
                    )
                }

                Spacer(modifier = Modifier.width(AppMargin.dim12))

                Column {
                    Text(
                        text = event.name ,
                        color = colorBlack,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = event.startDate ,
                        color = colorGray,   style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        }
    }
}

