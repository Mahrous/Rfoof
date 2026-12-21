package app.rofoof.features.profile.data.request

import com.google.gson.annotations.SerializedName

data class UpdateProfileRequestDto(

    @SerializedName("full_name") val fullName: String,

    @SerializedName("email") val email: String,

    @SerializedName("language") val language: String,

    @SerializedName("notifications_enabled") val notificationsEnabled: Boolean
)