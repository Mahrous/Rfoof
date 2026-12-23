package app.rofoof.features.profile.presentation.terms.view

//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.platform.LocalContext
//import androidx.lifecycle.Lifecycle
//import androidx.navigation.NavController
//import app.rofoof.core.component.ComposableLifecycle
//import app.rofoof.features.main.MainEvent
//import app.rofoof.features.main.MainViewModel
//import kotlinx.coroutines.CoroutineScope
//import androidx.compose.material3.SnackbarHostState
//import androidx.compose.material3.Text
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.res.stringResource
//import androidx.hilt.navigation.compose.hiltViewModel
//import app.rofoof.R
//import app.rofoof.core.common.DataState
//import app.rofoof.core.component.appbar.MainAppBar
//import app.rofoof.core.theme.AppMargin
//import app.rofoof.core.theme.AppSize
//import app.rofoof.core.theme.colorBlack
//import app.rofoof.core.theme.noColorBackGround
//import app.rofoof.features.profile.presentation.profile.viewmodel.ProfileViewModel
//import app.rofoof.features.profile.presentation.terms.viewmodel.TermsViewModel
//
//@Composable
//fun TermsScreen(
//    navController: NavController,
//    mainViewModel: MainViewModel,
//    paddingValues: PaddingValues,
//    viewModel: TermsViewModel = hiltViewModel()
//
//) {
//    val context = LocalContext.current
//    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
//
//
//    ComposableLifecycle { source, event ->
//        when (event) {
//            Lifecycle.Event.ON_CREATE -> {
//
//            }
//
//            else -> {}
//
//        }
//    }
//
//
//    Content(
//        navController = navController,
//        paddingValues = paddingValues,
//        viewModel = viewModel
//    )
//}
//
//
//@Composable
//private fun Content(
//    navController: NavController,
//    paddingValues: PaddingValues,
//    viewModel: TermsViewModel
//
//) {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(noColorBackGround)
//            .verticalScroll(state = rememberScrollState())
//            .padding(bottom = paddingValues.calculateBottomPadding())
//            .padding(horizontal = AppMargin.dim16),
//        horizontalAlignment = Alignment.CenterHorizontally,
//    ) {
//
//        MainAppBar(
//            title = stringResource(id = R.string.strTermsAndConditions),
//            onBackClicked = { navController.popBackStack() })
//
//        Spacer(modifier = Modifier.height(AppMargin.dim32))
//        Image(
//            painter = painterResource(id = R.drawable.ic_logo_on_boarding),
//            modifier = Modifier.size(AppSize.size160, AppSize.size65),
//            contentDescription = null,
//        )
//
//        Spacer(modifier = Modifier.height(AppMargin.dim32))
//        if (viewModel.termsState.value is DataState.Success) {
//            Text(
//                text = (viewModel.termsState.value as DataState.Success).data.content,
//                color = colorBlack,
//                style = MaterialTheme.typography.titleLarge
//            )
//        }
//
//    }
//}

