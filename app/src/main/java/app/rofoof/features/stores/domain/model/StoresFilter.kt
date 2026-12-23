package app.rofoof.features.stores.domain.model

data class StoresFilter(
    val isTop: Boolean? = null,
    val isRecommended: Boolean? = null,
    val isRecentlyAdded: Boolean? = null,
    val isTrending: Boolean? = null,
    val isOffers: Boolean? = null,
    val hasDeals: Boolean? = null,
)
