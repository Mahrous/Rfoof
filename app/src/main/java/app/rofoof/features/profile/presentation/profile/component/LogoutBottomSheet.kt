package app.rofoof.features.profile.presentation.profile.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import app.rofoof.R
import app.rofoof.core.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogoutBottomSheet(
    onLogoutClick: () -> Unit,
    onCancelClick: () -> Unit,
    isLoading: Boolean = false
) {

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onCancelClick,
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

            Icon(
                painter = painterResource(id = R.drawable.ic_logout_icon),
                contentDescription = null,
                tint = colorRed,
                modifier = Modifier.size(AppSize.size70)
            )


            Spacer(modifier = Modifier.height(AppSize.size16))

            Text(
                text = stringResource(id = R.string.strLogout),
                style = MaterialTheme.typography.titleLarge,
                color = colorBlack
            )

            Spacer(modifier = Modifier.height(AppSize.size8))

            Text(
                text = stringResource(id = R.string.strLogoutConfirmation),
                style = MaterialTheme.typography.titleSmall,
                color = colorMainGray
            )

            Spacer(modifier = Modifier.height(AppSize.size24))

            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxWidth().height(AppSize.size50),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color(0xFF991B1D),)
                }
            } else {

                Button(
                    onClick = onLogoutClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(AppSize.size50),
                    shape = RoundedCornerShape(AppCornerShape.corner16),
                    border = ButtonDefaults.outlinedButtonBorder().copy(
                        width = AppSize.size1,
                        brush = SolidColor(Color(0xFFFECACB))
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFEF2F2),
                    )
                ) {
                    Text(
                        text = stringResource(id = R.string.strLogout),
                        color = Color(0xFF991B1D),
                        style = MaterialTheme.typography.titleLarge,
                    )
                }
            }
            Spacer(modifier = Modifier.height(AppSize.size12))

            TextButton(
                onClick = onCancelClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(id = R.string.strCancel),
                    color = colorPrimary,
                    style = MaterialTheme.typography.titleLarge,
                )
            }

            Spacer(modifier = Modifier.height(AppSize.size16))
        }
    }
}