package app.rofoof.features.categories.presentation.stores_by_category.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.common.EmptyStateScreen
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.component.shimer.StoreListShimmer
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorGray
import app.rofoof.features.categories.presentation.stores_by_category.component.FilterRowSection
import app.rofoof.features.categories.presentation.stores_by_category.component.StoreListItem
import app.rofoof.features.categories.presentation.stores_by_category.viewmodel.GetStoresByCategoryEvents
import app.rofoof.features.categories.presentation.stores_by_category.viewmodel.StoresByCategoryViewModel
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope

@Composable
fun StoresByCategoryScreen(
    navController: NavController,
    viewModel: StoresByCategoryViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    categoryID: String
) {
    val context = LocalContext.current


    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

                viewModel.onEvent(GetStoresByCategoryEvents.GetStoresByCategory(categoryID))
            }


            else -> {}

        }
    }




    Content(
        navController = navController,
        viewModel = viewModel,
        paddingValues = paddingValues
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: StoresByCategoryViewModel,
    paddingValues: PaddingValues
) {

    val getStoresByCategoryState = viewModel.getStoresByCategoryState.value
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(paddingValues)
    )
    {

        MainAppBar(
            horizontalPadding = AppMargin.dim16,
            title = viewModel.formState.categoryName,
            onBackClick = { navController.popBackStack() })

        Spacer(modifier = Modifier.height(AppMargin.dim32))


        FilterRowSection(viewModel = viewModel)

        // Search Bar
        OutlinedTextField(
            value = viewModel.formState.searchQuery,
            onValueChange = {
                viewModel.onEvent(GetStoresByCategoryEvents.OnSearchQueryChanged(it))
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            textStyle = MaterialTheme.typography.bodyLarge,

            placeholder = {
                Text(
                    stringResource(R.string.strSearchCategories),
                    style = MaterialTheme.typography.bodyLarge,
                    color = colorGray
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.Black
                )
            },
            shape = RoundedCornerShape(AppCornerShape.corner16),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = Color(0xFFF2F0FA),
                unfocusedContainerColor = Color(0xFFF2F0FA)
            ),
            singleLine = true
        )
        when (getStoresByCategoryState) {
            is DataState.Loading -> {
                StoreListShimmer()

            }

            is DataState.Success -> {
                if (viewModel.formState.stores.isEmpty()) {
                    EmptyStateScreen()
                } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(AppMargin.dim16),
                    verticalArrangement = Arrangement.spacedBy(AppMargin.dim12)
                )
                {
                    items(viewModel.formState.stores) { store ->
                        StoreListItem(
                            store = store,
                            onStoreClick = {
                                navController.navigate(AppScreen.StoreDetailsScreen.route + "/${store.id}")
                            })
                    }
                }
            }}

            is DataState.Failure -> {
                ErrorScreen()
            }

            else -> Unit
        }

    }
}



