package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.home.domain.model.Banner
import coil.compose.AsyncImage
import coil.request.ImageRequest
import kotlin.collections.forEachIndexed

@Composable
fun HeroBanner(
    banners: List<Banner>,
    onBannerClick: (Banner) -> Unit
) {
    if (banners.isEmpty()) {
        return
    }

    val pagerState = rememberPagerState(
        initialPage = 0, pageCount = {
            banners.size
        })

    Box(
        modifier = Modifier
            .fillMaxWidth().height(AppSize.size350)
            .padding(horizontal = AppMargin.dim16, vertical = AppMargin.dim0)
    ) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(AppMargin.dim0)
        ) { page ->

            val banner = banners[page]

            Box(
                modifier = Modifier.fillMaxSize()
                    .clip(RoundedCornerShape(AppCornerShape.corner16))
                    .clickable {
                        onBannerClick(banner)
                    }
            ) {

                // Background Image
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(banner.image)
                        .crossfade(true)
                        .build(),
//                    model = banner.image,
                    contentDescription = banner.title,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(AppCornerShape.corner16)),
                    contentScale = ContentScale.Crop,
                )


            }
        }

        // Indicators
        if (banners.size > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = AppMargin.dim14),
                horizontalArrangement = Arrangement.Center
            ) {

                banners.forEachIndexed { index, _ ->

                    Box(
                        modifier = Modifier
                            .padding(horizontal = AppMargin.dim2)
                            .size(
                                width = if (index == pagerState.currentPage) {
                                    AppSize.size12
                                } else {
                                    AppSize.size6
                                }, height = AppSize.size6
                            )
                            .clip(CircleShape)
                            .background(
                                if (index == pagerState.currentPage) {
                                    colorPrimary
                                } else {
                                    Color.LightGray
                                }
                            )
                    )
                }
            }
        }
    }
}




//// Banner Content
//Column(
//modifier = Modifier
//.align(Alignment.BottomCenter)
//.fillMaxSize()
//.padding(
//start = AppMargin.dim24, end = AppMargin.dim24, top = AppMargin.dim140
//),
//horizontalAlignment = Alignment.CenterHorizontally,
//verticalArrangement = Arrangement.Center
//)
//{
//
////                    AsyncImage(
////                        model = banner.image,
////                        contentDescription = banner.title,
////                        modifier = Modifier
////                            .size(55.dp)
////                            .clip(CircleShape),
////                        contentScale = ContentScale.Crop
////                    )
//
//    Text(
//        text = banner.title ?: "",
//        modifier = Modifier.fillMaxWidth(),
//        color = Color.White,
//        fontSize = 16.sp,
//        maxLines = 2,
//        fontWeight = FontWeight.Bold,
//        textAlign = TextAlign.Center
//    )
//
//    Spacer(
//        modifier = Modifier.height(6.dp)
//    )
//
//    Text(
//        text = banner.subtitle ?: "",
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp),
//        color = Color.White,
//        fontSize = 12.sp,
//        maxLines = 2,
//        fontWeight = FontWeight.Medium,
//        textAlign = TextAlign.Center
//    )
//
//    Spacer(
//        modifier = Modifier.height(8.dp)
//    )
//}