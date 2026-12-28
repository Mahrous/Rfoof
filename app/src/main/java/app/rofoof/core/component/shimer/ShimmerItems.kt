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
import androidx.compose.ui.platform.LocalConfiguration
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize

import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape


@Composable
fun ShimmerTransactionCard(brush: Brush) {
    val configuration = LocalConfiguration.current
    Box(
        modifier = Modifier
            .height(AppSize.size125)
            .fillMaxWidth()
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim16,
                end = AppMargin.dim16
            )
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .background(brush),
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
private fun ShimmerBox(
    brush: Brush,
    modifier: Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(AppCornerShape.corner8)
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(brush)
    )
}

@Composable
private fun HomeHeaderShimmer(brush: Brush) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        ShimmerBox(
            brush = brush,
            modifier = Modifier.size(AppSize.size48),
            shape = RoundedCornerShape(AppCornerShape.corner50)
        )

        Spacer(modifier = Modifier.width(AppMargin.dim12))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(AppSize.size125)
                    .height(AppSize.size16)
            )

            Spacer(modifier = Modifier.height(AppMargin.dim8))

            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .width(AppSize.size80)
                    .height(AppSize.size12)
            )
        }

        ShimmerBox(
            brush = brush,
            modifier = Modifier.size(AppSize.size40),
            shape = RoundedCornerShape(AppCornerShape.corner12)
        )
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
