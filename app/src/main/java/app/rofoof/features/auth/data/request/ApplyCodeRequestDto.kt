package app.rofoof.features.auth.data.request

import com.google.gson.annotations.SerializedName

data class ApplyCodeRequestDto(
    @SerializedName("code") val code: String
)