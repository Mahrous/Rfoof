package app.rofoof.features.categories.presentation.category.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.categories.presentation.category.viewmodel.CategoryViewModel
import app.rofoof.features.main.MainViewModel
import coil.compose.AsyncImage

import kotlinx.coroutines.CoroutineScope
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.shimer.CategoryShimmer
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorGray
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.core.theme.softWhiteColor
import app.rofoof.features.categories.presentation.category.viewmodel.CategoryEvent
import app.rofoof.features.main.MainEvent

@Composable
fun CategoryScreen(
    navController: NavController,
    viewModel: CategoryViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope
) {
    val context = LocalContext.current
    val categoryState = viewModel.categoryState.value


    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                Log.d("TAG", "CategoryScreen: onCreate")
            }


            else -> {}

        }
    }




    Content(
        navController = navController,
        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: CategoryViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)

    ) {
        Spacer(modifier = Modifier.height(AppMargin.dim16))
        MainAppBar(
            horizontalPadding = AppMargin.dim16,
            title = stringResource(id = R.string.strCategories),
            onBackClick = { navController.popBackStack() })
        Spacer(modifier = Modifier.height(AppMargin.dim16))

        // Search Bar
        OutlinedTextField(
            value = viewModel.formState.searchQuery,
            onValueChange = {
                viewModel.onEvent(CategoryEvent.OnSearchQueryChanged(it))
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim16),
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
                    tint = colorBlack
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

        if (viewModel.categoryState.value is DataState.Loading) {
            CategoryShimmer()

        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(AppMargin.dim16),
                horizontalArrangement = Arrangement.spacedBy(AppMargin.dim16),
                verticalArrangement = Arrangement.spacedBy(AppMargin.dim16),
                modifier = Modifier.fillMaxSize()
            ) {
                items(viewModel.formState.categories) { category ->
                    CategoryCard(
                        category = category,
                        onClick = {
                            navController.navigate(AppScreen.StoresByCategoryScreen.route + "/${category.id}")
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun CategoryCard(
    category: Category, onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(AppSize.size180)
            .clickable { onClick() },
        shape = RoundedCornerShape(AppCornerShape.corner20),
        colors = CardDefaults.cardColors(containerColor = colorWhite),
        border = androidx.compose.foundation.BorderStroke(1.dp, softWhiteColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(AppMargin.dim12)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Spacer(modifier = Modifier.height(AppMargin.dim16))
                AsyncImage(
                    model = category.icon,
                    contentDescription = category.name,
                    modifier = Modifier.size(AppSize.size40),
                    contentScale = ContentScale.Fit
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = category.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = colorBlack
                        )
                        Text(
                            text = stringResource(id = R.string.strStoresAndDeals),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Black,
                            color = colorGray
                        )
                    }
                    Spacer(modifier = Modifier.width(AppMargin.dim6))

                    Box(
                        modifier = Modifier
                            .size(AppSize.size28)
                            .clip(CircleShape)
                            .background(Color(0xFFF2F0FA)), contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            modifier = Modifier.size(AppSize.size16),
                            tint = colorPrimary
                        )
                    }
                }
            }
        }
    }
}


