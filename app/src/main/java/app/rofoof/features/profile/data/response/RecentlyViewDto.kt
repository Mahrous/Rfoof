package app.rofoof.features.profile.data.response

import app.rofoof.features.stores.data.response.StoreDto
import com.google.gson.annotations.SerializedName


data class RecentlyViewDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("store")
    val store: StoreDto,

    @SerializedName("viewed_at")
    val viewedAt: String,
)
