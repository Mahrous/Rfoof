package app.rofoof.features.profile.presentation.profile.component


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import app.rofoof.R
import app.rofoof.core.app.Constants
import app.rofoof.core.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageBottomSheet(
    selectedLanguage: String,
    onLanguageSelected: (String) -> Unit,
    onCancelClick: () -> Unit
) {

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onCancelClick ,
        sheetState = sheetState,
        containerColor = colorWhite,
        shape = RoundedCornerShape(
            topStart = AppCornerShape.corner16,
            topEnd = AppCornerShape.corner16
        ),
        dragHandle = null
    ) {


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = colorWhite,
                shape = RoundedCornerShape(
                    topStart = AppCornerShape.corner16,
                    topEnd = AppCornerShape.corner16
                )
            )
            .padding(AppSize.size24),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.strSelectAppLanguage),
            style = MaterialTheme.typography.titleLarge,
            color = colorBlack
        )

        Spacer(modifier = Modifier.height(AppSize.size24))

        LanguageItem(
            languageName = stringResource(id = R.string.strEnglish),
            isSelected = selectedLanguage == Constants.ENGLISH_LOCALE_LANG,
            onClick = { onLanguageSelected(Constants.ENGLISH_LOCALE_LANG) },
            showDivider = true
        )

        Spacer(modifier = Modifier.height(AppSize.size12))

        LanguageItem(
            languageName = stringResource(id = R.string.strArabic),
            isSelected = selectedLanguage == Constants.ARABIC_LOCALE_LANG,
            onClick = { onLanguageSelected(Constants.ARABIC_LOCALE_LANG) },
            showDivider = false
        )

        Spacer(modifier = Modifier.height(AppSize.size24))

        OutlinedButton(
            onClick = onCancelClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(AppSize.size50),
            shape = RoundedCornerShape(AppCornerShape.corner16),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = colorPrimary
            ),
            border = ButtonDefaults.outlinedButtonBorder().copy(
                width = AppSize.size1,
                brush = SolidColor(colorSilver)
            )
        ) {
            Text(
                text = stringResource(id = R.string.strCancel),
                style = MaterialTheme.typography.titleLarge,

                )
        }

        Spacer(modifier = Modifier.height(AppSize.size16))
    }
}
}
@Composable
private fun LanguageItem(
    languageName: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    showDivider: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = AppSize.size12),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = languageName,
                style = MaterialTheme.typography.titleMedium,
                color = colorBlack
            )

            if (isSelected) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(AppCornerShape.corner12))
                        .background(colorOnBoardingBackground)
                        .border(
                            AppSize.size1,
                            colorSecondary,
                            RoundedCornerShape(AppCornerShape.corner12)
                        )
                        .padding(horizontal = AppSize.size12, vertical = AppSize.size6),

                ) {
                    Text(
                        text = stringResource(id = R.string.strSelected),
                        color = colorPrimary,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            } else {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_forward),
                    contentDescription = null,
                    tint = colorMainGray,
                    modifier = Modifier.size(AppSize.size16)
                )
            }
        }

        if (showDivider) {
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = AppSize.size1,
                color = colorSilver
            )
        }
    }
}