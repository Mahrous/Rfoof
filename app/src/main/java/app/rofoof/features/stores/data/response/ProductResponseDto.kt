package app.rofoof.features.stores.data.response

import com.google.gson.annotations.SerializedName

data class ProductResponseDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("category")
    val category: Int,

    @SerializedName("store_name")
    val storeName: String,

    @SerializedName("name_en")
    val nameEn: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("is_featured")
    val isFeatured: Boolean,

    @SerializedName("created_at")
    val createdAt: String,

    @SerializedName("description_en")
    val descriptionEn: String,

    @SerializedName("url")
    val url: String,

    @SerializedName("price")
    val price: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("name_ar")
    val nameAr: String,

    @SerializedName("description_ar")
    val descriptionAr: String,

    @SerializedName("discount_percent")
    val discountPercent: Int,

    @SerializedName("original_price")
    val originalPrice: String,

    @SerializedName("store")
    val store: Int,

    @SerializedName("name")
    val name: String
)
