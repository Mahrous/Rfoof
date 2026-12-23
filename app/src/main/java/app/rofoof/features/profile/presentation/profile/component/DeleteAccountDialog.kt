package app.rofoof.features.profile.presentation.profile.component


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorHint
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorRed

@Composable
fun DeleteAccountDialog(
    showDialog: Boolean,
    onDismiss: () -> Unit,
    onDelete: () -> Unit,
) {
    if (!showDialog) return

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Column(
            modifier = Modifier
                .width(AppSize.size300)
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(AppCornerShape.corner16)
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = AppMargin.dim20,
                        vertical = AppMargin.dim24
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(AppMargin.dim4)
            ) {

                Text(
                    text = stringResource(R.string.strDeleteAccount),
                    style = MaterialTheme.typography.titleLarge,
                    color = colorBlack,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = stringResource(R.string.strThisWillPermanentlyDeleteYourAccount),
                    style = MaterialTheme.typography.titleSmall,
                    color = colorBlack,
                    textAlign = TextAlign.Center
                )
            }

            Divider(
                color = Color(0xFFE5E5E5),
                thickness = AppSize.size1
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(AppSize.size46)
            ) {

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(AppSize.size46)
                        .clickable { onDismiss() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.strCancel),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = colorPrimary
                    )
                }

                Box(
                    modifier = Modifier
                        .width(AppSize.size1)
                        .height(AppSize.size46)
                        .background(Color(0xFFE5E5E5))
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(AppSize.size46)
                        .clickable { onDelete() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.strDelete),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = colorRed
                    )
                }
            }
        }
    }
}