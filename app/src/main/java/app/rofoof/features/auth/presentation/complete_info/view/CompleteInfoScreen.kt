package app.rofoof.features.auth.presentation.complete_info.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.component.textfield.CustomTextFieldWithTitle
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppMargin
import app.rofoof.features.auth.presentation.complete_info.viewmodel.CompleteInfoEvent
import app.rofoof.features.auth.presentation.complete_info.viewmodel.CompleteInfoViewModel
import  app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.theme.noColorBackGround
import app.rofoof.features.auth.presentation.complete_info.viewmodel.CompleteInfoEvents
import kotlinx.coroutines.launch
import androidx.compose.runtime.collectAsState
import app.rofoof.core.component.appbar.TopBar
import app.rofoof.features.auth.presentation.component.AuthTittleAndSubTittle
//import androidx.compose.ui.platform.LocalContext

@Composable
fun CompleteInfoScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: CompleteInfoViewModel = hiltViewModel()

) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    val updateProfileState = viewModel.updateProfileState.value
    val error by viewModel.error.collectAsStateWithLifecycle()

    LaunchedEffect(error)
    {
        if (error != null) {
            coroutineScope.launch {
                snackbarHostState.showSnackbar(error!!)
            }
        }
    }

    LaunchedEffect(viewModel, navController) {
        viewModel.events.collect { event ->
            when (event) {
                CompleteInfoEvents.NavigateToHome -> {
                    navController.navigate(AppScreen.HomeScreen.route)
                }

            }
        }
    }


    ComposableLifecycle { _, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }


            else -> {}

        }
    }

    LaunchedEffect(updateProfileState) {
        when (updateProfileState) {
            is DataState.Failure -> {
                snackbarHostState.showSnackbar(updateProfileState.message ?: "")
            }
            else -> {}
        }

    }

    Content(
        navController = navController,
        viewModel = viewModel,
        paddingValues = paddingValues
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: CompleteInfoViewModel,
    paddingValues: PaddingValues
) {

//    val context = LocalContext.current


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(noColorBackGround)
            .padding(paddingValues)
            .padding(bottom = AppMargin.dim24)
            .padding(horizontal = AppMargin.dim16),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {


        Spacer(modifier = Modifier.height(AppMargin.dim16))
        TopBar(onBackClick = { navController.popBackStack() })
        Spacer(modifier = Modifier.height(AppMargin.dim32))
        AuthTittleAndSubTittle(
            tittle =R.string.complete_your_profile_str,
            subTittle = R.string.start_using_rofoof_by_filling_info_below_str,
        )

        Spacer(modifier = Modifier.height(AppMargin.dim32))

        CustomTextFieldWithTitle(
            placeholder = stringResource(id = R.string.full_name_str),
            onValueChange = {
                viewModel.onEvent(CompleteInfoEvent.NameChanged(it))
            },
            text = viewModel.formState.name,
            padding = 0.dp,
            isPhone = false,
            isDone = true,
            isRequired = true,
            isText = true,
            singleLine = true,
            isError = viewModel.formState.nameError != null,
            errorMessage = viewModel.formState.nameError,
            hint = stringResource(id = R.string.your_full_name_str)

        )
        Spacer(modifier = Modifier.height(AppMargin.dim24))


        CustomTextFieldWithTitle(
            placeholder = stringResource(id = R.string.email_str),
            onValueChange = {
                viewModel.onEvent(CompleteInfoEvent.EmailChanged(it))
            },
            text = viewModel.formState.email,
            padding = 0.dp,
            isPhone = false,
            isDone = true,
            isRequired = true,
            isEmail = true,
            singleLine = true,
            isError = viewModel.formState.emailError != null,
            errorMessage = viewModel.formState.emailError,
            hint = "ex. Username@example.com"

        )


        Spacer(modifier = Modifier.weight(1f))

        Box(modifier = Modifier.fillMaxWidth()) {
            val verifyState = viewModel.updateProfileState.value
            if (verifyState is DataState.Loading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else if (viewModel.isLoading.collectAsState().value) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else {
                CustomRectangleButtonWithText(
                    onClick = {
                            viewModel.onEvent(CompleteInfoEvent.Submit)
                    },
                    stringResource(id = R.string.get_started_option_str),
                    padding = 0.dp
                )
            }

        }


    }
}