package app.rofoof.features.categories.presentation.stores_by_category.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.rofoof.core.functions.getLocalizedName
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.categories.presentation.stores_by_category.viewmodel.GetStoresByCategoryEvents
import app.rofoof.features.categories.presentation.stores_by_category.viewmodel.StoresByCategoryViewModel

@Composable
fun FilterRowSection(
    viewModel: StoresByCategoryViewModel
) {
    var selectedFilter by remember(viewModel.formState.categories) {
        mutableStateOf(viewModel.formState.categories.firstOrNull())
    }
    val filters = viewModel.formState.categories

    if (filters.isNotEmpty()) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = AppMargin.dim16),
            horizontalArrangement = Arrangement.spacedBy(AppMargin.dim8),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(filters) { category ->
                val isSelected = category.id == selectedFilter?.id
                Surface(
                    onClick = {
                        selectedFilter = category

                        viewModel.onEvent(GetStoresByCategoryEvents.ChangeFilter(category))


                    },
                    shape = RoundedCornerShape(16.dp),
                    border = if (isSelected) null else BorderStroke(1.dp, Color(0xFFEEEEEE)),
                    color = if (isSelected) colorPrimary else Color.White
                ) {
                    Text(
                        text = getLocalizedName(category.nameAr?:"",category.name),
                        modifier = Modifier.padding(
                            horizontal = AppMargin.dim16,
                            vertical = AppMargin.dim4
                        ),
                        style = MaterialTheme.typography.displaySmall,
                        color = if (isSelected) Color.White else Color.Gray,
                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height( AppMargin.dim12))
    }
}