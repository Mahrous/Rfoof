package app.rofoof.features.home.domain.model

data class Offer(
    val id: Int,
    val store: Int? = null,
    val storeName: String? = null,
    val category: Int? = null,
    val name: String? = null,
    val nameEn: String? = null,
    val nameAr: String? = null,
    val description: String? = null,
    val descriptionEn: String? = null,
    val descriptionAr: String? = null,
    val image: String? = null,
    val price: String? = null,
    val originalPrice: String? = null,
    val discountPercent: Int? = null,
    val isFeatured: Boolean? = null,
    val createdAt: String? = null,
)