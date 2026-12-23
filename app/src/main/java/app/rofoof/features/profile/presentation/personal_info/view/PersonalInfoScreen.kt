package app.rofoof.features.profile.presentation.personal_info.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.common.DataState
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.component.textfield.CustomTextFieldWithTitle
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import app.rofoof.features.profile.presentation.personal_info.viewmodel.PersonalInfoEvent
import app.rofoof.features.profile.presentation.personal_info.viewmodel.PersonalInfoViewModel

@Composable
fun PersonalInfoScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: PersonalInfoViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))

    val updateProfileState = viewModel.updateProfileState.value

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }

            else -> {}

        }
    }

    val profileUpdatedSuccessfully = stringResource(id = R.string.strProfileUpdatedSuccessfully)
    LaunchedEffect(updateProfileState) {
        when (updateProfileState) {
            is DataState.Success -> {
                AppPreferences.storeCurrentUser(updateProfileState.data.user , true)
                navController.popBackStack()
                snackbarHostState.showSnackbar(profileUpdatedSuccessfully)

            }

            is DataState.Failure -> {
                snackbarHostState.showSnackbar(updateProfileState.message ?: "")
            }

            else -> {}

        }

    }
    Content(
        navController = navController,
        viewModel = viewModel,
        paddingValues = paddingValues,
        updateProfileState = updateProfileState
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: PersonalInfoViewModel,
    paddingValues: PaddingValues,
    updateProfileState: DataState<*>

    ) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(paddingValues)
            .padding(
                horizontal = AppMargin.dim16,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        MainAppBar(
            title = stringResource(id = R.string.strPersonalInfo),
            onBackClick = { navController.popBackStack() })

        Spacer(modifier = Modifier.height(AppMargin.dim32))

        CustomTextFieldWithTitle(
            placeholder = stringResource(id = R.string.strFullName),
            onValueChange = {
                viewModel.onEvent(PersonalInfoEvent.NameChanged(it))
            },
            text = viewModel.formState.name,
            padding = 0.dp,
            isPhone = false,
            isDone = true,
            isRequired = true,
            isEnabled = true,
            isText = true,
            singleLine = true,
            isError = viewModel.formState.nameError != null,
            errorMessage = viewModel.formState.nameError,
            hint = stringResource(id = R.string.strYourFullName)

        )


        Spacer(modifier = Modifier.height(AppMargin.dim24))

        CustomTextFieldWithTitle(
            placeholder = stringResource(id = R.string.strPhoneNumber),
            onValueChange = {
                viewModel.onEvent(PersonalInfoEvent.PhoneNumberChanged(it))
            },
            text = viewModel.formState.phoneNumber,
            padding = 0.dp,
            isPhone = true,
            isDone = true,
            isEnabled = false,
            isRequired = true,
            singleLine = true,
            isError = viewModel.formState.phoneNumberError != null,
            errorMessage = viewModel.formState.phoneNumberError,
            onCountryCodeChanged = {
                viewModel.onEvent(PersonalInfoEvent.AddCountryCode(it))
            },
            countryCode = viewModel.formState.countryCode,
            hint = "***********"
        )
        Spacer(modifier = Modifier.height(AppMargin.dim24))

        CustomTextFieldWithTitle(
            placeholder = stringResource(id = R.string.strEmail),
            onValueChange = {
                viewModel.onEvent(PersonalInfoEvent.EmailChanged(it))
            },
            text = viewModel.formState.email,
            padding = 0.dp,
            isPhone = false,
            isDone = true,
            isRequired = true,
            isEmail = true,
            isEnabled = true,
            singleLine = true,
            isError = viewModel.formState.emailError != null,
            errorMessage = viewModel.formState.emailError,
            hint = "ex. Username@example.com"

        )


        Spacer(modifier = Modifier.height(AppMargin.dim24))

        Box(modifier = Modifier.fillMaxWidth()) {
            if (updateProfileState is DataState.Loading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else {
                CustomRectangleButtonWithText(
                    onClick = {
                        viewModel.onEvent(PersonalInfoEvent.Submit)
                    },
                    stringResource(id = R.string.strSave),
                    padding = 0.dp,
                    backgroundColor = colorPrimary,
                    textColor = colorWhite,
                )
            }

        }


    }


}


