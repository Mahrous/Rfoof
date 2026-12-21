package app.rofoof.features.auth.presentation.component


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppText
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorEmperor


@Composable
fun AuthTittleAndSubTittle(modifier: Modifier = Modifier, tittle: Int, subTittle: Int, phoneNumber:String = "") {

    Column(modifier = modifier) {

        // Title
        Text(
            text = stringResource(tittle),
            style = MaterialTheme.typography.displaySmall.copy(fontSize = AppText.dim20),
            color = colorBlack,


        )

        Spacer(modifier = Modifier.height(AppMargin.dim8))

        // Subtitle

        Text(
            text = stringResource(subTittle) + " $phoneNumber" ,
            style = MaterialTheme.typography.titleLarge,
            color = colorEmperor,
        )


    }

}