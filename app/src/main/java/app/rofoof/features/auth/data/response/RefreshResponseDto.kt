package app.rofoof.features.auth.data.response

import com.google.gson.annotations.SerializedName

data class RefreshResponseDto(
    @SerializedName("access") val accessToken: String,
    @SerializedName("refresh") val refreshToken: String? = null
)
