package app.rofoof.features.auth.data.response

import com.google.gson.annotations.SerializedName

data class LoginResponseDto(
    @SerializedName("access") val accessToken: String,

    @SerializedName("refresh") val refreshToken: String,

    @SerializedName("user") val user: UserResponseDto,

    @SerializedName("is_new_user") val isNewUser: Boolean
)