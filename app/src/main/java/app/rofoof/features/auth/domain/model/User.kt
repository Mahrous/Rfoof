package app.rofoof.features.auth.domain.model

import com.google.gson.annotations.SerializedName

data class User(
    val id: Int,
    val firebaseUid: String,
    val phoneNumber: String,

    val fullName: String,

    val email: String?,

    val avatar: String?,

    val language: String,

    val customerType: String,

    val notificationsEnabled: Boolean,

    val hasReviewedApp: Boolean,

    val isGuest: Boolean,

    val dateJoined: String

)