
package app.rofoof.core.component.textfield

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.UiText
import app.rofoof.core.component.MyCountryPicker
import app.rofoof.core.functions.*
import app.rofoof.core.theme.*
import com.utkuglsvn.countrycodepicker.libData.utils.getLibCountries
import kotlin.collections.single
import kotlin.text.isEmpty

@SuppressLint("SuspiciousIndentation")
@Composable
fun CustomTextFieldApp(
    hint: String,
    onValueChange: (String) -> Unit = {},
    errorMessage: UiText? = null,
    text: String = "",
    padding: Dp = AppMargin.dim16,
    isError: Boolean = false,
    isPassword: Boolean = false,
    isEnabled: Boolean = true,
    isEmail: Boolean = false,
    isText: Boolean = false,
    isPhone: Boolean = false,
    isNumber: Boolean = false,
    isDone: Boolean = false,
    isVisible: Boolean = false,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = false,
    maxLine: Int = 1,
    height: Dp = AppSize.size55,
    onCountryCodeChanged: (String) -> Unit = {},
    countryCode: String = AppPreferences.getCountryCode()
) {
    var isFirstTime = true

    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    val focusRequester = remember {
        FocusRequester()
    }

    val countryCodePicker = MyCountryPicker()

    Column {

        BasicTextField(
            enabled = isEnabled,

            value = when {
                isNumber && isText -> {
                    if (text.matches(Regex("^\\d*\\.?\\d*$"))) text else ""
                }

                isPhone || isNumber -> {
                    if (isNumber(text)) text else ""
                }

                else -> text
            },

            onValueChange = { value ->
                isFirstTime = false

                when {
                    // Decimal numbers
                    isNumber && isText -> {
                        if (value.matches(Regex("^\\d*\\.?\\d*$"))) {
                            onValueChange(value)
                        }
                    }

                    // Phone and integer numbers
                    isPhone || isNumber -> {
                        if (isNumber(value)) {
                            onValueChange(value)
                        }
                    }

                    // Normal text
                    else -> {
                        onValueChange(value)
                    }
                }
            },

            textStyle = MaterialTheme.typography.titleLarge.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),

            maxLines = maxLine,
            singleLine = singleLine,
            interactionSource = interactionSource,

            visualTransformation =
                if (isPassword) {
                    if (isVisible) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    }
                } else {
                    VisualTransformation.None
                },

            keyboardOptions = KeyboardOptions(
                keyboardType =
                    if (isPassword) KeyboardType.Password
                    else if (isEmail) KeyboardType.Email
                    else if (isNumber && isText) KeyboardType.Decimal
                    else if (isText) KeyboardType.Text
                    else if (isPhone) KeyboardType.Phone
                    else if (isNumber) KeyboardType.Number
                    else KeyboardType.Text,

                imeAction = if (isDone) {
                    ImeAction.Done
                } else {
                    ImeAction.Next
                }
            ),

            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),

            decorationBox = { innerTextField ->

                Row(
                    modifier =
                        if (isFocused) {
                            Modifier
                                .padding(horizontal = padding)
                                .border(
                                    width = 1.dp,
                                    shape = RoundedCornerShape(AppCornerShape.corner12),
                                    color = colorSilver
                                )
                                .background(
                                    color = colorWhite,
                                    shape = RoundedCornerShape(AppCornerShape.corner12)
                                )
                                .height(height)
                                .fillMaxWidth()
                                .focusRequester(focusRequester)

                        } else if (isError) {
                            Modifier
                                .padding(horizontal = padding)
                                .border(
                                    width = 1.dp,
                                    shape = RoundedCornerShape(AppCornerShape.corner12),
                                    color = MaterialTheme.colorScheme.error
                                )
                                .background(
                                    color = colorWhite,
                                    shape = RoundedCornerShape(AppCornerShape.corner12)
                                )
                                .height(height)
                                .fillMaxWidth()
                                .focusRequester(focusRequester)

                        } else {
                            Modifier
                                .padding(horizontal = padding)
                                .border(
                                    width = 1.dp,
                                    shape = RoundedCornerShape(AppCornerShape.corner12),
                                    color = colorSilver
                                )
                                .background(
                                    color = colorWhite,
                                    shape = RoundedCornerShape(AppCornerShape.corner12)
                                )
                                .height(height)
                                .fillMaxWidth()
                                .focusRequester(focusRequester)
                        },

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    if (isPhone) {

                        countryCodePicker.CountryCodeDialog(
                            isEnabled = isEnabled,

                            pickedCountry = {
                                onCountryCodeChanged(it.countryPhoneCode)
                                isFirstTime = false

                                Log.e(
                                    "TAG",
                                    "CustomTextFieldApp: isFocused = $isFocused"
                                )
                            },

                            defaultSelectedCountry = getLibCountries().single {

                                when (countryCode) {

                                    "+20" -> {
                                        it.countryCode == "eg"
                                    }

                                    "+971" -> {
                                        it.countryCode == "ae"
                                    }

                                    "+966" -> {
                                        it.countryCode == "sa"
                                    }

                                    else -> {
                                        it.countryCode == "eg"
                                    }
                                }
                            },

                            dialogSearch = true,
                            dialogRounded = 22,
                            isOnlyFlagShow = false,

                            modifier = Modifier
                                .background(colorWhite)
                        )
                    }

                    if (leadingIcon != null) {
                        leadingIcon()
                    } else {
                        Spacer(
                            modifier = Modifier.width(AppMargin.dim8)
                        )
                    }

                    Box(
                        modifier = Modifier.weight(1.0f),
                        contentAlignment = Alignment.CenterStart
                    ) {

                        if (text.isEmpty()) {
                            Text(
                                text = hint,
                                style = MaterialTheme.typography.titleLarge,
                                color = colorGray,
                                textAlign = TextAlign.Center
                            )
                        }

                        Box(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            innerTextField()
                        }
                    }

                    if (trailingIcon != null) {
                        trailingIcon()
                    } else {
                        Spacer(
                            modifier = Modifier.padding(AppMargin.dim8)
                        )
                    }
                }
            }
        )

        if (isError) {
            Text(
                text = errorMessage!!.asString(context),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = padding)
            )
        }
    }
}
