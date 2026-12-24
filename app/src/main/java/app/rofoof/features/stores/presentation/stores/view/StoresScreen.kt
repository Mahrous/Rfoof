package app.rofoof.features.stores.presentation.stores.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.features.stores.presentation.stores.component.StoreListItem
import app.rofoof.features.stores.presentation.stores.viewmodel.CategoriesViewModel
import app.rofoof.features.stores.presentation.stores.viewmodel.StoresEvent

@Composable
fun StoresScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: CategoriesViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(1))



    ComposableLifecycle { _, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }


            else -> {}

        }
    }


    Content(
        navController = navController,
        viewModel = viewModel,

    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: CategoriesViewModel
) {


        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .background(backgroundColor)
                .padding(bottom = AppMargin.dim60)
        ) {
            val getStoresState = viewModel.getStoresState.value

            Spacer(modifier = Modifier.height(AppMargin.dim24))
            MainAppBar(title = stringResource(id = R.string.strStores), withBack = false)
            Spacer(modifier = Modifier.height(AppMargin.dim16))
            // Filter Section
            if (viewModel.formState.filters.isNotEmpty()) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(viewModel.formState.filters) { category ->
                        val isSelected = category.id == viewModel.formState.selectedFilter.id
                        Surface(
                            onClick = {
                                viewModel.formState = viewModel.formState.copy(selectedFilter = category)
                                viewModel.onEvent(StoresEvent.ChangeFilter(category))
                            },
                            shape = RoundedCornerShape(12.dp),
                            border = if (isSelected) null else BorderStroke(1.dp, Color(0xFFEEEEEE)),
                            color = if (isSelected) Color(0xFF5C00BF) else Color.White
                        ) {
                            Text(
                                text = category.name,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                fontSize = 14.sp,
                                color = if (isSelected) Color.White else Color.Gray,
                                fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }


            if (getStoresState is DataState.Success) {
            // Stores List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp),

            ) {
                itemsIndexed(getStoresState.data.results) { index, store ->
                    StoreListItem(
                        store = store,
                        isLastItem = index == getStoresState.data.results.size - 1,
                        onClick = {
                            navController.navigate(AppScreen.StoreDetailsScreen.route + "/${store.id}")
                        }
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}





