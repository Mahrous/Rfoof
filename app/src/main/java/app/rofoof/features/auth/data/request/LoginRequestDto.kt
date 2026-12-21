package app.rofoof.features.auth.data.request

import com.google.gson.annotations.SerializedName
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class LoginRequestDto(
    @SerializedName("id_token") val idToken: String


)