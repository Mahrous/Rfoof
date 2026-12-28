package app.rofoof.features.stores.data.request

import com.google.gson.annotations.SerializedName
import okhttp3.MultipartBody

data class AddAndUpdateStoreRequestDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("is_in_store") val isInStore: Boolean,
    @SerializedName("screen_name") val screenName: String,
    @SerializedName("is_online") val isOnline: Boolean,
    @SerializedName("categories") val categories: List<Int>,
    @SerializedName("name_en") val nameEn: String,
    @SerializedName("instagram_link") val instagramLink: String,
    @SerializedName("local_delivery_days") val localDeliveryDays: Int,
    @SerializedName("intl_delivery_days") val intlDeliveryDays: Int,
    @SerializedName("deeplink") val deeplink: String,
    @SerializedName("description_en") val descriptionEn: String,
    @SerializedName("description_ar") val descriptionAr: String,
    @SerializedName("name_ar") val nameAr: String,
    @SerializedName("whatsapp_link") val whatsappLink: String,
    val logo: MultipartBody.Part? = null,
    val cover: MultipartBody.Part? = null
)
