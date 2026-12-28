package app.rofoof.core.component.shimer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize

import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.ui.Alignment
import androidx.compose.foundation.shape.CircleShape

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.unit.dp



@Composable
fun StoreListShimmer(
    itemCount: Int = 6
) {
    AnimatedShimmer { brush ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(itemCount) {
                StoreListItemShimmer(brush)
            }
        }
    }
}

@Composable
private fun StoreListItemShimmer(brush: Brush) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color(0xFFF5F5F5)
        )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.Top
        ) {
            // Store Logo
            ShimmerBox(
                brush = brush,
                modifier = Modifier.size(80.dp),
                shape = RoundedCornerShape(16.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                // Name and Online Status
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .weight(1f)
                            .height(18.dp),
                        shape = RoundedCornerShape(6.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .width(48.dp)
                            .height(14.dp),
                        shape = RoundedCornerShape(6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Rating
                Row(
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier.size(16.dp),
                        shape = CircleShape
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .width(90.dp)
                            .height(14.dp),
                        shape = RoundedCornerShape(6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Tags
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    repeat(2) {
                        ShimmerBox(
                            brush = brush,
                            modifier = Modifier
                                .width(65.dp)
                                .height(24.dp),
                            shape = RoundedCornerShape(10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Arrow
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(24.dp),
                shape = CircleShape
            )
        }
    }
}

@Composable
private fun ShimmerBox(
    brush: Brush,
    modifier: Modifier = Modifier,
    shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(8.dp)
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(brush)
    )
}





@Composable
fun HomeShimmer() {
    AnimatedShimmer { brush ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = AppMargin.dim70)
        ) {
            HeroBannerShimmer(brush)

            CategoriesShimmer(brush)

            StoresShimmer(brush)

            RecommendedStoresShimmer(brush)

            EventsShimmer(brush)

            OffersShimmer(brush)
        }
    }
}





@Composable
private fun HeroBannerShimmer(brush: Brush) {
    ShimmerBox(
        brush = brush,
        modifier = Modifier
            .fillMaxWidth()
            .height(AppSize.size350)
            .padding(horizontal = AppMargin.dim16),
        shape = RoundedCornerShape(AppCornerShape.corner16)
    )
}

@Composable
private fun CategoriesShimmer(brush: Brush) {
    Column {
        ShimmerSectionHeader(brush)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            horizontalArrangement = Arrangement.spacedBy(AppMargin.dim12)
        ) {
            repeat(5) {
                Column(
                    horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                    modifier = Modifier.width(AppSize.size60)
                ) {
                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier.size(AppSize.size60),
                        shape = RoundedCornerShape(AppCornerShape.corner12)
                    )

                    Spacer(modifier = Modifier.height(AppMargin.dim8))

                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .width(AppSize.size48)
                            .height(AppSize.size12)
                    )
                }
            }
        }
    }
}

