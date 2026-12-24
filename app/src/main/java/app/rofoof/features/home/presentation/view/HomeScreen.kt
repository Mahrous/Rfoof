package app.rofoof.features.home.presentation.view

import android.app.Activity
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import app.rofoof.core.app.AppPreferences
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.core.common.DataState
import app.rofoof.core.component.error_screen.EmptyData
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.features.home.domain.model.HomeSection
import app.rofoof.features.home.presentation.components.CategoriesSection
import app.rofoof.features.home.presentation.components.EventsSection
import app.rofoof.features.home.presentation.components.HeroBanner
import app.rofoof.features.home.presentation.components.HomeHeader
import app.rofoof.features.home.presentation.components.RecommendedStoresSection
import app.rofoof.features.home.presentation.components.SectionHeader
import app.rofoof.features.home.presentation.components.StoresSection
import com.google.firebase.messaging.FirebaseMessaging
import app.rofoof.features.home.presentation.viewmodel.HomeEvent
import app.rofoof.features.home.presentation.viewmodel.HomeViewModel
import app.rofoof.presentation.home.components.OffersSection

@Composable
fun HomeScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(0))


    BackHandler(true) {
        (context as Activity).finish()
    }

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                FirebaseMessaging.getInstance()
                    .token
                    .addOnSuccessListener {
                        Log.d("FCM", it)
                        Log.e("TAG", "HomeScreen: FCM = ${AppPreferences.getCurrentFCMToken()} ")
                        if (AppPreferences.getCurrentFCMToken() != it) {
                            AppPreferences.storeCurrentFCMToken(it)
                        }
                    }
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
    viewModel: HomeViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {

    val getHomeState = viewModel.getHomeState.value


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)

    )
    {
        // 1. Home header
        item(key = "home_header") {
            HomeHeader(
                userName = AppPreferences.getCurrentUser()?.fullName ?: "",
                userImage = AppPreferences.getCurrentUser()?.avatar ?: "",
                onNotificationClicked = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                })
        }


        when (getHomeState) {
            is DataState.Failure -> {
                item {
                    ErrorScreen()
                }
            }

            DataState.Loading -> {

                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .background(backgroundColor),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()

                    }
                }
            }

            is DataState.Success -> {
                if (getHomeState.data.isEmpty()) {
                    item {
                        EmptyData(
                            modifier = Modifier
                                .fillParentMaxSize()
                        )
                    }

                } else {
                    itemsIndexed(items = getHomeState.data, key = { index, section ->
                        "$index-${section}"
                    })
                    { _, section ->
                        when (section) {
                            is HomeSection.Banners -> {
                                HeroBanner(
                                    banners = section.data, onBannerClick = {
//                                    onEvent(
//                                        HomeEvent.BannerClicked(it.id)
//                                    )
                                    })
                            }

                            is HomeSection.Categories -> {
                                SectionHeader(
                                    title = section.title, onViewAllClicked = {
                                        navController.navigate(AppScreen.CategoriesScreen.route)
                                    })

                                CategoriesSection(
                                    categories = section.data, onCategoryClicked = {
//                                    onEvent(
//                                        HomeEvent.CategoryClicked(it)
//                                    )
                                    })
                            }

                            is HomeSection.TopStores -> {
                                SectionHeader(
                                    title = section.title, onViewAllClicked = {
                                        navController.navigate(AppScreen.StoresScreen.route)
                                    })

                                StoresSection(
                                    stores = section.data, onStoreClicked = {
                                        navController.navigate(AppScreen.StoreDetailsScreen.route + "/${it.id}")
                                    })
                            }

                            is HomeSection.Recommended -> {
                                SectionHeader(
                                    title = section.title, onViewAllClicked = {
                                        navController.navigate(AppScreen.StoresScreen.route)
                                    })

                                RecommendedStoresSection(
                                    stores = section.data, onStoreClicked = {
                                        navController.navigate(AppScreen.StoreDetailsScreen.route + "/${it.id}")
                                        navController.navigate(AppScreen.StoreDetailsScreen.route + "/${it.id}")
                                    })
                            }

                            is HomeSection.RecentlyAdded -> {
                                SectionHeader(
                                    title = section.title, onViewAllClicked = {
                                        navController.navigate(AppScreen.StoresScreen.route)
                                    })

                                StoresSection(
                                    stores = section.data, onStoreClicked = {
                                        navController.navigate(AppScreen.StoreDetailsScreen.route + "/${it.id}")
                                    })
                            }

                            is HomeSection.Events -> {
                                SectionHeader(
                                    title = section.title, onViewAllClicked = {
//                                    onEvent(HomeEvent.ViewAllEvents)
                                    }
                                )

                                EventsSection(
                                    events = section.data, onEventClicked = {
//                                    onEvent(HomeEvent.EventClicked(it.id))
                                    })
                            }

                            is HomeSection.GreatOffers -> {
                                SectionHeader(
                                    title = section.title, isViewAll = false)

                                OffersSection(
                                    offers = section.data, onOfferClicked = {
//                                    onEvent(HomeEvent.OfferClicked(it.id))
                                    })
                            }

                            is HomeSection.Promotions -> {}
                        }
                    }

                    item(key = "home_bottom_space") {
                        Spacer(
                            modifier = Modifier.height(AppMargin.dim70)
                        )
                    }

                }
            }

            else -> {

            }


        }


    }
}

