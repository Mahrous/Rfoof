package app.rofoof.features.stores.data.request

import com.google.gson.annotations.SerializedName

data class AddAndUpdateBranchRequestDto(

    @SerializedName("is_open")
    val isOpen: Boolean,
    @SerializedName("latitude")
    val latitude: String,
    @SerializedName("longitude")
    val longitude: String,
    @SerializedName("open_hours")
    val openHours: String,
    @SerializedName("address")
    val address: String
)