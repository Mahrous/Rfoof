package app.rofoof.features.categories.domain.model

data class Category(
    val id: Int,
    val name: String,
    val nameEn: String? = null,
    val nameAr: String? = null,
    val icon: String? = null,
    val isSelected: Boolean? = null,
    val isTrending: Boolean? = null,
    val isFavorite: Boolean? = null,
    val isRecommended: Boolean? = null,
    val isRecentlyAdded: Boolean? = null,
    val isTopRated: Boolean? = null,
    val isOffers: Boolean? = null
)