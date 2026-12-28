package app.rofoof.features.search.data.response

import com.google.gson.annotations.SerializedName

data class ProductDto(
    @SerializedName("id") val id: Int,
    @SerializedName("store") val storeId: Int,
    @SerializedName("store_name") val storeName: String,
    @SerializedName("category") val categoryId: Int,
    @SerializedName("name") val name: String,
    @SerializedName("name_en") val nameEn: String,
    @SerializedName("name_ar") val nameAr: String,
    @SerializedName("description") val description: String,
    @SerializedName("description_en") val descriptionEn: String,
    @SerializedName("description_ar") val descriptionAr: String,
    @SerializedName("image") val image: String?,
    @SerializedName("price") val price: String,
    @SerializedName("original_price") val originalPrice: String?,
    @SerializedName("discount_percent") val discountPercent: Int,
    @SerializedName("url") val url: String,
    @SerializedName("is_featured") val isFeatured: Boolean,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("store") val store: Int?,
)