@Composable
private fun StoresShimmer(brush: Brush) {
    Column {
        ShimmerSectionHeader(brush)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            verticalArrangement = Arrangement.spacedBy(AppMargin.dim24)
        ) {
            repeat(2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    repeat(4) {
                        Column(
                            modifier = Modifier.width(AppSize.size72),
                            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
                        ) {
                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier.size(AppSize.size70),
                                shape = CircleShape
                            )

                            Spacer(modifier = Modifier.height(AppMargin.dim8))

                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .width(AppSize.size60)
                                    .height(AppSize.size12)
                            )

                            Spacer(modifier = Modifier.height(AppMargin.dim4))

                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .width(AppSize.size48)
                                    .height(AppSize.size12)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RecommendedStoresShimmer(brush: Brush) {
    Column {
        ShimmerSectionHeader(brush)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            horizontalArrangement = Arrangement.spacedBy(AppMargin.dim12)
        ) {
            repeat(2) {
                ShimmerBox(
                    brush = brush,
                    modifier = Modifier
                        .width(AppSize.size320)
                        .height(AppSize.size175),
                    shape = RoundedCornerShape(AppCornerShape.corner20)
                )
            }
        }
    }
}

@Composable
private fun EventsShimmer(brush: Brush) {
    Column {
        ShimmerSectionHeader(brush)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            horizontalArrangement = Arrangement.spacedBy(AppMargin.dim16)
        ) {
            repeat(2) {
                Column(
                    modifier = Modifier
                        .width(AppSize.size320)
                        .height(AppSize.size220)
                        .clip(RoundedCornerShape(AppCornerShape.corner20))
                        .background(Color.White)
                        .padding(AppMargin.dim12)
                ) {
                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(AppSize.size135),
                        shape = RoundedCornerShape(AppCornerShape.corner16)
                    )

                    Spacer(modifier = Modifier.height(AppMargin.dim12))

                    Row(
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        ShimmerBox(
                            brush = brush,
                            modifier = Modifier.size(AppSize.size48),
                            shape = RoundedCornerShape(AppCornerShape.corner10)
                        )

                        Spacer(modifier = Modifier.width(AppMargin.dim12))

                        Column {
                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .width(AppSize.size125)
                                    .height(AppSize.size14)
                            )

                            Spacer(modifier = Modifier.height(AppMargin.dim8))

                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .width(AppSize.size80)
                                    .height(AppSize.size12)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OffersShimmer(brush: Brush) {
    Column {
        ShimmerSectionHeader(brush)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            horizontalArrangement = Arrangement.spacedBy(AppMargin.dim12)
        ) {
            repeat(3) {
                Column(
                    modifier = Modifier
                        .width(AppSize.size160)
                        .clip(RoundedCornerShape(AppCornerShape.corner12))
                        .background(Color.White)
                        .padding(AppMargin.dim8)
                ) {
                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(AppSize.size120),
                        shape = RoundedCornerShape(AppCornerShape.corner8)
                    )

                    Spacer(modifier = Modifier.height(AppMargin.dim8))

                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(AppSize.size14)
                    )

                    Spacer(modifier = Modifier.height(AppMargin.dim8))

                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .width(AppSize.size60)
                            .height(AppSize.size12)
                    )
                }
            }
        }
    }
}

@Composable
private fun ShimmerSectionHeader(brush: Brush) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = AppMargin.dim16,
                end = AppMargin.dim16,
                top = AppMargin.dim24,
                bottom = AppMargin.dim12
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .width(AppSize.size125)
                .height(AppSize.size20)
        )

        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .width(AppSize.size60)
                .height(AppSize.size14)
        )
    }
}







@Composable
fun CategoryShimmer() {
    AnimatedShimmer { brush ->
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(AppMargin.dim16))


            // Categories Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(AppMargin.dim16),
                horizontalArrangement = Arrangement.spacedBy(AppMargin.dim16),
                verticalArrangement = Arrangement.spacedBy(AppMargin.dim16),
                modifier = Modifier.fillMaxSize()
            ) {
                items(6) {
                    CategoryCardShimmer(brush)
                }
            }
        }
    }
}

@Composable
private fun CategoryCardShimmer(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(AppSize.size180)
            .clip(RoundedCornerShape(AppCornerShape.corner20))
            .background(Color.White)
            .padding(AppMargin.dim12),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(AppMargin.dim4))

        // Category Icon
        ShimmerBox(
            brush = brush,
            modifier = Modifier.size(AppSize.size40),
            shape = RoundedCornerShape(AppCornerShape.corner8)
        )

        // Category Name + Subtitle + Arrow
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                ShimmerBox(
                    brush = brush,
                    modifier = Modifier
                        .width(AppSize.size80)
                        .height(AppSize.size16)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim8))

                ShimmerBox(
                    brush = brush,
                    modifier = Modifier
                        .width(AppSize.size60)
                        .height(AppSize.size12)
                )
            }

            ShimmerBox(
                brush = brush,
                modifier = Modifier.size(AppSize.size28),
                shape = RoundedCornerShape(AppCornerShape.corner50)
            )
        }
    }
}


