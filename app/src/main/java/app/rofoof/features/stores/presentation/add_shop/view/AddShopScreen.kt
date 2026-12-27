package app.rofoof.features.stores.presentation.add_shop.view

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.theme.AppMargin
import app.rofoof.features.stores.presentation.add_shop.viewmodel.AddShopViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.component.textfield.CustomTextFieldWithTitle
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.AppText
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorRed
import app.rofoof.features.auth.presentation.complete_info.viewmodel.CompleteInfoEvent
import app.rofoof.features.stores.presentation.add_shop.component.CategorySelectionDialog
import app.rofoof.features.stores.presentation.add_shop.component.StoreType
import app.rofoof.features.stores.presentation.add_shop.viewmodel.AddShopEvent
import app.rofoof.features.stores.presentation.add_shop.viewmodel.AddShopState

@Composable
fun AddShopScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: AddShopViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    val createShopState = viewModel.createStoreState.value
    if (viewModel.formState.isCategoryDialogVisible) {
        CategorySelectionDialog(
            categories = viewModel.categories,
            selectedCategories = viewModel.formState.categories,
            onCategorySelected = { categoryId ->
                viewModel.onEvent(
                    AddShopEvent.ChangeCategories(categoryId)
                )
            },
            onDismiss = {
                viewModel.onEvent(AddShopEvent.IsCategoryDialogVisible(isCategoryDialogVisible = false))
            }
        )
    }

    LaunchedEffect(createShopState) {
        if (createShopState is DataState.Success) {
            navController.popBackStack()
        }
    }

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
    viewModel: AddShopViewModel
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    )
    {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(
                    backgroundColor
                )
        )
        {

            Column(
                modifier = Modifier
                    .padding(horizontal = AppMargin.dim16)
                    .statusBarsPadding()
            ) {
                Spacer(modifier = Modifier.height(AppMargin.dim16))
                MainAppBar(
                    title = stringResource(id = R.string.strShopInfo),
                    onBackClick = {
                        navController.popBackStack()
                    }
                )


                Spacer(modifier = Modifier.height(AppMargin.dim24))

                Text(
                    text = "Shop Logo",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(AppMargin.dim16))





                Spacer(modifier = Modifier.height(AppMargin.dim16))


                // Shop Name (English)
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strShopName),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeNameEn(it))
                    },
                    text = viewModel.formState.nameEn,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = true,
                    singleLine = true,
                    isError = viewModel.formState.nameEnError != null,
                    errorMessage = viewModel.formState.nameEnError,
                    hint = stringResource(id = R.string.strShopName)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))

// Shop Name (Arabic)
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strShopNameAr),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeNameAr(it))
                    },
                    text = viewModel.formState.nameAr,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = true,
                    singleLine = true,
                    isError = viewModel.formState.nameArError != null,
                    errorMessage = viewModel.formState.nameArError,
                    hint = stringResource(id = R.string.strShopNameAr)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))


// Description English
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strDescriptionEn),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeDescriptionEn(it))
                    },
                    text = viewModel.formState.descriptionEn,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = true,
                    singleLine = false,
                    isError = viewModel.formState.descriptionEnError != null,
                    errorMessage = viewModel.formState.descriptionEnError,
                    hint = stringResource(id = R.string.strDescriptionEn)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))

// Description Arabic
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strDescriptionAr),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeDescriptionAr(it))
                    },
                    text = viewModel.formState.descriptionAr,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = true,
                    singleLine = false,
                    isError = viewModel.formState.descriptionArError != null,
                    errorMessage = viewModel.formState.descriptionArError,
                    hint = stringResource(id = R.string.strDescriptionAr)
                )


                Spacer(modifier = Modifier.height(AppMargin.dim24))


                StoreType(viewModel = viewModel)


                Spacer(modifier = Modifier.height(AppMargin.dim24))


