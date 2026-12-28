package app.rofoof.features.stores.domain.model

import okhttp3.MultipartBody

data class AddAndUpdateProductRequest(
    val id: String? = null,
    val descriptionAr: String,
    val category: Int,
    val price: String,
    val store: String,
    val discountPercent: String,
    val originalPrice: String,
    val nameEn: String,
    val isFeatured: Boolean,
    val descriptionEn: String,
    val nameAr: String,
    val logo: MultipartBody.Part? = null
)