package app.rofoof.features.home.presentation.view

import android.app.Activity
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.core.common.DataState
import app.rofoof.core.component.error_screen.EmptyData
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.component.shimer.AnimatedShimmer
import app.rofoof.core.component.shimer.HomeShimmer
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
import app.rofoof.features.home.presentation.viewmodel.HomeViewModel
import app.rofoof.features.home.presentation.components.OffersSection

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


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(rememberScrollState())

    )
    {

        Spacer(modifier = Modifier.height(AppMargin.dim16))

        HomeHeader(
            userName = AppPreferences.getCurrentUser()?.fullName ?: "",
            userImage = AppPreferences.getCurrentUser()?.avatar ?: "",
            onNotificationClicked = {
                navController.navigate(AppScreen.NotificationsScreen.route)
            })




        when (getHomeState) {
            is DataState.Failure -> { ErrorScreen() }

            DataState.Loading -> { HomeShimmer() }

            is DataState.Success -> {
                if (getHomeState.data.isEmpty()) {

                    EmptyData(
                        modifier = Modifier
                            .fillMaxSize()
                    )


                } else {

                    getHomeState.data.forEachIndexed { index, section ->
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
                                        navController.navigate(AppScreen.StoresByCategoryScreen.route + "/${it.id}")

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
                                    title = section.title, isViewAll = false
                                )

                                OffersSection(
                                    offers = section.data, onOfferClicked = {
//                                    onEvent(HomeEvent.OfferClicked(it.id))
                                    })
                            }

                            is HomeSection.Promotions -> {}
                        }
                    }


                    Spacer(
                        modifier = Modifier.height(AppMargin.dim70)
                    )


                }
            }

            else -> {

            }


        }


    }
}

