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
import androidx.compose.ui.graphics.Shape
import app.rofoof.core.theme.AppElevation


@Composable
fun StoreDetailsShimmer() {
    AnimatedShimmer { brush ->
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Cover Image

                ShimmerBox(
                    brush = brush,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp),
                    shape = RoundedCornerShape(0.dp)
                )


            // Store Details Card

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .offset(y = (-70).dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White)
                        .padding(20.dp)
                ) {
                    // Logo + Store Information
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        ShimmerBox(
                            brush = brush,
                            modifier = Modifier.size(72.dp),
                            shape = CircleShape
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .fillMaxWidth(0.65f)
                                    .height(18.dp)
                            )

                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .fillMaxWidth(0.85f)
                                    .height(13.dp)
                            )

                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .fillMaxWidth(0.55f)
                                    .height(13.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Tags
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(4) {
                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .width(65.dp)
                                    .height(28.dp),
                                shape = RoundedCornerShape(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Description
                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(14.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Attribute Cards
                    repeat(2) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            repeat(2) {
                                AttributeCardShimmer(
                                    brush = brush,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    // Payment Methods
                    Spacer(modifier = Modifier.height(4.dp))

                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .width(130.dp)
                            .height(17.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(3) {
                            ShimmerBox(
                                brush = brush,
                                modifier = Modifier
                                    .width(65.dp)
                                    .height(30.dp),
                                shape = RoundedCornerShape(8.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // About Store
                    ShimmerSectionTitle(brush, width = 110.dp)

                    Spacer(modifier = Modifier.height(14.dp))

                    repeat(3) {
                        ShimmerAboutLink(brush)
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Store Branches
                    ShimmerSectionTitle(brush, width = 120.dp)

                    Spacer(modifier = Modifier.height(14.dp))

                    repeat(2) {
                        ShimmerBranchItem(brush)

                        Spacer(modifier = Modifier.height(14.dp))

                        ShimmerDivider(brush)

                        Spacer(modifier = Modifier.height(14.dp))
                    }
                }
            }
        }
    }


@Composable
private fun AttributeCardShimmer(
    brush: Brush,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(12.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        ShimmerBox(
            brush = brush,
            modifier = Modifier.size(26.dp),
            shape = RoundedCornerShape(6.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(12.dp)
        )

        Spacer(modifier = Modifier.height(6.dp))

        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth(0.45f)
                .height(14.dp)
        )
    }
}

@Composable
private fun ShimmerSectionTitle(
    brush: Brush,
    width: androidx.compose.ui.unit.Dp
) {
    ShimmerBox(
        brush = brush,
        modifier = Modifier
            .width(width)
            .height(18.dp)
    )
}

@Composable
private fun ShimmerAboutLink(brush: Brush) {
    Row(
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        ShimmerBox(
            brush = brush,
            modifier = Modifier.size(20.dp),
            shape = RoundedCornerShape(4.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(14.dp)
        )
    }
}

@Composable
private fun ShimmerBranchItem(brush: Brush) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(15.dp)
            )

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(55.dp)
                    .height(14.dp)
            )
        }

        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth(0.4f)
                .height(12.dp)
        )
    }
}

@Composable
private fun ShimmerDivider(brush: Brush) {
    ShimmerBox(
        brush = brush,
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
    )
}



@Composable
fun RegisteredShopsShimmer(
    itemCount: Int = 5
) {
    AnimatedShimmer { brush ->
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(AppMargin.dim12)
        ) {
            items(itemCount) {
                RegisteredShopItemShimmer(brush)
            }
        }
    }
}

@Composable
private fun RegisteredShopItemShimmer(
    brush: Brush
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppCornerShape.corner16))
            .background(androidx.compose.ui.graphics.Color.White)
            .padding(
                horizontal = AppMargin.dim16,
                vertical = AppMargin.dim10
            ),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        // Shop Logo
        ShimmerBox(
            brush = brush,
            modifier = Modifier.size(AppSize.size55),
            shape = CircleShape
        )

        Spacer(modifier = Modifier.width(AppMargin.dim16))

        // Shop Information
        Column(
            modifier = Modifier.weight(1f)
        ) {
            // Shop Name
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .fillMaxWidth(0.55f)
                    .height(18.dp)
            )

            Spacer(modifier = Modifier.height(AppMargin.dim8))

            // Category
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .fillMaxWidth(0.35f)
                    .height(14.dp)
            )
        }

        // Arrow
        ShimmerBox(
            brush = brush,
            modifier = Modifier.size(AppSize.size24),
            shape = CircleShape
        )
    }
}


@Composable
fun ShopDetailsShimmer() {
    AnimatedShimmer { brush ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
        ) {
            Spacer(modifier = Modifier.height(AppMargin.dim16))

            // Shop Profile
            ShopProfileShimmer(brush)

            Spacer(modifier = Modifier.height(AppMargin.dim16))

            // Shop Statistics
            ShopStatisticsShimmer(brush)

            Spacer(modifier = Modifier.height(AppMargin.dim16))

            // Shop Details Menu
            ShopDetailsMenuShimmer(brush)

            Spacer(modifier = Modifier.height(AppMargin.dim24))
        }
    }
}

