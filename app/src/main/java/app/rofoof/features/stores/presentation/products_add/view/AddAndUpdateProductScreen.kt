package app.rofoof.features.stores.presentation.products_add.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.theme.AppMargin
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.common.FileUtil
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.component.image.UploadImage
import app.rofoof.core.component.textfield.CustomTextFieldWithTitle
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.AppText
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.stores.presentation.products_add.viewmodel.AddAndUpdateEvent
import app.rofoof.features.stores.presentation.products_add.viewmodel.AddUpdateProductViewModel
import app.rofoof.features.stores.presentation.shop_add_update.component.CategoryDialog


@Composable
fun AddAndUpdateProductScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    productId: String = "0",
    shopId: String = "0",
    viewModel: AddUpdateProductViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    val createShopState = viewModel.addAndUpdateProductState.value
    if (viewModel.formState.isCategoryDialogVisible) {
        CategoryDialog(
            categories = viewModel.categories,
            selectedCategories = viewModel.formState.categoryId,
            onCategorySelected = { categoryId, categoryName ->
                viewModel.onEvent(
                    AddAndUpdateEvent.ChangeCategory(categoryId , categoryName)
                )
            },
            onDismiss = {
                viewModel.onEvent(AddAndUpdateEvent.IsCategoryDialogVisible(isCategoryDialogVisible = false))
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
                if (productId != "0") {
                    viewModel.onEvent(AddAndUpdateEvent.ChangeProductId(productId))

                }
                viewModel.onEvent(AddAndUpdateEvent.SetShopID(shopId))
            }


            else -> {}

        }
    }


    Content(
        navController = navController,
        viewModel = viewModel,
        productId = productId

        )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: AddUpdateProductViewModel,
    productId: String
) {
    val context = LocalContext.current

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
                    title = stringResource(id =
                        if (productId == "0")
                        R.string.strAddProduct
                        else
                        R.string.strUpdateProduct

                    ),
                    onBackClick = {
                        navController.popBackStack()
                    },
                    withTrailingView = /*productId != "0"*/ false,
                    trailingView = {
                        IconButton(
                            onClick = {
                                viewModel.onEvent(AddAndUpdateEvent.DeleteProduct)
                            },
                            modifier = Modifier
                                .background(
                                    color = colorWhite,
                                    shape = RoundedCornerShape(AppCornerShape.corner12)
                                )
                                .size(44.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_delete),
                                contentDescription = "Back",
                                modifier = Modifier.size(AppSize.size24),
                            )
                        }
                    }
                )
                Spacer(modifier = Modifier.height(AppMargin.dim24))

                Text(
                    text = stringResource(id = R.string.strProductImage),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = AppText.dim14),
                    fontWeight = FontWeight.W900,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(AppMargin.dim8))

                UploadImage(
                    openSelectImageWayDialog = { uri ->
                        val file = FileUtil.getFile(context, uri)
                        viewModel.onEvent(AddAndUpdateEvent.LogoChanged(file!!))
                    },
                    imgUrl = viewModel.formState.logoUrl,
                )


                Spacer(modifier = Modifier.height(AppMargin.dim16))








                Spacer(modifier = Modifier.height(AppMargin.dim24))


                // Shop Name (English)
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strProductName),
                    onValueChange = {
                        viewModel.onEvent(AddAndUpdateEvent.ChangeNameEn(it))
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
                        viewModel.onEvent(AddAndUpdateEvent.ChangeNameAr(it))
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
                        viewModel.onEvent(AddAndUpdateEvent.ChangeDescriptionEn(it))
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
                        viewModel.onEvent(AddAndUpdateEvent.ChangeDescriptionAr(it))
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


// Categories

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strCategories),
                    onValueChange = {},
                    text = viewModel.formState.categoryName,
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
                            AddAndUpdateEvent.IsCategoryDialogVisible(
                                isCategoryDialogVisible = true
                            )
                        )
                    }
                )





                Spacer(modifier = Modifier.height(AppMargin.dim24))


              CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strPrice),
                    onValueChange = {
                        viewModel.onEvent(AddAndUpdateEvent.ChangePrice(it))
                    },
                    text = viewModel.formState.price,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isRequired = true,
                    isText = true,
                    isNumber = true,
                    singleLine = true,
                    isError = viewModel.formState.priceError != null,
                    errorMessage = viewModel.formState.priceError,
                    hint = stringResource(id = R.string.strPrice)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))

// Instagram Link
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strOriginalPrice),
                    onValueChange = {
                        viewModel.onEvent(AddAndUpdateEvent.ChangeOriginalPrice(it))
                    },
                    text = viewModel.formState.originalPrice,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isNumber = true,
                    isRequired = true,
                    isText = true,
                    singleLine = true,
                    isError = viewModel.formState.originalPriceError != null,
                    errorMessage = viewModel.formState.originalPriceError,
                    hint = stringResource(id = R.string.strOriginalPrice)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))


// Local Delivery Days
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strDiscountPercent),
                    onValueChange = {
                        viewModel.onEvent(
                            AddAndUpdateEvent.ChangeDiscountPercent(it)
                        )
                    },
                    text = viewModel.formState.discountPercent,
                    padding = 0.dp,
                    isPhone = false,
                    isDone = false,
                    isNumber = true,
                    isRequired = true,
                    isText = false,
                    singleLine = true,
                    isError = viewModel.formState.discountPercentError != null,
                    errorMessage = viewModel.formState.discountPercentError,
                    hint = stringResource(id = R.string.strDiscountPercent)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim24))



                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = AppMargin.dim8)
                )
                {
                    Checkbox(
                        modifier = Modifier
                            .padding(AppMargin.dim0)
                            .size(AppSize.size24),
                        checked = viewModel.formState.isFeatured,
                        onCheckedChange = {
                            viewModel.onEvent(AddAndUpdateEvent.ChangeIsFeatured(it))
                        },
                        colors = CheckboxDefaults.colors(
                            checkedColor = colorPrimary,
                            uncheckedColor = Color.LightGray,
                            checkmarkColor = Color.White

                        )
                    )
                    Spacer(modifier = Modifier.width(AppMargin.dim8))
                    Text(
                        text = stringResource(id = R.string.strFeatured),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                }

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
                val verifyState = viewModel.addAndUpdateProductState.value
                if (verifyState is DataState.Loading) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                } else {
                    CustomRectangleButtonWithText(
                        onClick = {
                            if (productId == "0") {
                                viewModel.onEvent(AddAndUpdateEvent.AddProduct)
                            } else {
                                viewModel.onEvent(AddAndUpdateEvent.UpdateProduct)
                            }

                        },
                        stringResource(
                            id =if (productId == "0") R.string.strAddProduct else R.string.strSave
                        ),
                        padding = 0.dp
                    )
                }

            }
        }
    }
}




