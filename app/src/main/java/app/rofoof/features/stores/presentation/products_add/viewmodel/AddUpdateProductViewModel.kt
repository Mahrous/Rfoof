package app.rofoof.features.stores.presentation.products_add.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.R
import app.rofoof.core.app.UiText
import app.rofoof.core.common.DataState
import app.rofoof.features.auth.domain.usecase.ValidateAnyFieldUseCase
import app.rofoof.features.categories.domain.model.Categories
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.categories.domain.usecase.CategoryUseCase
import app.rofoof.features.stores.domain.model.AddAndUpdateProductRequest
import app.rofoof.features.stores.domain.model.Product
import app.rofoof.features.stores.domain.usecase.AddProductUseCase
import app.rofoof.features.stores.domain.usecase.DeleteProductUseCase
import app.rofoof.features.stores.domain.usecase.GetProductUseCase
import app.rofoof.features.stores.domain.usecase.UpdateProductUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

@HiltViewModel
class AddUpdateProductViewModel @Inject constructor(
    private val addProductUseCase: AddProductUseCase,
    private val updateProductUseCase: UpdateProductUseCase,
    private val getProductUseCase: GetProductUseCase,
    private val deleteProductUseCase: DeleteProductUseCase,
    private val validateAnyFieldUseCase: ValidateAnyFieldUseCase,
    private val categoryUseCase: CategoryUseCase,


    ) : ViewModel() {


    var formState by mutableStateOf(AddAndUpdateProductState())

    private val _addAndUpdateProductState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addAndUpdateProductState: State<DataState<Unit>> = _addAndUpdateProductState

    private val _categoryState = mutableStateOf<DataState<Categories>>(DataState.Init)
    var categories: List<Category> = emptyList()


    private val _productState = mutableStateOf<DataState<Product>>(DataState.Init)


    init {
        onEvent(AddAndUpdateEvent.GetCategories)
    }

    fun onEvent(event: AddAndUpdateEvent) {
        viewModelScope.launch {
            when (event) {

                is AddAndUpdateEvent.ChangeOriginalPrice -> {
                    formState = formState.copy(originalPrice = event.originalPrice)
                    validateOriginalPrice()
                }

                is AddAndUpdateEvent.GetCategories -> {
                    getCategories()
                }

                is AddAndUpdateEvent.ChangeCategory -> {
                    formState = formState.copy(
                        categoryId = event.categoryId,
                        categoryName = event.categoryName
                    )

                    validateCategories()
                }

                is AddAndUpdateEvent.IsCategoryDialogVisible -> {
                    formState =
                        formState.copy(isCategoryDialogVisible = event.isCategoryDialogVisible)
                }


                is AddAndUpdateEvent.ChangeNameEn -> {
                    formState = formState.copy(nameEn = event.nameEn)
                    validateNameEn()
                }

                is AddAndUpdateEvent.ChangeIsFeatured -> {
                    formState = formState.copy(isFeatured = event.isFeatured)
                }

                is AddAndUpdateEvent.ChangePrice -> {
                    formState = formState.copy(price = event.price)
                    validatePrice()
                }

                is AddAndUpdateEvent.ChangeDiscountPercent -> {
                    formState = formState.copy(discountPercent = event.discountPercent)
                    validateDiscountPercent()
                }

                is AddAndUpdateEvent.ChangeDescriptionEn -> {
                    formState = formState.copy(descriptionEn = event.descriptionEn)
                    validateDescriptionEn()
                }

                is AddAndUpdateEvent.ChangeDescriptionAr -> {
                    formState = formState.copy(descriptionAr = event.descriptionAr)
                    validateDescriptionAr()
                }

                is AddAndUpdateEvent.ChangeNameAr -> {
                    formState = formState.copy(nameAr = event.nameAr)
                    validateNameAr()
                }


                AddAndUpdateEvent.AddProduct -> {

                    if (validateForm()) {
                        addProduct()

                    }
                }


                AddAndUpdateEvent.UpdateProduct -> {
                    if (validateForm()) {
                        updateProduct()
                    }
                }


                is AddAndUpdateEvent.LogoChanged -> {
                    val filePart = uploadPhoto(event.logo!!)
                    formState = formState.copy(logo = filePart)
                }

                is AddAndUpdateEvent.SetShopID -> {
                    formState = formState.copy(shopId = event.shopId)

                }


                is AddAndUpdateEvent.DeleteProduct -> {
                    deleteProduct()
                }

                is AddAndUpdateEvent.GetProduct -> {
                    getProduct()
                }

                is AddAndUpdateEvent.ChangeProductId -> {
                    formState = formState.copy(productId = event.productId)
                    getProduct()
                }
            }
        }
    }


    private suspend fun getCategories() {
        categoryUseCase.execute(Unit).collect { result ->

            _categoryState.value = result

            if (result is DataState.Success) {
                categories = result.data.results
                if (formState.categoryId != 0) {
                    val category = categories.find { it.id == formState.categoryId }
                    formState = formState.copy(categoryName = category?.name ?: "i am mahrous")
                }

            }
        }
    }

    private suspend fun getProduct() {
        getProductUseCase.execute(formState.productId).collect { result ->

            _productState.value = result

            if (result is DataState.Success) {

                formState = formState.copy(
                    isFeatured = result.data.isFeatured,
                    categoryId = result.data.category,
                    nameEn = result.data.nameEn,
                    price = result.data.price,
                    discountPercent = result.data.discountPercent.toString(),
                    descriptionEn = result.data.descriptionEn,
                    descriptionAr = result.data.descriptionAr,
                    nameAr = result.data.nameAr,
                    logoUrl = result.data.image,
                    shopId = result.data.store.toString(),
                    originalPrice = result.data.originalPrice,
                    productId = result.data.id.toString(),
                )
                if (categories.isNotEmpty()) {
                    val category = categories.find { it.id == formState.categoryId }
                    formState = formState.copy(categoryName = category?.name ?: "i am toto")
                }

            }
        }
    }


    private suspend fun addProduct() {
        val request = AddAndUpdateProductRequest(
            isFeatured = formState.isFeatured,
            category = formState.categoryId,
            nameEn = formState.nameEn,
            price = formState.price,
            discountPercent = formState.discountPercent,
            descriptionEn = formState.descriptionEn,
            descriptionAr = formState.descriptionAr,
            nameAr = formState.nameAr,
            logo = formState.logo,
            store = formState.shopId,
            originalPrice = formState.originalPrice,
            id = formState.productId,
        )
        addProductUseCase.execute(request).collect {
            _addAndUpdateProductState.value = it
        }

    }

    private suspend fun deleteProduct() {
        deleteProductUseCase.execute(formState.productId).collect {
            _addAndUpdateProductState.value = it
        }

    }

    private suspend fun updateProduct() {
        val request = AddAndUpdateProductRequest(
            isFeatured = formState.isFeatured,
            category = formState.categoryId,
            nameEn = formState.nameEn,
            price = formState.price,
            discountPercent = formState.discountPercent,
            descriptionEn = formState.descriptionEn,
            descriptionAr = formState.descriptionAr,
            nameAr = formState.nameAr,
            logo = formState.logo,
            store = formState.shopId,
            originalPrice = formState.originalPrice,
            id = formState.productId,
        )
        updateProductUseCase.execute(request).collect {
            _addAndUpdateProductState.value = it
        }


    }

//Validation

    private suspend fun validateForm(): Boolean {


        val categoriesValid = validateCategories()
        val nameEnValid = validateNameEn()
        val priceValid = validatePrice()
        val originalPriceValid = validateOriginalPrice()
        val discountPercentValid = validateDiscountPercent()


        val descriptionEnValid = validateDescriptionEn()
        val descriptionArValid = validateDescriptionAr()
        val nameArValid = validateNameAr()


        return categoriesValid && nameEnValid && priceValid
                && originalPriceValid && discountPercentValid
                && descriptionEnValid && descriptionArValid
                && nameArValid
    }

    private suspend fun validateCategories(): Boolean {
        val isValid = formState.categoryId != 0

        formState = formState.copy(
            categoriesError = if (isValid) null else UiText.StringResource(R.string.strTheFieldCanNotBeBlank)
        )

        return isValid
    }

    private suspend fun validateNameEn(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.nameEn)
        formState = formState.copy(nameEnError = result.errorMessage)
        return result.successful
    }

    private suspend fun validatePrice(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.price)
        formState = formState.copy(priceError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateOriginalPrice(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.originalPrice)
        formState = formState.copy(originalPriceError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateDiscountPercent(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.discountPercent)
        formState = formState.copy(discountPercentError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateDescriptionEn(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.descriptionEn)
        formState = formState.copy(descriptionEnError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateDescriptionAr(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.descriptionAr)
        formState = formState.copy(descriptionArError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateNameAr(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.nameAr)
        formState = formState.copy(nameArError = result.errorMessage)
        return result.successful
    }

    private fun uploadPhoto(image: File): MultipartBody.Part {
        val requestOrderImageFile =
            image.asRequestBody("multipart/form-data".toMediaTypeOrNull())
        val filePartOrderImage = MultipartBody.Part.createFormData(
            "image",
            image.name,
            requestOrderImageFile
        )

        return filePartOrderImage
    }

}

sealed class AddAndUpdateEvent {
    data class IsCategoryDialogVisible(val isCategoryDialogVisible: Boolean) : AddAndUpdateEvent()
    data class ChangeCategory(val categoryId: Int, val categoryName: String) : AddAndUpdateEvent()
    data class ChangeNameEn(val nameEn: String) : AddAndUpdateEvent()
    data class ChangeIsFeatured(val isFeatured: Boolean) : AddAndUpdateEvent()
    data class ChangePrice(val price: String) : AddAndUpdateEvent()
    data class ChangeDiscountPercent(val discountPercent: String) : AddAndUpdateEvent()
    data class ChangeDescriptionEn(val descriptionEn: String) : AddAndUpdateEvent()
    data class ChangeDescriptionAr(val descriptionAr: String) : AddAndUpdateEvent()
    data class ChangeNameAr(val nameAr: String) : AddAndUpdateEvent()
    data class ChangeOriginalPrice(val originalPrice: String) : AddAndUpdateEvent()
    data class LogoChanged(val logo: File?) : AddAndUpdateEvent()
    data class SetShopID(val shopId: String) : AddAndUpdateEvent()
    data class ChangeProductId(val productId: String) : AddAndUpdateEvent()


    object AddProduct : AddAndUpdateEvent()
    object UpdateProduct : AddAndUpdateEvent()
    object DeleteProduct : AddAndUpdateEvent()
    object GetProduct : AddAndUpdateEvent()
    object GetCategories : AddAndUpdateEvent()


}


data class AddAndUpdateProductState(
    val productId: String = "",
    val shopId: String = "",
    val isFeatured: Boolean = false,
    val categoryId: Int = 0,
    val categoryName: String = "",
    val categoriesError: UiText? = null,
    val nameEn: String = "",
    val nameEnError: UiText? = null,
    val originalPrice: String = "",
    val originalPriceError: UiText? = null,
    val price: String = "",
    val priceError: UiText? = null,
    val discountPercent: String = "0",
    val discountPercentError: UiText? = null,
    val descriptionEn: String = "",
    val descriptionEnError: UiText? = null,
    val descriptionAr: String = "",
    val descriptionArError: UiText? = null,
    val nameAr: String = "",
    val nameArError: UiText? = null,
    val isCategoryDialogVisible: Boolean = false,
    val logo: MultipartBody.Part? = null,
    val logoUrl: String? = null,

    )

