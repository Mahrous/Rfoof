package app.rofoof.features.auth.domain.model

import com.google.gson.annotations.SerializedName

data class RefreshResponse(
    val accessToken: String,
    val refreshToken: String? = null
)
