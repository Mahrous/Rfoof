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
import app.rofoof.core.rout.AppScreen
import app.rofoof.features.auth.domain.model.RefreshRequest
import app.rofoof.features.notification.presentation.viewmodel.NotificationEvent
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.domain.usecase.DeleteUserUseCase
import app.rofoof.features.profile.domain.usecase.GetUnreadNotificationsUseCase
import app.rofoof.features.profile.domain.usecase.LogoutUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getUnreadNotificationsUseCase: GetUnreadNotificationsUseCase,
    private val deleteAccountUseCase: DeleteUserUseCase,
    private val logoutUseCase: LogoutUseCase,



    ) : ViewModel() {


    var formState by mutableStateOf(ProfileState())

    private val _logoutState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val logoutState: State<DataState<Unit>> = _logoutState

    private val _deleteAccountState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val deleteAccountState: State<DataState<Unit>> = _deleteAccountState

    private val _getUnreadNotificationsState =
        mutableStateOf<DataState<UnreadNotificationCountResponseDTO>>(DataState.Init)
    val getUnreadNotificationsState: State<DataState<UnreadNotificationCountResponseDTO>> =
        _getUnreadNotificationsState




    fun onEvent(event: ProfileEvent) {
        viewModelScope.launch {

            try {
                when (event) {


                    is ProfileEvent.OnLanguageChanged -> {
                        formState = formState.copy(currentLanguage = event.language)

                    }

                    is ProfileEvent.IsChangeLanguageBottomSheetOpened -> {
                        formState =
                            formState.copy(isChangeLanguageBottomSheetOpened = event.isChangeLanguageBottomSheetOpened)
                    }

                    is ProfileEvent.IsDeleteAccountDialogOpened -> {
                        formState =
                            formState.copy(isDeleteAccountDialogOpened = event.isDeleteAccountDialogOpened)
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



                    ProfileEvent.Logout -> {
                        logout()
                    }

                    ProfileEvent.GetUnreadNotifications -> {
                        getUnreadNotifications()
                    }

                    ProfileEvent.DeleteAccount -> {
                        deleteAccount()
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

    private suspend fun logout() {
        logoutUseCase.execute(RefreshRequest(AppPreferences.getRefreshToken())).collect {
            _logoutState.value = it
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
    private suspend fun deleteAccount() {
        deleteAccountUseCase.execute(Unit).collect {
            _deleteAccountState.value = it
            if (it is DataState.Success) {
                onEvent(ProfileEvent.IsDeleteAccountDialogOpened(false))
                AppPreferences.logout()
            }
        }
    }

}

sealed class ProfileEvent {

    data class OnLanguageChanged(val language: String) : ProfileEvent()
    data class IsChangeLanguageBottomSheetOpened(val isChangeLanguageBottomSheetOpened: Boolean) : ProfileEvent()
    data class IsDeleteAccountDialogOpened(val isDeleteAccountDialogOpened: Boolean) : ProfileEvent()
    data class IsLogeOutBottomSheetOpened(val isLogeOutBottomSheetOpened: Boolean) : ProfileEvent()
    object RegisterDeviceForNotifications : ProfileEvent()
    object UnregisterDeviceForNotifications : ProfileEvent()
    object GetUnreadNotifications : ProfileEvent()
    object Logout : ProfileEvent()
    object DeleteAccount : ProfileEvent()

}

data class ProfileState(
    val isNotificationAllowed: Boolean = false,
    val isChangeLanguageBottomSheetOpened: Boolean = false,
    val isLogeOutBottomSheetOpened: Boolean = false,
    val isDeleteAccountDialogOpened: Boolean = false,
    val currentLanguage: String = AppPreferences.getLocale(),
    val unReadNotificationsCount: Int = 0,

    )
