package app.rofoof.features.profile.presentation.support.view

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorHint
import app.rofoof.core.theme.colorSilver
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.profile.presentation.support.viewmodel.SupportViewModel

@Composable
fun SupportScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: SupportViewModel = hiltViewModel()


) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))


    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }

            else -> {}

        }
    }


    Content(
        navController = navController,
        paddingValues = paddingValues,
        viewModel = viewModel,
    )
}


@Composable
private fun Content(
    navController: NavController,
    paddingValues: PaddingValues,
    viewModel: SupportViewModel

    ) {

    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(bottom = paddingValues.calculateBottomPadding())
            .padding(horizontal = AppMargin.dim16),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Spacer(modifier = Modifier.height(AppMargin.dim24))

        MainAppBar(
            title = stringResource(id = R.string.strSupport),
            onBackClick = { navController.popBackStack() })


        Spacer(modifier = Modifier.height(AppMargin.dim32))


        // Menu Section Card
        // Menu Section Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(AppCornerShape.corner16),
            colors = CardDefaults.cardColors(containerColor = colorWhite),
            border = CardDefaults.outlinedCardBorder().copy(
                width = 0.7.dp,
                brush = SolidColor(colorSilver)
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = AppMargin.dim8)
            ) {


                SupportItem(
                    modifier = Modifier.fillMaxWidth(),
                    title = stringResource(id = R.string.strOpenWhatsapp),
                    iconRes = R.drawable.ic_whatsapp_logo_icon,
                    onClick = {
                        openWhatsApp(context,viewModel.formState.whatsappNumber )

                    }
                )

                HorizontalDivider(
                    color = colorSilver,
                    thickness = 0.7.dp,
                    modifier = Modifier.padding(horizontal = AppMargin.dim16)
                )
                // 4. Language
                SupportItem(
                    modifier = Modifier.fillMaxWidth(),
                    title = stringResource(id = R.string.strOpenInstagram),
                    iconRes = R.drawable.ic_instagram,
                    onClick = {

                        openSocialLink(
                            context,
                            viewModel.formState.instagramHandle
                        )

                    }
                )


                HorizontalDivider(
                    color = colorSilver,
                    thickness = 0.7.dp,
                    modifier = Modifier.padding(horizontal = AppMargin.dim16)
                )
                // 5. About


                SupportItem(
                    modifier = Modifier.fillMaxWidth(),
                    title = stringResource(id = R.string.strChatWith),
                    iconRes = R.drawable.ic_chat,
                    onClick = {


                    }
                )

                HorizontalDivider(
                    color = colorSilver,
                    thickness = 0.7.dp,
                    modifier = Modifier.padding(horizontal = AppMargin.dim16)
                )


                // 6. Rate App
                SupportItem(
                    modifier = Modifier.fillMaxWidth(),
                    title = stringResource(id = R.string.strCallUs),
                    iconRes = R.drawable.ic_call_customer_service,
                    onClick = {
                        openPhone(context, viewModel.formState.phoneNumber)

                    }
                )
            }

        }
    }

}


@Composable
fun SupportItem(
    title: String,
    @DrawableRes iconRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    titleColor: Color = colorBlack,
    iconTint: Color = Color.Unspecified
) {
    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(interactionSource = interactionSource , indication = null) { onClick() }
            .padding(vertical = AppMargin.dim14, horizontal = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(

                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(AppSize.size20)
            )

            Spacer(modifier = Modifier.width(AppMargin.dim16))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = titleColor
            )
        }

        Icon(
            painter = painterResource(id = R.drawable.ic_arrow_forward),
            contentDescription = null,
            tint = colorHint,
            modifier = Modifier.size(AppSize.size16)
        )
    }
}





fun openSocialLink(context: Context, url: String) {
    if (url.isBlank()) return

    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    } catch (e: Exception) {
        e.printStackTrace()
    }
}


fun openEmail(context: Context, email: String) {
    if (email.isBlank()) return

    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:$email")
    }

    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

fun openPhone(context: Context, phone: String) {
    if (phone.isBlank()) return

    val intent = Intent(Intent.ACTION_DIAL).apply {
        data = Uri.parse("tel:$phone")
    }

    context.startActivity(intent)
}

fun openWhatsApp(context: Context, phone: String) {
    if (phone.isBlank()) return

    val number = phone.replace(Regex("[^0-9]"), "")

    val intent = Intent(
        Intent.ACTION_VIEW,
        Uri.parse("https://wa.me/$number")
    )

    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        e.printStackTrace()
    }
}