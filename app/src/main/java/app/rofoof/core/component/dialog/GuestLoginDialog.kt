package app.rofoof.core.component.dialog

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorMainGray
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorSilver

@Composable
fun GuestLoginDialog(
    onLoginClick: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = AppMargin.dim16,
                        vertical = AppMargin.dim16
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                Image(
                    painter = painterResource(R.drawable.img_no_user),
                    contentDescription = null,
                    modifier = Modifier.size(144.dp,AppSize.size120),
                )
                Spacer(modifier = Modifier.height(AppMargin.dim12))


                Text(
                    text = stringResource(R.string.strLoginRequired),
                    style = MaterialTheme.typography.displaySmall,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(AppMargin.dim12))

                Text(
                    text = stringResource(R.string.strLoginRequiredDescription),
                    style = MaterialTheme.typography.titleLarge,
                    color = colorMainGray,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(AppMargin.dim32))

                Row(
                    modifier = Modifier
                        .border(width = AppSize.size1, color = colorSilver)
                        .height(AppSize.size48)
                        .fillMaxWidth()
                        .clickable {
                            onLoginClick()
                        }
                        .padding(horizontal = AppMargin.dim16),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = stringResource(R.string.strLogin),
                        style = MaterialTheme.typography.titleLarge,
                        color = colorPrimary,
                        fontWeight = FontWeight.Black
                    )
                }


            }
        }
    }
}