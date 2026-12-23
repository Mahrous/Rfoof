package app.rofoof.features.search.domain.model


data class Product(
    val id: Int,
    val storeId: Int,
    val storeName: String,
    val categoryId: Int,
    val name: String,
    val nameEn: String,
    val nameAr: String,
    val description: String,
    val descriptionEn: String,
    val descriptionAr: String,
    val image: String?,
    val price: String,
    val originalPrice: String?,
    val discountPercent: Int,
    val url: String,
    val isFeatured: Boolean,
    val createdAt: String
)
