package app.rofoof.core.component.textfield

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.UiText
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppText
import app.rofoof.core.theme.colorRed

@Composable
fun CustomTextFieldWithTitle(
    modifier: Modifier = Modifier,
    placeholder: String,
    hint: String,
    onValueChange: (String) -> Unit = {},
    padding: Dp = AppMargin.dim16,
    errorMessage: UiText? = null,
    text: String = "",
    isError: Boolean = false,
    isPassword: Boolean = false,
    isRequired: Boolean = false,
    isEmail: Boolean = false,
    isText: Boolean = false,
    isEnabled: Boolean = true,
    isPhone: Boolean = false,
    isNumber: Boolean = false,
    isDone: Boolean = false,
    isVisible: Boolean = false,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = false,
    maxLine: Int = 1,
    onCountryCodeChanged:(String)->Unit={},
    countryCode : String = AppPreferences.getCountryCode()
) {

    Column(modifier = modifier) {
        Row {
            if (placeholder.isNotEmpty()){
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodySmall.copy( fontSize = AppText.dim14),
                fontWeight = FontWeight.W900,
                modifier = Modifier
//                    .fillMaxWidth()
                    .padding(horizontal = if (isRequired) 0.dp else padding),
                color = MaterialTheme.colorScheme.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,

                )
            }
            if (isRequired) {
                Text(
                    text = " *",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = AppText.dim14),
                    fontWeight = FontWeight.W900,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = padding),
                    color = colorRed,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,

                    )

            }
        }

        Spacer(modifier = Modifier.height(AppMargin.dim6))


            CustomTextFieldApp(
                hint = hint,
                onValueChange = onValueChange,
                padding = padding,
                errorMessage = errorMessage,
                text = text,
                isError = isError,
                isPassword = isPassword,
                isEmail = isEmail,
                isText = isText,
                isPhone = isPhone,
                isNumber = isNumber,
                isDone = isDone,
                isEnabled = isEnabled,
                isVisible = isVisible,
                leadingIcon = leadingIcon,
                trailingIcon = trailingIcon,
                singleLine = singleLine,
                maxLine = maxLine
                , onCountryCodeChanged =
                {
                    onCountryCodeChanged(it)
                },
                countryCode = countryCode
            )


    }
}