package app.rofoof.features.notification.presentation.view

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import app.rofoof.R
import app.rofoof.core.common.DataState
import app.rofoof.core.component.appbar.MainAppBar
import app.rofoof.core.component.shimer.AnimatedShimmer
import app.rofoof.core.functions.formatDate
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.backgroundColor
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorMainGray
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorRed
import app.rofoof.core.theme.colorSecondary
import app.rofoof.core.theme.colorSilver
import app.rofoof.core.theme.colorWhite
import app.rofoof.core.theme.noColorBackGround

import app.rofoof.features.notification.domain.model.Notification
import app.rofoof.features.notification.presentation.viewmodel.NotificationEvent
import app.rofoof.features.notification.presentation.viewmodel.NotificationViewModel


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NotificationScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope,
    viewModel: NotificationViewModel = hiltViewModel()

) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))



    ComposableLifecycle { _, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {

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


@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun Content(
    navController: NavController,
    viewModel: NotificationViewModel,
    paddingValues: PaddingValues
) {
    val getNotificationState = viewModel.getNotificationState.value


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(bottom = paddingValues.calculateBottomPadding()),
        horizontalAlignment = Alignment.CenterHorizontally,
    )
    {

        Spacer(modifier = Modifier.height(AppMargin.dim24))


        MainAppBar(
            horizontalPadding = AppMargin.dim16,
            title = stringResource(id = R.string.strNotifications),
            onBackClick = { navController.popBackStack() })

        Spacer(modifier = Modifier.height(AppMargin.dim16))

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = AppMargin.dim16)
                .clickable(enabled = viewModel.formState.isMarkALlAsReadAvailable) {
                    viewModel.onEvent(NotificationEvent.MarkAllNotificationsAsRead)
                },
            text = stringResource(id = R.string.strMarkAllAsReed),
            color = colorPrimary,
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.End
        )






        Spacer(modifier = Modifier.height(AppMargin.dim10))

        if (getNotificationState is DataState.Success) {
            Box {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(backgroundColor)
                        .verticalScroll(rememberScrollState())
                        .padding(
                            horizontal = AppMargin.dim16,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    getNotificationState.data.results.forEach { item ->
                        NotificationItem(item = item, onClick = {
                            viewModel.onEvent(NotificationEvent.MarkNotificationAsRead(it))
                        })
                        Spacer(modifier = Modifier.height(AppMargin.dim16))
                    }


                }

                if (viewModel.markNotificationAsReadState.value is DataState.Loading || viewModel.markAllNotificationsAsReadState.value is DataState.Loading) {
                    Dialog(
                        onDismissRequest = {}
                    ) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))

                    }
                }

            }
        } else if (getNotificationState is DataState.Loading) {
            AnimatedShimmer { brush ->
                repeat(10) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16),
                        verticalArrangement = Arrangement.spacedBy(AppMargin.dim12)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(AppSize.size100)
                                .background(brush)
                        )
                        Spacer(
                            modifier = Modifier
                                .height(AppMargin.dim12)
                        )
                    }
                }

            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun NotificationItem(
    item: Notification,
    onClick: (Int) -> Unit = {}
) {


    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                enabled = !item.isRead,
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {

                onClick(item.id)
            }
            .background(if (item.isRead) colorWhite else colorSecondary)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim8, vertical = AppMargin.dim12)
        ) {

            Box(
                modifier = Modifier.padding(top = AppMargin.dim4)
            ) {
                Box(
                    modifier = Modifier
                        .size(AppSize.size35)
                        .background(
                            colorSilver.copy(alpha = 0.5f), shape = RoundedCornerShape(
                                AppCornerShape.corner16
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_notification_icon),
                        contentDescription = "",
                        tint = colorPrimary,
                        modifier = Modifier.size(AppSize.size16)
                    )
                }

            }

            Spacer(modifier = Modifier.width(AppMargin.dim8))


            Column {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = colorBlack,
                    modifier = Modifier
                )

                Spacer(modifier = Modifier.height(AppMargin.dim4))
                Text(
                    text = item.body,
                    style = MaterialTheme.typography.titleSmall,
                    color = colorMainGray,
                )



                Text(
                    text = formatDate(item.createdAt),
                    style = MaterialTheme.typography.titleSmall,
                    color = colorMainGray,
                )


            }


            Spacer(modifier = Modifier.weight(1f))

        }
        if (!item.isRead) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = AppMargin.dim16, end = AppMargin.dim8)
            ) {
                Box(
                    modifier = Modifier
                        .size(AppSize.size8)
                        .background(colorPrimary, shape = CircleShape),

                    )
            }
        }

    }
}
