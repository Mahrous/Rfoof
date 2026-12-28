package app.rofoof.features.stores.domain.model

import okhttp3.MultipartBody

data class AddAndUpdateStoreRequest(
    val id: String? = null,
    val storeId: String? = null ,
    val branchId: String? = null,
    val isInStore: Boolean,
    val screenName: String,
    val isOnline: Boolean,
    val categories: List<Int>,
    val nameEn: String,
    val instagramLink: String,
    val localDeliveryDays: Int,
    val intlDeliveryDays: Int,
    val deeplink: String,
    val descriptionEn: String,
    val descriptionAr: String,
    val nameAr: String,
    val whatsappLink: String,
    val logo: MultipartBody.Part? = null,
    val cover: MultipartBody.Part? = null
)