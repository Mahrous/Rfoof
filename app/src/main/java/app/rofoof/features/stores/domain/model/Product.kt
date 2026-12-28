package app.rofoof.features.stores.domain.model


data class Product(
    val id: Int,
    val category: Int,
    val storeName: String,
    val nameEn: String,
    val description: String,
    val isFeatured: Boolean,
    val createdAt: String,
    val descriptionEn: String,
    val url: String,
    val price: String,
    val image: String,
    val nameAr: String,
    val descriptionAr: String,
    val discountPercent: Int,
    val originalPrice: String,
    val store: Int,
    val name: String
)
