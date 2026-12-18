package app.rofoof.features.auth.domain.usecase

import app.rofoof.R
import app.rofoof.core.app.UiText
import app.rofoof.core.functions.isEmailValid
import app.rofoof.core.generic.usecase.BaseUseCase
import javax.inject.Inject

class ValidateEmailUseCase @Inject constructor() : BaseUseCase<String, ValidationResult> {
    override suspend fun execute(input: String): ValidationResult {
//        if (input.isBlank()) {
//            return ValidationResult(
//                successful = false,
//                errorMessage = UiText.StringResource(resId = R.string.strTheEmailCanNotBeBlank)
//            )
//        }
        if (!isEmailValid(input)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strThatsNotAValidEmail)
            )
        }
        return ValidationResult(
            successful = true,
            errorMessage = null
        )
    }
}