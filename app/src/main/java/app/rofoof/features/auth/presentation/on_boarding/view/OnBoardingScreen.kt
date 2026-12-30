package app.rofoof.features.auth.presentation.on_boarding.view

import android.app.Activity
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import app.rofoof.R
import app.rofoof.core.component.ComposableLifecycle
import app.rofoof.core.component.buttons.CustomRectangleButtonWithText
import app.rofoof.core.component.textfield.CustomTextFieldWithTitle
import app.rofoof.core.rout.AppScreen
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorPrimary
import app.rofoof.features.auth.presentation.on_boarding.viewmodel.OnBoardingEvent
import app.rofoof.features.auth.presentation.on_boarding.viewmodel.OnBoardingEvents
import app.rofoof.features.auth.presentation.on_boarding.viewmodel.OnBoardingViewModel
import app.rofoof.features.auth.presentation.verification.viewmodel.VerificationEvents
import app.rofoof.features.main.MainEvent
import app.rofoof.features.main.MainViewModel

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@Composable
fun OnBoardingScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope
) {
    val context = LocalContext.current
    val viewModel: OnBoardingViewModel = hiltViewModel()
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))

    BackHandler(true) {
        (context as Activity).finish()
    }
    val error by viewModel.error.collectAsStateWithLifecycle()

    ComposableLifecycle { source, event ->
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

                is OnBoardingEvents.NavigateToVerification -> {
                    navController.navigate(
                        AppScreen.VerificationScreen.route
                    )
                }

                is OnBoardingEvents.PhoneVerifiedAutomatically -> {
                    navController.navigate(
                        AppScreen.HomeScreen.route
                    )
                }
            }
        }
    }

    Content(
        navController = navController,
        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: OnBoardingViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {

    val context = LocalContext.current
    val activity = context as? Activity

    val pages = listOf(
        OnboardingItem(
            app.rofoof.R.drawable.ic_shop_icon,
            stringResource(app.rofoof.R.string.all_stores_in_one_app),
            stringResource(app.rofoof.R.string.onboarding_a_description_str),
            0
        ), OnboardingItem(
            app.rofoof.R.drawable.ic_gift_icon,
            stringResource(app.rofoof.R.string.find_deals_offers),
            stringResource(app.rofoof.R.string.onboarding_b_description_str),
            1
        ), OnboardingItem(
            app.rofoof.R.drawable.ic_bag_icon, stringResource(app.rofoof.R.string.shop_your_way),
            stringResource(R.string.onboarding_c_description_str),
            2
        )
    )

    val pagerState = rememberPagerState {
        pages.size
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F0FA))
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            OnboardingHeader()
            HorizontalPager(
                state = pagerState, modifier = Modifier.weight(1f)
            ) { page ->

                OnboardingPage(
                    item = pages[page]
                )
            }
            PagerIndicator(selected = pagerState.currentPage)
            Spacer(Modifier.height(18.dp))
            PhoneSection(
                viewModel = viewModel,
                onContinueClicked = {

                    activity?.let {
                        viewModel.onEvent(OnBoardingEvent.SendOTP(it))
                    }
                },
                onSkipClicked = {
                    navController.navigate(AppScreen.HomeScreen.route) {
                        popUpTo(AppScreen.OnBoardingScreen.route) {
                            inclusive = true
                        }
                    }
                })
        }
    }


}


@Composable
fun OnboardingHeader() {
    Image(
        painter = painterResource(id = app.rofoof.R.drawable.ic_logo_icon),
        contentDescription = "logo"
    )
}


@Composable
fun OnboardingPage(item: OnboardingItem) {

    Column(
        modifier = Modifier.fillMaxWidth(),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(32.dp))
        Image(
            painter = painterResource(item.image),
            contentDescription = null,
            modifier = Modifier.size(180.dp)
        )
        Spacer(Modifier.height(24.dp))
        Text(
            item.title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Spacer(Modifier.height(12.dp))
        Text(
            item.description,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 40.dp),
            color = Color.Black
        )
    }
}

@Composable
fun PagerIndicator(
    count: Int = 3,
    selected: Int = 0,
    color: Color = Color(0xFF6A00FF),
    unSelectedColor: Color = Color.LightGray
) {
    Row {
        repeat(count) {
            Box(
                Modifier
                    .padding(3.dp)
                    .width(
                        if (it == selected) 22.dp
                        else 8.dp
                    )
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(
                        if (it == selected) color
                        else unSelectedColor
                    )
            )
        }
    }
}

@Composable
fun PhoneSection(
    viewModel: OnBoardingViewModel,
    onContinueClicked: () -> Unit,
    onSkipClicked: () -> Unit
) {
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = 28.dp, topEnd = 28.dp
                )
            )
            .background(Color.White)
            .padding(20.dp)
    ) {

        Text(
            stringResource(R.string.get_started_str),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(Modifier.height(AppMargin.dim20))

        CustomTextFieldWithTitle(
            placeholder = "",
            onValueChange = {
                viewModel.onEvent(OnBoardingEvent.PhoneNumberChanged(it))
            },
            text = viewModel.formState.phoneNumber,
            padding = 0.dp,
            isPhone = true,
            isDone = true,
            isRequired = false,
            singleLine = true,
            isError = viewModel.formState.phoneNumberError != null,
            errorMessage = viewModel.formState.phoneNumberError,
            onCountryCodeChanged = {
                viewModel.onEvent(OnBoardingEvent.AddCountryCode(it))
            },
            countryCode = viewModel.formState.countryCode,
            hint = "***********"
        )


        Spacer(Modifier.height(AppMargin.dim24))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {

            CustomRectangleButtonWithText(
                text = stringResource(R.string.continue_str),
                padding = AppMargin.dim0,
                onClick = onContinueClicked,
                modifier = Modifier
                    .fillMaxWidth()
            )

        }

        Spacer(Modifier.height(AppMargin.dim16))

//        TextButton(
//            onClick = onSkipClicked, modifier = Modifier.align(
//                Alignment.CenterHorizontally
//            )
//        ) {
//            Text(
//                text = stringResource(R.string.skip_for_now_str), color = colorPrimary
//            )
//        }

        Spacer(Modifier.height(18.dp))
    }
}


data class OnboardingItem(
    val image: Int, val title: String, val description: String, val index: Int
)
