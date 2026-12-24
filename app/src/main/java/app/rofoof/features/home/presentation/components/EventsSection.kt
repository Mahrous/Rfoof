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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.rofoof.features.search.domain.model.Event
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun EventsSection(
    events: List<Event>, onEventClicked: (Event) -> Unit
) {
    Column {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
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
            .width(320.dp)
            .height(220.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            // 1. الصورة الكبيرة العلوية
            if (!event.cover.isNullOrBlank()) {
                AsyncImage(
//                    model = event.cover,
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(event.cover)
                        .crossfade(true)
                        .build(),
                    contentDescription = "cover",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(136.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(136.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFEEEEEE), RoundedCornerShape(10.dp))
                        .background(Color.White), contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = event.logo, // ضيف حقل logo في الـ EventModel لو مش موجود
                        contentDescription = null, modifier = Modifier.size(35.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = event.name ?: "",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = event.startDate
                            ?: "",
                        color = Color.Gray, fontSize = 14.sp
                    )
                }
            }
        }
    }
}

