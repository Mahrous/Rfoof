package app.rofoof.features.profile.data.response

import app.rofoof.features.auth.data.response.UserResponseDto
import com.google.gson.annotations.SerializedName

data class UpdateProfileResponseDto(
    @SerializedName("user") val user: UserResponseDto,
)