package app.rofoof.features.stores.data.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StoresFilterRequestDto(
    @SerialName("is_top")
    val isTop: Boolean? = null,

    @SerialName("is_recommended")
    val isRecommended: Boolean? = null,

    @SerialName("is_recently_added")
    val isRecentlyAdded: Boolean? = null,

    @SerialName("is_trending")
    val isTrending: Boolean? = null,

    @SerialName("has_deals")
    val isOffers: Boolean? = null,
)