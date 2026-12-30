package app.rofoof.features.profile.presentation.profile.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.functions.changeLanguage
import app.rofoof.core.functions.rateApp
import app.rofoof.core.functions.shareText
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.softWhiteColor
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.profile.presentation.profile.component.DeleteAccountDialog
import app.rofoof.features.profile.presentation.profile.component.LanguageBottomSheet
import app.rofoof.features.profile.presentation.profile.component.LogoutBottomSheet
import app.rofoof.features.profile.presentation.profile.component.ProfileMenuItem
import app.rofoof.features.profile.presentation.profile.component.UserInfoHeader
import app.rofoof.features.profile.presentation.profile.viewmodel.ProfileEvent
import app.rofoof.features.profile.presentation.profile.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: ProfileViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(2))
    val logoutState = viewModel.logoutState.value
    val deleteAccountState = viewModel.deleteAccountState.value


    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(ProfileEvent.GetUnreadNotifications)
            }

            else -> {}

        }
    }


    if (viewModel.formState.isChangeLanguageBottomSheetOpened) {
        LanguageBottomSheet(
            selectedLanguage = viewModel.formState.currentLanguage,
            onCancelClick = {
                viewModel.onEvent(ProfileEvent.IsChangeLanguageBottomSheetOpened(false))
            },
            onLanguageSelected = { selectedLanguage ->
                viewModel.onEvent(ProfileEvent.OnLanguageChanged(selectedLanguage))
                viewModel.onEvent(ProfileEvent.IsChangeLanguageBottomSheetOpened(false))
                changeLanguage(context, selectedLanguage)
            }
        )
    }

    if (viewModel.formState.isLogeOutBottomSheetOpened) {
        LogoutBottomSheet(
            onLogoutClick = {
                viewModel.onEvent(ProfileEvent.Logout)
            },
            onCancelClick = {
                viewModel.onEvent(ProfileEvent.IsLogeOutBottomSheetOpened(false))
            },
            isLoading = logoutState is DataState.Loading
        )
    }

    if (viewModel.formState.isDeleteAccountDialogOpened) {
        DeleteAccountDialog(
            showDialog = viewModel.formState.isDeleteAccountDialogOpened,
            onDismiss = {
                viewModel.onEvent(ProfileEvent.IsDeleteAccountDialogOpened(false))
            },
            onDelete = {
                viewModel.onEvent(ProfileEvent.DeleteAccount)
            }
        )
    }

    LaunchedEffect(deleteAccountState) {
        when (deleteAccountState) {
            is DataState.Success -> {
                navController.navigate(AppScreen.OnBoardingScreen.route)
            }

            is DataState.Failure -> {
                snackbarHostState.showSnackbar(
                    message = deleteAccountState.message ?: "Unknown error",
                    withDismissAction = true
                )
            }

            else -> {

            }
        }
    }
    LaunchedEffect(logoutState) {
        when (logoutState) {
            is DataState.Success -> {
                AppPreferences.logout()
                navController.navigate(AppScreen.OnBoardingScreen.route)
            }

            is DataState.Failure -> {
                snackbarHostState.showSnackbar(
                    message = logoutState.message ?: "Unknown error",
                    withDismissAction = true
                )
            }

            else -> {

            }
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
    viewModel: ProfileViewModel

) {
    val context = LocalContext.current

    val shareMessage =
        (stringResource(id = R.string.strShareAppText) + "\n" + Constants.APP_LINK).trimIndent()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = AppMargin.dim16)
    )
    {
        item {
            Spacer(modifier = Modifier.height(AppMargin.dim32))
            Text(
                text = stringResource(id = R.string.strProfile),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // User Info Section
        item {
            UserInfoHeader(
                user = AppPreferences.getCurrentUser(),
                onEditClicked = { navController.navigate(AppScreen.PersonalInfoScreen.route) }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section 1
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column {
                    ProfileMenuItem(
                        painterResource(id = R.drawable.ic_personal_icon),
                        stringResource(id = R.string.strPersonalInfo),
                        onClick = {
                            navController.navigate(AppScreen.PersonalInfoScreen.route)
                        }
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        thickness = 1.dp,
                        color = softWhiteColor
                    )
                    ProfileMenuItem(
                        painterResource(id = R.drawable.ic_register_store_icon),
                        stringResource(id = R.string.strRegisteredShop),
                        onClick = {
                            navController.navigate(AppScreen.RegisteredShopScreen.route)
                        })

                }
            }
            Spacer(modifier = Modifier.height(AppMargin.dim16))
        }

        // Section 2
        item {
            Card(
                shape = RoundedCornerShape(AppCornerShape.corner16),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column {
                    ProfileMenuItem(
                        icon = painterResource(id = R.drawable.ic_notification_icon),
                        title = stringResource(R.string.strNotifications),
                        trailingContent = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (viewModel.formState.unReadNotificationsCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(
                                                color = colorPrimary,
                                                shape = CircleShape
                                            )
                                            .padding(
                                                horizontal = AppMargin.dim10,
                                                vertical = AppMargin.dim2
                                            )
                                    ) {
                                        Text(
                                            text = viewModel.formState.unReadNotificationsCount.toString(),
                                            style = MaterialTheme.typography.titleLarge,
                                            color = colorWhite,
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(AppMargin.dim8))
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = null,
                                    tint = Color(0xFFD1D1D1),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        },
                        onClick = {
                            navController.navigate(AppScreen.NotificationsScreen.route)
                        },
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        thickness = 1.dp,
                        color = softWhiteColor
                    )
//                    ProfileMenuItem(
//                        painterResource(id = R.drawable.ic_discount_icon),
//                        stringResource(id = R.string.strCoupons),
//                        onClick = {
////                            onEvent(ProfileEvent.CouponsClicked)
//                        })
//                    HorizontalDivider(
//                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
//                        thickness = 1.dp,
//                        color = colorDivider
//                    )
                    ProfileMenuItem(
                        painterResource(id = app.rofoof.R.drawable.ic_view_icon),
                        stringResource(id = R.string.strRecentViewed),
                        onClick = {
                            navController.navigate(AppScreen.RecentViewedScreen.route)
                        })
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Section 3
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column {
                    ProfileMenuItem(
                        painterResource(id = app.rofoof.R.drawable.ic_language_icon),
                        stringResource(id = R.string.strLanguage),
                        onClick = {
                            viewModel.onEvent(ProfileEvent.IsChangeLanguageBottomSheetOpened(true))
                        },
                        subtitle = if (viewModel.formState.currentLanguage == "ar") "العربية" else "English"
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        thickness = 1.dp,
                        color = softWhiteColor,
                    )
                    ProfileMenuItem(
                        painterResource(id = app.rofoof.R.drawable.ic_terms_icon),
                        stringResource(id = R.string.strTermsAndConditions),
                        onClick = {
                            navController.navigate(AppScreen.TermsScreen.route)
                        })
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        thickness = 1.dp,
                        color = softWhiteColor
                    )
                    ProfileMenuItem(
                        painterResource(id = app.rofoof.R.drawable.ic_support_icon),
                        stringResource(id = R.string.strSupport),
                        onClick = {
                            navController.navigate(AppScreen.SupportScreen.route)
                        })
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        thickness = 1.dp,
                        color = softWhiteColor
                    )
                    ProfileMenuItem(
                        painterResource(id = app.rofoof.R.drawable.ic_smart_phone_icon),
                        stringResource(id = R.string.strAboutRfoof),
                        onClick = {
                            navController.navigate(AppScreen.AboutScreen.route)
                        })
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        thickness = 1.dp,
                        color = softWhiteColor
                    )
                    ProfileMenuItem(
                        painterResource(id = R.drawable.ic_star_icon),
                        stringResource(id = R.string.strRateApp),
                        onClick = {
                            context.rateApp()
                        })
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        thickness = 1.dp,
                        color = softWhiteColor
                    )
                    ProfileMenuItem(
                        painterResource(id = R.drawable.ic_share_icon),
                        stringResource(id = R.string.strShareApp),
                        onClick = {
                            context.shareText(shareMessage)
                        })
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        thickness = 1.dp,
                        color = softWhiteColor
                    )
//                    ProfileMenuItem(
//                        icon = painterResource(id = R.drawable.ic_globe_icon),
//                        title = stringResource(id = R.string.strDeleteAccount),
//                        titleColor = Color(0xFFD32F2F),
//                        iconColor = Color(0xFFD32F2F),
//                        onClick = {
//
//                            viewModel.onEvent(ProfileEvent.IsDeleteAccountDialogOpened(true))
//
//                        })
//                    HorizontalDivider(
//                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
//                        thickness = 1.dp,
//                        color = softWhiteColor
//                    )
                    ProfileMenuItem(
                        icon = painterResource(id = R.drawable.ic_logout_icon),
                        title = stringResource(id = R.string.strLogout),
                        titleColor = Color(0xFFD32F2F),
                        iconColor = Color(0xFFD32F2F),
                        onClick = {
                            viewModel.onEvent(ProfileEvent.IsLogeOutBottomSheetOpened(true))
                        })
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
        item {
            Spacer(modifier = Modifier.height(AppMargin.dim80))
        }
    }

}

