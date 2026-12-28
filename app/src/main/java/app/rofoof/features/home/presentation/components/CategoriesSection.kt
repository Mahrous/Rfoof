package app.rofoof.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.softWhiteColor
import app.rofoof.features.categories.domain.model.Category
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun CategoriesSection(
    categories: List<Category>, onCategoryClicked: (Category) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = AppMargin.dim16),
        horizontalArrangement = Arrangement.spacedBy(AppMargin.dim12)
    ) {
        items(
            items = categories, key = { it.id }) { category ->
            Column(horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .width(AppSize.size60)
                    .clickable { onCategoryClicked(category) }) {
                Column(
                    modifier = Modifier
                        .size(AppSize.size60)
                        .clip(RoundedCornerShape(AppCornerShape.corner12))
                        .background(Color.White)
                        .border(
                            width = 1.dp,
                            color = softWhiteColor,
                            shape = RoundedCornerShape(AppCornerShape.corner12)
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AsyncImage(
//                        model = category.icon,
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(category.icon)
                            .crossfade(true)
                            .build(),
                        contentDescription = category.icon,
                        modifier = Modifier
                            .width(AppSize.size24)
                            .height(AppSize.size24),
                        contentScale = ContentScale.Crop,
                    )
                }
                Spacer(modifier = Modifier.height(AppMargin.dim8))
                Text(
                    text = category.name ?: "",

                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = colorBlack
                )
            }
        }
    }
}


