package app.rofoof.features.profile.domain.model

data class UpdateProfileRequest(
    val fullName: String,
   val email: String,
   val language: String,
   val notificationsEnabled: Boolean
)