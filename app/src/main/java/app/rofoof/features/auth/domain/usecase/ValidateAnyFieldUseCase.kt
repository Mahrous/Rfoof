package app.rofoof.features.auth.domain.usecase

import app.rofoof.R
import app.rofoof.core.app.UiText
import app.rofoof.core.generic.usecase.BaseUseCase
import javax.inject.Inject

class ValidateAnyFieldUseCase @Inject constructor() : BaseUseCase<String, ValidationResult> {
    override suspend fun execute(input: String): ValidationResult {
        if (input.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strTheFieldCanNotBeBlank)
            )
        }
        return ValidationResult(
            successful = true
        )
    }
}