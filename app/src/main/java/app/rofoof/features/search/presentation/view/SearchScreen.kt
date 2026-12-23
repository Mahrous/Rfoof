package app.rofoof.features.search.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.features.search.domain.model.Product
import app.rofoof.features.search.presentation.viewmodel.SearchEvent
import app.rofoof.features.search.presentation.viewmodel.SearchViewModel
import app.rofoof.features.stores.presentation.stores.component.StoreListItem
import coil.compose.AsyncImage

@Composable
fun SearchScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: SearchViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))



    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {}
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
    viewModel: SearchViewModel

) {




    Scaffold(
        modifier = Modifier.padding(top = AppMargin.dim24),
        topBar = {
            MainAppBar(
                horizontalPadding = AppMargin.dim16,
                title = stringResource(id = R.string.strFilter),
                onBackClick = {
                    navController.popBackStack()
                }
            )
        },
        containerColor = backgroundColor,
        bottomBar = {
            SearchBottomBar(
                query = viewModel.formState.searchText,
                onQueryChanged = {
                    viewModel.onEvent(SearchEvent.OnQueryChanged(searchText = it))
                },
                onClear = {
                    viewModel.onEvent(SearchEvent.OnClearSearch)
                },
                onClose = {
                    navController.popBackStack()
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (viewModel.formState.stores.isNotEmpty()) {
                    item {
                        Text(
                            text = "Store (${viewModel.formState.stores.size})",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                    items(viewModel.formState.stores) { store ->
                        StoreListItem(
                            store = store,
                            onClick = {

                            }
                        )
                    }
                }

                if (viewModel.formState.products.isNotEmpty()) {
                    item {
                        Text(
                            text = "Products (${viewModel.formState.products.size})",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                    items(viewModel.formState.products) { product ->
                        ProductItem(
                            product = product,
                            onClick = {

                            }
                        )
                    }
                }
            }


        }
    }
}

@Composable
fun ProductItem(
    product: Product,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFF2F0FA)),
                contentAlignment = Alignment.Center
            ) {
                if (product.image != null) {
                    AsyncImage(
                        model = product.image,
                        contentDescription = product.name,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_shop_icon),
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                        tint = Color.LightGray
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.nameEn,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = product.storeName,
                    fontSize = 13.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${product.price} AED",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = Color.LightGray
            )
        }
    }
}

@Composable
fun SearchBottomBar(
    query: String,
    onQueryChanged: (String) -> Unit,
    onClear: () -> Unit,
    onClose: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .navigationBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = query,
            maxLines = 1,
            textStyle = TextStyle(
                color = Color.Black
            ),
            onValueChange = onQueryChanged,
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            placeholder = { Text("Search...", color = Color.Gray) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.Black
                )
            },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = onClear) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Clear",
                            tint = Color.Gray
                        )
                    }
                }
            },
            shape = RoundedCornerShape(28.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = Color(0xFFF2F0FA),
                unfocusedContainerColor = Color(0xFFF2F0FA)
            ),
            singleLine = true
        )

        IconButton(
            onClick = onClose,
            modifier = Modifier
                .size(56.dp)
                .background(Color.White, CircleShape)
                .border(1.dp, Color(0xFFF0F0F0), CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Close",
                tint = Color.Black
            )
        }
    }
}

