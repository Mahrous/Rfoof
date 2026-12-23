package app.rofoof.features.profile.presentation.profile.viewmodel


import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.common.DataState
import app.rofoof.features.notification.presentation.viewmodel.NotificationEvent
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.domain.usecase.GetUnreadNotificationsUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getUnreadNotificationsUseCase: GetUnreadNotificationsUseCase,


) : ViewModel() {


    var formState by mutableStateOf(ProfileState())

    private val _logoutState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val logoutState: State<DataState<Unit>> = _logoutState
    private val _getUnreadNotificationsState =
        mutableStateOf<DataState<UnreadNotificationCountResponseDTO>>(DataState.Init)
    val getUnreadNotificationsState: State<DataState<UnreadNotificationCountResponseDTO>> =
        _getUnreadNotificationsState

    fun onEvent(event: ProfileEvent) {
        viewModelScope.launch {

            try {
                when (event) {

                    is ProfileEvent.OnNotificationToggleChanged -> {
                        formState =
                            formState.copy(isNotificationAllowed = event.isNotificationAllowed)
                        if (event.isNotificationAllowed != AppPreferences.getIsNotificationsEnabled()) {
                            if (event.isNotificationAllowed) {
//                                registerDeviceForNotifications()
                            } else {
//                                unregisterDeviceForNotifications()
                            }
                            AppPreferences.storeIsNotificationsEnabled(event.isNotificationAllowed)
                        }
                    }

                    is ProfileEvent.OnLanguageChanged -> {
                        formState = formState.copy(currentLanguage = event.language)

                    }

                    is ProfileEvent.IsChangeLanguageBottomSheetOpened -> {
                        formState =
                            formState.copy(isChangeLanguageBottomSheetOpened = event.isChangeLanguageBottomSheetOpened)
                    }

                    is ProfileEvent.IsLogeOutBottomSheetOpened -> {
                        formState =
                            formState.copy(isLogeOutBottomSheetOpened = event.isLogeOutBottomSheetOpened)
                    }

                    ProfileEvent.RegisterDeviceForNotifications -> {
//                        registerDeviceForNotifications()
                    }

                    ProfileEvent.UnregisterDeviceForNotifications -> {
//                        unregisterDeviceForNotifications()
                    }

                    ProfileEvent.GetAboutApp -> {
//                        getAboutApp()
                    }

                    ProfileEvent.Logout -> {
//                        logout()
                    }

                    ProfileEvent.GetUnreadNotifications -> {
                        getUnreadNotifications()
                    }
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: SocketTimeoutException) {
                Log.e("HomeViewModel", "Socket timeout", exception)
            } catch (exception: Exception) {
                Log.e("HomeViewModel", "Unexpected error", exception)
            }

        }
    }


    private suspend fun getUnreadNotifications() {
        getUnreadNotificationsUseCase.execute(Unit).collect {
            _getUnreadNotificationsState.value = it
            if (it is DataState.Success) {
                formState = formState.copy(unReadNotificationsCount = it.data.unread)
            }
        }
    }

}

sealed class ProfileEvent {

    data class OnNotificationToggleChanged(val isNotificationAllowed: Boolean) : ProfileEvent()
    data class OnLanguageChanged(val language: String) : ProfileEvent()
    data class IsChangeLanguageBottomSheetOpened(val isChangeLanguageBottomSheetOpened: Boolean) :
        ProfileEvent()

    data class IsLogeOutBottomSheetOpened(val isLogeOutBottomSheetOpened: Boolean) : ProfileEvent()
    object RegisterDeviceForNotifications : ProfileEvent()
    object UnregisterDeviceForNotifications : ProfileEvent()
    object GetUnreadNotifications : ProfileEvent()
    object GetAboutApp : ProfileEvent()
    object Logout : ProfileEvent()

}

data class ProfileState(
    val isNotificationAllowed: Boolean = false,
    val isChangeLanguageBottomSheetOpened: Boolean = false,
    val isLogeOutBottomSheetOpened: Boolean = false,
    val currentLanguage: String = "",
    val unReadNotificationsCount: Int = 0,

)
