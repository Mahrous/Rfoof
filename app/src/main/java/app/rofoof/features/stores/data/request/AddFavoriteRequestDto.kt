package app.rofoof.features.stores.data.request

import com.google.gson.annotations.SerializedName

data class AddFavoriteRequestDto(
    @SerializedName("store_id")
    val storeId: Int
)