@Composable
private fun ShopProfileShimmer(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppCornerShape.corner20))
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Cover and Logo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = AppMargin.dim12,
                    end = AppMargin.dim12,
                    top = AppMargin.dim12
                )
        ) {
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                shape = RoundedCornerShape(20.dp)
            )

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .size(65.dp)
                    .align(Alignment.BottomCenter)
                    .offset(y = 40.dp),
                shape = CircleShape
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Shop Name
        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth(0.55f)
                .height(24.dp)
        )

        Spacer(modifier = Modifier.height(AppMargin.dim8))

        // Category
        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth(0.4f)
                .height(16.dp)
        )

        Spacer(modifier = Modifier.height(AppMargin.dim8))

        // Rating and Shop Type
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            ShimmerBox(
                brush = brush,
                modifier = Modifier.size(AppSize.size20),
                shape = CircleShape
            )

            Spacer(modifier = Modifier.width(AppMargin.dim8))

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(35.dp)
                    .height(16.dp)
            )

            Spacer(modifier = Modifier.width(AppMargin.dim8))

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(5.dp)
                    .height(5.dp),
                shape = CircleShape
            )

            Spacer(modifier = Modifier.width(AppMargin.dim8))

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(100.dp)
                    .height(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(AppMargin.dim24))

        // Share Shop
        Row(
            modifier = Modifier.padding(bottom = AppMargin.dim24),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ShimmerBox(
                brush = brush,
                modifier = Modifier.size(AppSize.size20),
                shape = CircleShape
            )

            Spacer(modifier = Modifier.width(AppMargin.dim8))

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(100.dp)
                    .height(18.dp)
            )
        }
    }
}

@Composable
private fun ShopStatisticsShimmer(brush: Brush) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppCornerShape.corner20))
            .background(Color.White)
            .padding(vertical = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Visitors
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(65.dp)
                    .height(16.dp)
            )

            Spacer(modifier = Modifier.height(AppMargin.dim8))

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(45.dp)
                    .height(24.dp)
            )
        }

        // Divider
        Box(
            modifier = Modifier
                .width(1.dp)
                .height(65.dp)
                .background(Color(0xFFEAEAEA))
        )

        // Conversion Rate
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(90.dp)
                    .height(16.dp)
            )

            Spacer(modifier = Modifier.height(AppMargin.dim8))

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(45.dp)
                    .height(24.dp)
            )
        }
    }
}

@Composable
private fun ShopDetailsMenuShimmer(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppCornerShape.corner20))
            .background(Color.White)
            .padding(horizontal = AppMargin.dim16)
    ) {
        repeat(3) { index ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(AppSize.size60),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Menu Icon
                ShimmerBox(
                    brush = brush,
                    modifier = Modifier.size(AppSize.size30),
                    shape = RoundedCornerShape(6.dp)
                )

                Spacer(modifier = Modifier.width(AppMargin.dim16))

                // Menu Title
                ShimmerBox(
                    brush = brush,
                    modifier = Modifier
                        .weight(1f)
                        .height(18.dp)
                )

                // Arrow
                ShimmerBox(
                    brush = brush,
                    modifier = Modifier.size(AppSize.size16),
                    shape = CircleShape
                )
            }

            if (index != 2) {
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(Color(0xFFEAEAEA))
                )
            }
        }
    }
}



@Composable
fun ProductListShimmer(
    itemCount: Int = 5
) {
    AnimatedShimmer { brush ->
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            repeat(itemCount) {
                ProductItemShimmer(brush = brush)

                Spacer(modifier = Modifier.size(AppSize.size16))
            }
        }
    }
}

@Composable
private fun ProductItemShimmer(
    brush: Brush
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppCornerShape.corner12),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = AppElevation.elevation1
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim8),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product Image
            ProductShimmerBox(
                brush = brush,
                modifier = Modifier.size(AppSize.size65),
                shape = RoundedCornerShape(AppCornerShape.corner12)
            )

            Spacer(modifier = Modifier.width(AppMargin.dim16))

            // Product Information
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                // Product Name
                ProductShimmerBox(
                    brush = brush,
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(AppSize.size16)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim8))

                // Prices and Discount
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    // Current Price
                    ProductShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .width(AppSize.size60)
                            .height(AppSize.size16)
                    )

                    Spacer(modifier = Modifier.width(AppMargin.dim4))

                    // Old Price and Discount
                    Row(
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(AppMargin.dim10)
                    ) {
                        ProductShimmerBox(
                            brush = brush,
                            modifier = Modifier
                                .width(AppSize.size60)
                                .height(AppSize.size14)
                        )

                        ProductShimmerBox(
                            brush = brush,
                            modifier = Modifier
                                .width(AppSize.size40)
                                .height(AppSize.size24),
                            shape = RoundedCornerShape(AppCornerShape.corner10)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductShimmerBox(
    brush: Brush,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(AppCornerShape.corner8)
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(brush)
    )
}

@Composable
fun AboutShimmer() {
    AnimatedShimmer { brush ->
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(AppMargin.dim16))

            // Version Label
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(100.dp)
                    .height(20.dp)
            )

            Spacer(modifier = Modifier.height(AppMargin.dim16))

            // About Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                repeat(7) { index ->
                    ShimmerBox(
                        brush = brush,
                        modifier = Modifier
                            .fillMaxWidth(if (index == 6) 0.55f else 1f)
                            .height(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Spacer(modifier = Modifier.height(AppMargin.dim16))

            // Copyright
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(18.dp)
            )

            Spacer(modifier = Modifier.height(AppMargin.dim24))
        }
    }
}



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


