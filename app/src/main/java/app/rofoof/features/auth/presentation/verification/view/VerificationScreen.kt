package app.rofoof.features.auth.presentation.verification.view

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorSilver
import app.rofoof.features.auth.presentation.component.AuthTittleAndSubTittle
import app.rofoof.features.auth.presentation.verification.viewmodel.VerificationEvent
import app.rofoof.features.auth.presentation.verification.viewmodel.VerificationViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import  app.rofoof.R
import app.rofoof.core.component.appbar.TopBar
import app.rofoof.core.firebase.FirebasePhoneAuthManager
import app.rofoof.core.firebase.FirebasePhoneAuthSession
import app.rofoof.core.theme.noColorBackGround
import app.rofoof.features.auth.presentation.verification.viewmodel.VerificationEvents
import kotlinx.coroutines.launch

@Composable
fun VerificationScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,

    viewModel: VerificationViewModel = hiltViewModel()

) {


    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    val ticks = viewModel.formState.ticks
    val error by viewModel.error.collectAsStateWithLifecycle()

    ComposableLifecycle { _, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

            }


            else -> {}

        }
    }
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

                is VerificationEvents.NavigateToComplete -> {
                    navController.navigate(
                        AppScreen.CompleteInfoScreen.route
                    )
                }

                VerificationEvents.NavigateToHome -> {
                    navController.navigate(
                        AppScreen.HomeScreen.route
                    )
                }
            }
        }
    }

    LaunchedEffect(ticks) {
        while (ticks != 0) {
            delay(1000.milliseconds)
            viewModel.onEvent(VerificationEvent.TimerDown)
        }
    }

    Content(
        navController = navController,
        viewModel = viewModel,
        paddingValues = paddingValues,
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: VerificationViewModel,
    paddingValues: PaddingValues,
) {
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val activity = context as? Activity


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
        TopBar  (onBackClick = { navController.popBackStack() })
        Spacer(modifier = Modifier.height(AppMargin.dim32))
        Box(
            modifier = Modifier.size(140.dp), contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_otp_icon),
                contentDescription = null,
                modifier = Modifier.size(120.dp)
            )
        }
        Spacer(modifier = Modifier.height(AppMargin.dim32))

        AuthTittleAndSubTittle(
            tittle = R.string.enter_6_the_6_digit_code_str,
            subTittle = R.string.code_sended_message_str,
            phoneNumber = AppPreferences.getCurrentPhone()?.takeLast(3) ?: ""
        )
        Spacer(modifier = Modifier.height(AppMargin.dim32))


        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                CustomOtp(
                    {
                        viewModel.onEvent(VerificationEvent.Code1Changed(it))
                    },
                    isError = viewModel.formState.codeError1,
                    modifier = Modifier.weight(1.0f)
                )
                Spacer(modifier = Modifier.width(AppMargin.dim8))

                CustomOtp(
                    {
                        viewModel.onEvent(VerificationEvent.Code2Changed(it))
                    },
                    isError = viewModel.formState.codeError2,
                    modifier = Modifier.weight(1.0f)
                )
                Spacer(modifier = Modifier.width(AppMargin.dim8))
                CustomOtp(
                    {
                        viewModel.onEvent(VerificationEvent.Code3Changed(it))
                    },
                    isError = viewModel.formState.codeError3,
                    modifier = Modifier.weight(1.0f)
                )
                Spacer(modifier = Modifier.width(AppMargin.dim8))
                CustomOtp(
                    {
                        viewModel.onEvent(VerificationEvent.Code4Changed(it))
                    },

                    isError = viewModel.formState.codeError4,
                    modifier = Modifier.weight(1.0f)
                )
                Spacer(modifier = Modifier.width(AppMargin.dim8))
                CustomOtp(
                    {
                        viewModel.onEvent(VerificationEvent.Code5Changed(it))
                    },

                    isError = viewModel.formState.codeError5,
                    modifier = Modifier.weight(1.0f)
                )
                Spacer(modifier = Modifier.width(AppMargin.dim8))
                CustomOtp(
                    {
                        viewModel.onEvent(VerificationEvent.Code6Changed(it))
                    },

                    isError = viewModel.formState.codeError6,
                    modifier = Modifier.weight(1.0f)
                )


            }
        }

        Spacer(modifier = Modifier.height(AppMargin.dim32))

        Box(modifier = Modifier.fillMaxWidth()) {
            if (viewModel.formState.ticks == 0) {
                Text(
                    text = stringResource(id = R.string.resend_code_str),
                    style = MaterialTheme.typography.titleLarge,
                    color = colorPrimary,
                    modifier = Modifier
                        .clickable {
                            viewModel.onEvent(VerificationEvent.ResendCode(activity!!))
                        }
                        .align(Alignment.Center)
                )
            } else {
                Column (
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(id = R.string.resend_code_str),
                        style = MaterialTheme.typography.titleLarge,
                        color = colorPrimary
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim6))
                    Text(
                        text = viewModel.formState.time,
                        style = MaterialTheme.typography.titleLarge,
                        color = colorPrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1.0f))

        Spacer(modifier = Modifier.height(AppMargin.dim32))
        if (isLoading) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            CustomRectangleButtonWithText(
                text = stringResource(R.string.continue_str),
                padding = AppMargin.dim0,
                onClick = {
                    viewModel.onEvent(VerificationEvent.Submit)

                },
                modifier = Modifier
                    .fillMaxWidth()
            )

        }
    }
}


@Composable
private fun CustomOtp(
    onValueChange: (String) -> Unit,
    isDone: Boolean = false,
    isError: Boolean,
    modifier: Modifier
) {
    val focusManager = LocalFocusManager.current

    val text = remember {
        mutableStateOf("")
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val focusRequester = remember {
        FocusRequester()
    }

    TextField(
        value = text.value,
        onValueChange = {
            if (it.length <= 1) {
                text.value = it
                onValueChange(it)
            }
            if (it.length == 1) {
                if (!isDone) {
                    focusManager.moveFocus(
                        focusDirection = FocusDirection.Next,
                    )
                }
            }
        },
        placeholder = {
            Text(
                text = "",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxSize()
            )
        },
        textStyle = MaterialTheme.typography.titleLarge,
        interactionSource = interactionSource,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = if (isDone) ImeAction.Done else ImeAction.Next
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        shape = RoundedCornerShape(AppCornerShape.corner12),
        modifier =
            if (isFocused) {
                modifier
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner12),
                        color = colorSilver
                    )
                    .height(AppSize.size48)
                    .focusRequester(focusRequester)
                    .background(
                        color = Color.Transparent,
                        shape = RoundedCornerShape(AppCornerShape.corner12)
                    )
            } else if (isError) {
                modifier
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner12),
                        color = MaterialTheme.colorScheme.error
                    )
                    .background(
                        color = Color.Transparent,
                        shape = RoundedCornerShape(AppCornerShape.corner12)
                    )
                    .height(AppSize.size48)
                    .focusRequester(focusRequester)
            } else {
                modifier
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner12),
                        color = colorSilver
                    )
                    .height(AppSize.size48)
                    .focusRequester(focusRequester)
                    .background(
                        color = Color.Transparent,
                        shape = RoundedCornerShape(AppCornerShape.corner12)
                    )
            }
    )
}