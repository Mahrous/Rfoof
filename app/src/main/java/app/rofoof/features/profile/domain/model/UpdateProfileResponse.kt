package app.rofoof.features.profile.domain.model

import app.rofoof.features.auth.domain.model.User

data class UpdateProfileResponse(
    val user: User,
)