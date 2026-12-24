package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.rofoof.features.home.domain.model.Banner
import coil.compose.AsyncImage

@Composable
fun PromoBannerTabby(
    banners: List<Banner>, onBannerClicked: (Int) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth()
    ) {
        items(banners) { banner ->
            Card(
                onClick = { onBannerClicked(banner.id) },
                modifier = Modifier
                    .fillParentMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(200.dp),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // Background Image
                    AsyncImage(
                        model = banner.image ?: banner.cover,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    // Content Overlay
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = banner.title ?: "Get 20% off",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.Black
                            )
//                            Row(verticalAlignment = Alignment.CenterVertically) {
//                                Text(
//                                    text = "with ",
//                                    fontSize = 24.sp,
//                                    fontWeight = FontWeight.ExtraBold,
//                                    color = Color.Black
//                                )
//                                Box(
//                                    modifier = Modifier
//                                        .clip(RoundedCornerShape(8.dp))
//                                        .background(Color(0xFF39FFBD))
//                                        .padding(horizontal = 10.dp, vertical = 2.dp)
//                                ) {
//                                    Text(
//                                        text = "tabby",
//                                        fontWeight = FontWeight.Black,
//                                        fontSize = 22.sp,
//                                        color = Color.Black
//                                    )
//                                }
//                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = banner.subtitle
                                    ?: "Get 20% off when you pay with tabby on selected stores",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black.copy(alpha = 0.7f),
                                modifier = Modifier.fillMaxWidth(0.6f),
                                lineHeight = 18.sp
                            )
                        }

                        Text(
                            text = "Browse stores",
                            color = Color(0xFF5C00BF),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

