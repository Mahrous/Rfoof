package app.rofoof.features.stores.data.request

import com.google.gson.annotations.SerializedName
import okhttp3.MultipartBody

data class AddAndUpdateProductRequestDto(
    @SerializedName("id")
    val id: String?,

    @SerializedName("description_ar")
    val descriptionAr: String,

    @SerializedName("category")
    val category: Int,

    @SerializedName("price")
    val price: String,

    @SerializedName("store")
    val store: String,

    @SerializedName("discount_percent")
    val discountPercent: String,

    @SerializedName("original_price")
    val originalPrice: String,

    @SerializedName("name_en")
    val nameEn: String,

    @SerializedName("is_featured")
    val isFeatured: Boolean,

    @SerializedName("description_en")
    val descriptionEn: String,

    @SerializedName("name_ar")
    val nameAr: String,

    val logo: MultipartBody.Part? = null
)