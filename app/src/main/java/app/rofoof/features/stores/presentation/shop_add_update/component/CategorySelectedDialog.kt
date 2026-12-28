package app.rofoof.features.stores.presentation.shop_add_update.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.categories.domain.model.Category

@Composable
fun CategorySelectionDialog(
    categories: List<Category>,
    selectedCategories: List<Int>,
    onCategorySelected: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = stringResource(R.string.strCategories))
        },
        text = {
            LazyColumn(
                modifier = Modifier.heightIn(max = 400.dp)
            ) {
                items(
                    items = categories,
                    key = { it.id }
                ) { category ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = AppMargin.dim8 , start = AppMargin.dim8)
                            .clickable {
                                onCategorySelected(category.id)
                            }
                            .padding(vertical = AppMargin.dim8),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            colors = CheckboxDefaults.colors(
                                checkedColor = colorPrimary,
                                uncheckedColor = Color.LightGray,
                                checkmarkColor = Color.White
                            ),
                            checked = category.id in selectedCategories,
                            onCheckedChange = {
                                onCategorySelected(category.id)
                            },
                            modifier = Modifier
                                .padding(AppMargin.dim0)
                                .size(AppSize.size24),
                        )
                        Spacer(modifier = Modifier.width(AppMargin.dim8))

                        Text(
                            text = category.name,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.Black
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.strSelect))
            }
        }
    )
}


@Composable
fun CategoryDialog(
    categories: List<Category>,
    selectedCategories: Int,
    onCategorySelected: (Int , String) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = stringResource(R.string.strCategories))
        },
        text = {
            LazyColumn(
                modifier = Modifier.heightIn(max = 400.dp)
            ) {
                items(
                    items = categories,
                    key = { it.id }
                ) { category ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = AppMargin.dim8 , start = AppMargin.dim8)
                            .clickable {
                                onCategorySelected(category.id , category.name)
                            }
                            .padding(vertical = AppMargin.dim8),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            colors = CheckboxDefaults.colors(
                                checkedColor = colorPrimary,
                                uncheckedColor = Color.LightGray,
                                checkmarkColor = Color.White
                            ),
                            checked = category.id == selectedCategories,
                            onCheckedChange = {
                                onCategorySelected(category.id , category.name)
                            },
                            modifier = Modifier
                                .padding(AppMargin.dim0)
                                .size(AppSize.size24),
                        )
                        Spacer(modifier = Modifier.width(AppMargin.dim8))

                        Text(
                            text = category.name,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.Black
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.strSelect))
            }
        }
    )
}