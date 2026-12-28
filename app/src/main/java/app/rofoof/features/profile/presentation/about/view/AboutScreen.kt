package app.rofoof.features.profile.presentation.about.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.common.DataState
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.component.error_screen.ErrorScreen
import app.rofoof.core.component.shimer.AboutShimmer
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorGray
import app.rofoof.core.theme.colorHint
import app.rofoof.core.theme.colorSilver
import app.rofoof.core.theme.noColorBackGround
import app.rofoof.features.profile.presentation.about.viewmodel.AboutViewModel
import app.rofoof.features.profile.presentation.terms.view.AboutRow

@Composable
fun AboutScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: AboutViewModel = hiltViewModel()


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
        viewModel = viewModel
    )
}


@Composable
private fun Content(
    navController: NavController,
    paddingValues: PaddingValues,
    viewModel: AboutViewModel

) {
    val aboutState = viewModel.aboutState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(noColorBackGround)
            .verticalScroll(state = rememberScrollState())
            .padding(bottom = paddingValues.calculateBottomPadding())
            .padding(horizontal = AppMargin.dim16),
        horizontalAlignment = Alignment.CenterHorizontally,
    )
    {
        Spacer(modifier = Modifier.height(AppMargin.dim24))
        MainAppBar(
            title = stringResource(id = app.rofoof.R.string.strAboutRfoof),
            onBackClick = { navController.popBackStack() })

        Spacer(modifier = Modifier.height(AppMargin.dim32))
        Image(
            painter = painterResource(id = app.rofoof.R.drawable.ic_logo_icon),
            modifier = Modifier.size(AppSize.size160, AppSize.size65),
            contentDescription = null,
        )

        Spacer(modifier = Modifier.height(AppMargin.dim32))
        when (aboutState) {
            is DataState.Success -> {
                AboutRow(
                    title = "", text = aboutState.data.versionLabel
                )
                Spacer(modifier = Modifier.height(AppMargin.dim16))

                Text(
                    text = if (AppPreferences.getLocale() == "ar") aboutState.data.contentAr else aboutState.data.content,
                    color = colorGray,
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.height(AppMargin.dim16))

                Text(
                    text = aboutState.data.copyrightText,
                    color = colorGray,
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(AppMargin.dim24))

            }

            is DataState.Failure -> {
                ErrorScreen()

            }

            is DataState.Loading -> {
                AboutShimmer()
            } else -> Unit
        }


    }

}
