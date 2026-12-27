package app.rofoof.features.categories.presentation.stores_by_category.view

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.R
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.features.categories.presentation.stores_by_category.viewmodel.GetStoresByCategoryEvents
import app.rofoof.features.categories.presentation.stores_by_category.viewmodel.StoresByCategoryViewModel
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.presentation.stores.component.StoreTag
import coil.compose.AsyncImage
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
    val getStoresByCategoryState = viewModel.getStoresByCategoryState.value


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
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: StoresByCategoryViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(paddingValues)
    )
    {
        Spacer(modifier = Modifier.height(AppMargin.dim16))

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
                .padding(horizontal = 16.dp),
            textStyle = TextStyle(
                color = Color.Black
            ),
            placeholder = { Text("Search categories...", color = Color.Gray) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.Black
                )
            },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = Color(0xFFF2F0FA),
                unfocusedContainerColor = Color(0xFFF2F0FA)
            ),
            singleLine = true
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.formState.stores) { store ->
                StoreListItem(
                    store = store,
                    onStoreClick = {
                        navController.navigate(AppScreen.StoreDetailsScreen.route + "/${store.id}")
                    })
            }
        }
    }
}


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
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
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
                    color = if (isSelected) Color(0xFF5C00BF) else Color.White
                ) {
                    Text(
                        text = category.name,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                        fontSize = 14.sp,
                        color = if (isSelected) Color.White else Color.Gray,
                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun StoreListItem(
    store: Store, onStoreClick: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onStoreClick(store.id) },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, Color(0xFFF5F5F5))
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(), verticalAlignment = Alignment.Top
        ) {
            // Store Logo Container
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = store.logo,
                    contentDescription = store.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.ic_shop_icon)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                // Name and Online Status Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = store.name ?: "",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (store.isOnline == true) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF43A047))
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Online", fontSize = 14.sp, color = Color.Gray
                            )
                        }
                    } else {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFF44336))
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Offline", fontSize = 14.sp, color = Color.Gray
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Rating Row
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color(0xFFFFD700)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${store.rating ?: "0.00"} (${store.ratingCount ?: 0})",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Horizontal Scrollable Tags Section
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (store.isTop == true) item { StoreTag("Top Store") }
                    if (store.isRecommended == true) item { StoreTag("Recommended") }
                    if (store.isRecentlyAdded == true) item { StoreTag("Recently Added") }
                    if (store.isTrending == true) item { StoreTag("Trending") }

                    if (store.hasDeals == true) {
                        item {
                            Surface(
                                shape = RoundedCornerShape(10.dp), color = Color(0xFFEEF2FF)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_discount_icon),
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp),
                                        tint = Color(0xFF4B66EA)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Deals",
                                        fontSize = 10.sp,
                                        color = Color(0xFF4B66EA),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }


            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .padding(top = 2.dp),
                tint = Color.LightGray
            )
        }
    }
}


//                // Top Store Badge
//                Surface(
//                    shape = RoundedCornerShape(12.dp), color = Color(0xFFE8E1FF)
//                ) {
//                    Text(
//                        text = "Top Store",
//                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
//                        fontSize = 12.sp,
//                        color = Color(0xFF8E6CEF),
//                        fontWeight = FontWeight.Bold
//                    )
//                }
