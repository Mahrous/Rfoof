package app.rofoof.features.auth.domain.usecase

import app.rofoof.core.app.UiText


data class ValidationResult(
    val successful: Boolean,
    val errorMessage: UiText? = null
)