// WhatsApp Link
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strWhatsappLink),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeWhatsappLink(it))
                    },
                    text = viewModel.formState.whatsappLink,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = false,
                    singleLine = true,
                    isError = viewModel.formState.whatsappLinkError != null,
                    errorMessage = viewModel.formState.whatsappLinkError,
                    hint = stringResource(id = R.string.strWhatsappLink)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))

// Instagram Link
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strInstagramLink),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeInstagramLink(it))
                    },
                    text = viewModel.formState.instagramLink,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = false,
                    singleLine = true,
                    isError = viewModel.formState.instagramLinkError != null,
                    errorMessage = viewModel.formState.instagramLinkError,
                    hint = stringResource(id = R.string.strInstagramLink)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))


// Local Delivery Days
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strLocalDeliveryDays),
                    onValueChange = {
                        viewModel.onEvent(
                            AddShopEvent.ChangeLocalDeliveryDays(it)
                        )
                    },
                    text = viewModel.formState.localDeliveryDays,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isNumber = true,
                    isRequired = true,
                    isText = false,
                    singleLine = true,
                    isError = viewModel.formState.localDeliveryDaysError != null,
                    errorMessage = viewModel.formState.localDeliveryDaysError,
                    hint = stringResource(id = R.string.strLocalDeliveryDays)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))

// International Delivery Days
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strIntlDeliveryDays),
                    onValueChange = {
                        viewModel.onEvent(
                            AddShopEvent.ChangeIntlDeliveryDays(it)
                        )
                    },
                    text = viewModel.formState.intlDeliveryDays,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isNumber = true,
                    isRequired = true,
                    isText = false,
                    singleLine = true,
                    isError = viewModel.formState.intlDeliveryDaysError != null,
                    errorMessage = viewModel.formState.intlDeliveryDaysError,
                    hint = stringResource(id = R.string.strIntlDeliveryDays)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))


// Deeplink
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strDeeplink),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeDeeplink(it))
                    },
                    text = viewModel.formState.deeplink,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = false,
                    singleLine = true,
                    isError = viewModel.formState.deeplinkError != null,
                    errorMessage = viewModel.formState.deeplinkError,
                    hint = stringResource(id = R.string.strDeeplink)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))


// Categories

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strCategories),
                    onValueChange = {},
                    text = viewModel.categories
                        .filter { it.id in viewModel.formState.categories }
                        .joinToString(", ") { it.name },
                    padding = 0.dp,
                    isPhone = false,
                    isEnabled = false,
                    isDone = false,
                    isRequired = true,
                    isText = true,
                    singleLine = true,
                    isError = viewModel.formState.categoriesError != null,
                    errorMessage = viewModel.formState.categoriesError,
                    hint = stringResource(id = R.string.strCategories),
                    modifier = Modifier.clickable {
                        viewModel.onEvent(
                            AddShopEvent.IsCategoryDialogVisible(
                                isCategoryDialogVisible = true
                            )
                        )
                    }
                )


                Spacer(modifier = Modifier.height(AppMargin.dim24))


// Screen Name
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strScreenName),
                    onValueChange = {
                        viewModel.onEvent(AddShopEvent.ChangeScreenName(it))
                    },
                    text = viewModel.formState.screenName,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = true,
                    isRequired = true,
                    isText = true,
                    singleLine = true,
                    isError = viewModel.formState.screenNameError != null,
                    errorMessage = viewModel.formState.screenNameError,
                    hint = stringResource(id = R.string.strScreenName)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim80))
                Spacer(modifier = Modifier.height(AppMargin.dim32))


            }

        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(
                    color = backgroundColor
                )
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppMargin.dim16)
            ) {
                val verifyState = viewModel.createStoreState.value
                if (verifyState is DataState.Loading) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                } else {
                    CustomRectangleButtonWithText(
                        onClick = {
                            viewModel.onEvent(AddShopEvent.CreateStore)
                        },
                        stringResource(id = R.string.strSave),
                        padding = 0.dp
                    )
                }

            }
        }
    }
}




