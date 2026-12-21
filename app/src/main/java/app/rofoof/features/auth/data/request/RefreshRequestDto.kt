package app.rofoof.features.auth.data.request

import com.google.gson.annotations.SerializedName

data class RefreshRequestDto(
    @SerializedName("refresh") val refresh: String
)
