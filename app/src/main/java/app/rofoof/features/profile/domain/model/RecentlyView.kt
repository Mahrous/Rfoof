package app.rofoof.features.profile.domain.model

import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.domain.model.Store
import com.google.gson.annotations.SerializedName


data class RecentlyView(
    val id: Int,
    val store: Store,
    val viewedAt: String,
)
