package app.rofoof.features.auth.domain.model


data class LoginResponse(
    val accessToken: String,

    val refreshToken: String,

    val user: User,

    val isNewUser: Boolean
)