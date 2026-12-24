package app.rofoof.features.home.data.response

import com.google.gson.annotations.SerializedName

data class OfferDto(
    @SerializedName("id") val id: Int,
    @SerializedName("store") val store: Int? = null,
    @SerializedName("store_name") val storeName: String? = null,
    @SerializedName("category") val category: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("name_en") val nameEn: String? = null,
    @SerializedName("name_ar") val nameAr: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("description_en") val descriptionEn: String? = null,
    @SerializedName("description_ar") val descriptionAr: String? = null,
    @SerializedName("image") val image: String? = null,
    @SerializedName("price") val price: String? = null,
    @SerializedName("original_price") val originalPrice: String? = null,
    @SerializedName("discount_percent") val discountPercent: Int? = null,
    @SerializedName("is_featured") val isFeatured: Boolean? = null,
    @SerializedName("created_at") val createdAt: String? = null,
)