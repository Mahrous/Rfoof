package app.rofoof.features.notification.presentation.viewmodel

import android.net.Uri
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.common.DataState
import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.domain.model.NotificationsResponse
import app.rofoof.features.notification.domain.usecase.GetNotificationUseCase
import app.rofoof.features.notification.domain.usecase.MarkAllNotificationsAsReadUseCase
import app.rofoof.features.notification.domain.usecase.MarkNotificationAsReadUseCase
import app.rofoof.features.notification.domain.usecase.RegisterDeviceForNotificationsUseCase
import app.rofoof.features.notification.domain.usecase.UnregisterDeviceForNotificationsUseCase
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.domain.usecase.GetUnreadNotificationsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class NotificationViewModel @Inject constructor(
    private val getNotificationUseCase: GetNotificationUseCase,
    private val markAllNotificationsAsReadUseCase: MarkAllNotificationsAsReadUseCase,
    private val markNotificationAsReadUseCase: MarkNotificationAsReadUseCase,
    private val registerDeviceForNotificationsUseCase: RegisterDeviceForNotificationsUseCase,
    private val unregisterDeviceForNotificationsUseCase: UnregisterDeviceForNotificationsUseCase,
    private val getUnreadNotificationsUseCase: GetUnreadNotificationsUseCase,


    ) : ViewModel() {


    var formState by mutableStateOf(NotificationState())

    private val _getNotificationState =
        mutableStateOf<DataState<NotificationsResponse>>(DataState.Init)
    val getNotificationState: State<DataState<NotificationsResponse>> = _getNotificationState


    private val _markAllNotificationsAsReadState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val markAllNotificationsAsReadState: State<DataState<Unit>> = _markAllNotificationsAsReadState
    private val _getUnreadNotificationsState =
        mutableStateOf<DataState<UnreadNotificationCountResponseDTO>>(DataState.Init)
    val getUnreadNotificationsState: State<DataState<UnreadNotificationCountResponseDTO>> =
        _getUnreadNotificationsState


    private val _markNotificationAsReadState =
        mutableStateOf<DataState<Unit>>(DataState.Init)
    val markNotificationAsReadState: State<DataState<Unit>> =
        _markNotificationAsReadState

    private val _registerDeviceForNotificationsState =
        mutableStateOf<DataState<Unit>>(DataState.Init)
    val registerDeviceForNotificationsState: State<DataState<Unit>> =
        _registerDeviceForNotificationsState

    private val _unregisterDeviceForNotificationsState =
        mutableStateOf<DataState<Unit>>(DataState.Init)
    val unregisterDeviceForNotificationsState: State<DataState<Unit>> =
        _unregisterDeviceForNotificationsState


    init {
        onEvent(NotificationEvent.GetNotification)
    }


    var capturedImageUri by
    mutableStateOf<Uri>(Uri.EMPTY)


    fun onEvent(event: NotificationEvent) {
        viewModelScope.launch {
            try {
                when (event) {
                    is NotificationEvent.GetNotification -> {
                        getNotification()
                        getUnreadNotifications()
                    }

                    is NotificationEvent.MarkAllNotificationsAsRead -> {
                        markAllNotificationsAsRead()
                    }

                    is NotificationEvent.MarkNotificationAsRead -> {
                        markNotificationAsRead(event.id)
                    }

                    is NotificationEvent.RegisterDeviceForNotifications -> {
                        registerDeviceForNotifications()
                    }

                    is NotificationEvent.UnregisterDeviceForNotifications -> {
                        unregisterDeviceForNotifications()
                    }

                }
            }catch (exception: CancellationException) {
                throw exception
            } catch (exception: SocketTimeoutException)  {
                Log.e("HomeViewModel", "Socket timeout", exception)
            } catch (exception: Exception) {
                Log.e("HomeViewModel", "Unexpected error", exception)
            }

        }
    }

    private suspend fun getNotification() {
        getNotificationUseCase.execute(Unit).collect {
            _getNotificationState.value = it


        }
    }

    private suspend fun getUnreadNotifications() {
        getUnreadNotificationsUseCase.execute(Unit).collect {
            _getUnreadNotificationsState.value = it
            if (it is DataState.Success) {
                formState = if (it.data.unread > 0) {
                    formState.copy(isMarkALlAsReadAvailable = true)
                } else {
                    formState.copy(isMarkALlAsReadAvailable = false)

                }
            }
        }
    }

    private suspend fun markAllNotificationsAsRead() {
        markAllNotificationsAsReadUseCase.execute(Unit).collect {
            _markAllNotificationsAsReadState.value = it
            if (it is DataState.Success) {
                onEvent(NotificationEvent.GetNotification)
            }

        }
    }


    private suspend fun markNotificationAsRead(id: Int) {
        markNotificationAsReadUseCase.execute(id).collect {
            _markNotificationAsReadState.value = it
            if (it is DataState.Success) {
                onEvent(NotificationEvent.GetNotification)
            }

        }
    }


    private suspend fun registerDeviceForNotifications() {
        registerDeviceForNotificationsUseCase.execute(RegisterDeviceRequestDto()).collect {
            _registerDeviceForNotificationsState.value = it

        }
    }

    private suspend fun unregisterDeviceForNotifications() {
        unregisterDeviceForNotificationsUseCase.execute(Unit).collect {
            _unregisterDeviceForNotificationsState.value = it

        }
    }


}

sealed class NotificationEvent {
    object GetNotification : NotificationEvent()
    object MarkAllNotificationsAsRead : NotificationEvent()
    data class MarkNotificationAsRead(val id: Int) : NotificationEvent()
    object RegisterDeviceForNotifications : NotificationEvent()
    object UnregisterDeviceForNotifications : NotificationEvent()

}

data class NotificationState(
    val currentFCMToken: String = AppPreferences.getCurrentFCMToken(),
    val isMarkALlAsReadAvailable: Boolean = false,


    )
