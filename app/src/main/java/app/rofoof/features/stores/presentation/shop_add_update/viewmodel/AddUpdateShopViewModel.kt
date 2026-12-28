package app.rofoof.features.stores.presentation.shop_add_update.viewmodel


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
import app.rofoof.features.stores.domain.model.AddAndUpdateStoreRequest
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.usecase.CreateStoresUseCase
import app.rofoof.features.stores.domain.usecase.DeleteStoreUseCase
import app.rofoof.features.stores.domain.usecase.GetStoreDetailsUseCase
import app.rofoof.features.stores.domain.usecase.UpdateStoresUseCase
import app.rofoof.features.stores.presentation.shop_details.viewmodel.ShopDetailsEvent

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

@HiltViewModel
class AddUpdateShopViewModel @Inject constructor(
    private val createStoresUseCase: CreateStoresUseCase,
    private val updateStoresUseCase: UpdateStoresUseCase,
    private val validateAnyFieldUseCase: ValidateAnyFieldUseCase,
    private val categoryUseCase: CategoryUseCase,
    private val storeDetailsUseCase: GetStoreDetailsUseCase,
    private val deleteStoreUseCase: DeleteStoreUseCase,

    ) : ViewModel() {


    var formState by mutableStateOf(AddShopState())

    private val _createStoreState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val createStoreState: State<DataState<Unit>> = _createStoreState

    private val _deleteShopState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val deleteShopState: State<DataState<Unit>> = _deleteShopState

    private val _categoryState = mutableStateOf<DataState<Categories>>(DataState.Init)
    private val _shopDetailsState = mutableStateOf<DataState<Store>>(DataState.Init)


    var categories: List<Category> = emptyList()


    init {
        onEvent(AddShopEvent.GetCategories)
    }

    fun onEvent(event: AddShopEvent) {
        viewModelScope.launch {
            when (event) {

                is AddShopEvent.ChangeIsInStore -> {
                    formState = formState.copy(isInStore = event.isInStore)
                }

                is AddShopEvent.ChangeScreenName -> {
                    formState = formState.copy(screenName = event.screenName)
                    validateScreenName()
                }

                is AddShopEvent.ChangeIsOnline -> {
                    formState = formState.copy(isOnline = event.isOnline)
                }

                is AddShopEvent.GetCategories -> {
                    getCategories()
                }

                is AddShopEvent.ChangeCategories -> {
                    val categories = formState.categories.toMutableList()

                    if (event.categoryId in categories) {
                        categories.remove(event.categoryId)
                    } else {
                        categories.add(event.categoryId)
                    }

                    formState = formState.copy(categories = categories)

                    validateCategories()
                }

                is AddShopEvent.IsCategoryDialogVisible -> {
                    formState =
                        formState.copy(isCategoryDialogVisible = event.isCategoryDialogVisible)
                }


                is AddShopEvent.ChangeNameEn -> {
                    formState = formState.copy(nameEn = event.nameEn)
                    validateNameEn()
                }

                is AddShopEvent.ChangeInstagramLink -> {
                    formState = formState.copy(instagramLink = event.instagramLink)
                    validateInstagramLink()
                }

                is AddShopEvent.ChangeLocalDeliveryDays -> {
                    formState = formState.copy(localDeliveryDays = event.localDeliveryDays)
                    validateLocalDeliveryDays()
                }

                is AddShopEvent.ChangeIntlDeliveryDays -> {
                    formState = formState.copy(intlDeliveryDays = event.intlDeliveryDays)
                    validateIntlDeliveryDays()
                }

                is AddShopEvent.ChangeDeeplink -> {
                    formState = formState.copy(deeplink = event.deeplink)
                    validateDeeplink()
                }

                is AddShopEvent.ChangeDescriptionEn -> {
                    formState = formState.copy(descriptionEn = event.descriptionEn)
                    validateDescriptionEn()
                }

                is AddShopEvent.ChangeDescriptionAr -> {
                    formState = formState.copy(descriptionAr = event.descriptionAr)
                    validateDescriptionAr()
                }

                is AddShopEvent.ChangeNameAr -> {
                    formState = formState.copy(nameAr = event.nameAr)
                    validateNameAr()
                }

                is AddShopEvent.ChangeWhatsappLink -> {
                    formState = formState.copy(whatsappLink = event.whatsappLink)
                    validateWhatsappLink()
                }


                AddShopEvent.CreateStore -> {

                        if (validateForm()) {
                            createStore()

                    }
                }
                AddShopEvent.DeleteStore -> {
                    deleteStore()
                }

                is AddShopEvent.CoverChanged -> {
                    val filePart = uploadPhoto(event.cover!!, "cover")
                    formState = formState.copy(cover = filePart)
                }

                is AddShopEvent.LogoChanged -> {
                    val filePart = uploadPhoto(event.logo!!, "logo")
                    formState = formState.copy(logo = filePart)
                }

                is AddShopEvent.SetShopID -> {
                    formState = formState.copy(shopId = event.shopId)
                    getShopDetails()
                } is AddShopEvent.UpdateStore -> {
                    viewModelScope.launch {
                        if (validateForm()) {
                            updateStore()
                        }
                    }
                }

            }
        }
    }

    private suspend fun deleteStore() {
        deleteStoreUseCase.execute(formState.shopId).collect {
            _deleteShopState.value = it
        }
    }


    private suspend fun getShopDetails() {
        storeDetailsUseCase.execute(formState.shopId).collect {
            _shopDetailsState.value = it
            if (it is DataState.Success) {
                formState = formState.copy(nameEn = it.data.name ?: "")
                formState = formState.copy(nameAr = it.data.nameAr ?: "")
                formState = formState.copy(descriptionEn = it.data.descriptionEn ?: "")
                formState = formState.copy(descriptionAr = it.data.descriptionAr ?: "")
                formState = formState.copy(instagramLink = it.data.instagramLink ?: "")
                formState = formState.copy(whatsappLink = it.data.whatsappLink ?: "")
                formState = formState.copy(logoUrl = it.data.logo ?: "")
                formState = formState.copy(coverUrl = it.data.cover ?: "")
                formState = formState.copy(deeplink = it.data.deeplink ?: "")
                formState = formState.copy(screenName = it.data.screenName ?: "")
                formState = formState.copy(intlDeliveryDays = 1.toString())
                formState = formState.copy(localDeliveryDays = 1.toString())
                formState = formState.copy(isOnline = it.data.isOnline ?: false)
                formState = formState.copy(isInStore = it.data.isInStore ?: false)
                categories = it.data.categories
                formState = formState.copy(categories = it.data.categories.map { result ->
                    result.id
                })
            }
        }
    }

    private suspend fun getCategories() {
        categoryUseCase.execute(Unit).collect { result ->

            _categoryState.value = result

            if (result is DataState.Success) {
                categories = result.data.results
            }
        }
    }

    private fun uploadPhoto(image: File, name: String): MultipartBody.Part {
        val requestOrderImageFile =
            image.asRequestBody("multipart/form-data".toMediaTypeOrNull())
        val filePartOrderImage = MultipartBody.Part.createFormData(
            name,
            image.name,
            requestOrderImageFile
        )

        return filePartOrderImage
    }

    private suspend fun createStore() {
        val request = AddAndUpdateStoreRequest(
            isInStore = formState.isInStore,
            screenName = formState.screenName,
            isOnline = formState.isOnline,
            categories = formState.categories,
            nameEn = formState.nameEn,
            instagramLink = formState.instagramLink,
            localDeliveryDays = formState.localDeliveryDays.toIntOrNull() ?: 0,
            intlDeliveryDays = formState.intlDeliveryDays.toIntOrNull() ?: 0,
            deeplink = formState.deeplink,
            descriptionEn = formState.descriptionEn,
            descriptionAr = formState.descriptionAr,
            nameAr = formState.nameAr,
            whatsappLink = formState.whatsappLink,
            logo = formState.logo,
            cover = formState.cover
        )

        createStoresUseCase.execute(request).collect {
            _createStoreState.value = it
        }


    }

    private suspend fun updateStore() {
        val request = AddAndUpdateStoreRequest(
            id = formState.shopId,
            isInStore = formState.isInStore,
            screenName = formState.screenName,
            isOnline = formState.isOnline,
            categories = formState.categories,
            nameEn = formState.nameEn,
            instagramLink = formState.instagramLink,
            localDeliveryDays = formState.localDeliveryDays.toIntOrNull() ?: 0,
            intlDeliveryDays = formState.intlDeliveryDays.toIntOrNull() ?: 0,
            deeplink = formState.deeplink,
            descriptionEn = formState.descriptionEn,
            descriptionAr = formState.descriptionAr,
            nameAr = formState.nameAr,
            whatsappLink = formState.whatsappLink,
            logo = formState.logo,
            cover = formState.cover
        )

        updateStoresUseCase.execute(request).collect {
            _createStoreState.value = it
        }


    }

    private suspend fun validateForm(): Boolean {
        val screenNameValid = validateScreenName()
        val isOnlineValid = validateStoreType()
        val categoriesValid = validateCategories()
        val nameEnValid = validateNameEn()
        val instagramLinkValid = validateInstagramLink()
        val localDeliveryDaysValid = validateLocalDeliveryDays()
        val intlDeliveryDaysValid = validateIntlDeliveryDays()
        val deeplinkValid = validateDeeplink()
        val descriptionEnValid = validateDescriptionEn()
        val descriptionArValid = validateDescriptionAr()
        val nameArValid = validateNameAr()
        val whatsappLinkValid = validateWhatsappLink()

        return screenNameValid && isOnlineValid && categoriesValid &&
                nameEnValid && instagramLinkValid && localDeliveryDaysValid &&
                intlDeliveryDaysValid && deeplinkValid && descriptionEnValid &&
                descriptionArValid && nameArValid && whatsappLinkValid
    }


    private suspend fun validateScreenName(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.screenName)
        formState = formState.copy(screenNameError = result.errorMessage)
        return result.successful
    }

    private fun validateStoreType(): Boolean {
        val isValid = formState.isInStore || formState.isOnline

        val error = if (isValid) {
            null
        } else {
            UiText.StringResource(R.string.strRequiredField)
        }

        formState = formState.copy(
            isInStoreError = error,
            isOnlineError = error
        )

        return isValid
    }

    private suspend fun validateCategories(): Boolean {
        val isValid = formState.categories.isNotEmpty()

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

    private suspend fun validateInstagramLink(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.instagramLink)
        formState = formState.copy(instagramLinkError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateLocalDeliveryDays(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.localDeliveryDays)
        formState = formState.copy(localDeliveryDaysError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateIntlDeliveryDays(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.intlDeliveryDays)
        formState = formState.copy(intlDeliveryDaysError = result.errorMessage)
        return result.successful
    }

    private suspend fun validateDeeplink(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.deeplink)
        formState = formState.copy(deeplinkError = result.errorMessage)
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

    private suspend fun validateWhatsappLink(): Boolean {
        val result = validateAnyFieldUseCase.execute(formState.whatsappLink)
        formState = formState.copy(whatsappLinkError = result.errorMessage)
        return result.successful
    }


}

sealed class AddShopEvent {
    data class IsCategoryDialogVisible(val isCategoryDialogVisible: Boolean) : AddShopEvent()
    data class ChangeCategories(val categoryId: Int) : AddShopEvent()
    data class ChangeIsInStore(val isInStore: Boolean) : AddShopEvent()
    data class ChangeScreenName(val screenName: String) : AddShopEvent()
    data class ChangeIsOnline(val isOnline: Boolean) : AddShopEvent()
    data class ChangeNameEn(val nameEn: String) : AddShopEvent()
    data class ChangeInstagramLink(val instagramLink: String) : AddShopEvent()
    data class ChangeLocalDeliveryDays(val localDeliveryDays: String) : AddShopEvent()
    data class ChangeIntlDeliveryDays(val intlDeliveryDays: String) : AddShopEvent()
    data class ChangeDeeplink(val deeplink: String) : AddShopEvent()
    data class ChangeDescriptionEn(val descriptionEn: String) : AddShopEvent()
    data class ChangeDescriptionAr(val descriptionAr: String) : AddShopEvent()
    data class ChangeNameAr(val nameAr: String) : AddShopEvent()
    data class ChangeWhatsappLink(val whatsappLink: String) : AddShopEvent()
    object CreateStore : AddShopEvent()
    object UpdateStore : AddShopEvent()
    object GetCategories : AddShopEvent()
    data class LogoChanged(val logo: File?) : AddShopEvent()
    data class CoverChanged(val cover: File?) : AddShopEvent()
    data class SetShopID(val shopId: String) : AddShopEvent()
    object DeleteStore : AddShopEvent()


}


data class AddShopState(
    val shopId: String = "",
    val isInStore: Boolean = false,
    val isInStoreError: UiText? = null,
    val screenName: String = "",
    val screenNameError: UiText? = null,
    val isOnline: Boolean = false,
    val isOnlineError: UiText? = null,
    val categories: List<Int> = emptyList(),
    val categoriesError: UiText? = null,
    val nameEn: String = "",
    val nameEnError: UiText? = null,
    val instagramLink: String = "",
    val instagramLinkError: UiText? = null,
    val localDeliveryDays: String = "",
    val localDeliveryDaysError: UiText? = null,
    val intlDeliveryDays: String = "",
    val intlDeliveryDaysError: UiText? = null,
    val deeplink: String = "",
    val deeplinkError: UiText? = null,
    val descriptionEn: String = "",
    val descriptionEnError: UiText? = null,
    val descriptionAr: String = "",
    val descriptionArError: UiText? = null,
    val nameAr: String = "",
    val nameArError: UiText? = null,
    val whatsappLink: String = "",
    val whatsappLinkError: UiText? = null,
    val isCategoryDialogVisible: Boolean = false,
    val logo: MultipartBody.Part? = null,
    val cover: MultipartBody.Part? = null,
    val logoUrl: String? = null,
    val coverUrl: String? = null,

    )

