package app.rofoof.features.stores.data.response

import com.google.gson.annotations.SerializedName

data class BranchDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("address") val address: String? = null,
    @SerializedName("latitude") val latitude: String? = null,
    @SerializedName("longitude") val longitude: String? = null,
    @SerializedName("is_open") val isOpen: Boolean? = null,
    @SerializedName("open_hours") val openHours: String? = null,
)
