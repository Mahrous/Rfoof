package app.rofoof.features.auth.domain.usecase

import android.content.Context
import app.rofoof.R
import app.rofoof.core.app.UiText
import app.rofoof.core.functions.isNumber
import app.rofoof.core.functions.isValidPhoneWithCountryCode
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.auth.domain.model.ValidatePhoneModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlin.text.isBlank

class ValidatePhoneNumberUseCase @Inject constructor(@param:ApplicationContext private val context: Context,) : BaseUseCase<ValidatePhoneModel, ValidationResult> {
    override suspend fun execute(input: ValidatePhoneModel): ValidationResult {
        if (input.phone.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strThePhoneCanNotBeBlank),
            )
        }

        if (!isNumber(input.phone)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strThePhoneNumberShouldBeContentJustDigit),
            )
        }
        
        if (!isValidPhoneWithCountryCode(input.phone,input.code,context))
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.phone_number_not_valid_with_country_code),
            )

        return ValidationResult(
            successful = true,
            errorMessage = null
        )
    }
}