package app.rofoof.features.auth.data.response

import com.google.gson.annotations.SerializedName

data class UserResponseDto(

    @SerializedName("id") val id: Int,

    @SerializedName("firebase_uid") val firebaseUid: String,

    @SerializedName("phone_number") val phoneNumber: String,

    @SerializedName("full_name") val fullName: String,

    @SerializedName("email") val email: String?,

    @SerializedName("avatar") val avatar: String?,

    @SerializedName("language") val language: String,

    @SerializedName("customer_type") val customerType: String,

    @SerializedName("notifications_enabled") val notificationsEnabled: Boolean,

    @SerializedName("has_reviewed_app") val hasReviewedApp: Boolean,

    @SerializedName("is_guest") val isGuest: Boolean,

    @SerializedName("date_joined") val dateJoined: String
)
