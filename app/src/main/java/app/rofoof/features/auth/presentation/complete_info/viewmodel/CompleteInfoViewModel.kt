package app.rofoof.features.auth.presentation.complete_info.viewmodel


import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.UiText
import app.rofoof.core.common.DataState
import app.rofoof.core.firebase.FirebasePhoneAuthSession
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
//import app.rofoof.features.profile.domain.model.UpdateProfileRequest
//import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import app.rofoof.features.profile.domain.usecase.UpdateProfileUseCase
import app.rofoof.features.auth.domain.usecase.ValidateEmailUseCase
import app.rofoof.features.auth.domain.usecase.ValidateNameUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class CompleteInfoViewModel @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validateNameUseCase: ValidateNameUseCase,
    private val updateProfileUseCase: UpdateProfileUseCase,

    ) : ViewModel() {

    var formState by mutableStateOf(CompleteInfoState())

    private val _updateProfileState =
        mutableStateOf<DataState<UpdateProfileResponse>>(DataState.Init)
    val updateProfileState: State<DataState<UpdateProfileResponse>> =
        _updateProfileState



    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _events = MutableSharedFlow<CompleteInfoEvents>()
    val events = _events.asSharedFlow()



    fun onEvent(event: CompleteInfoEvent) {

        viewModelScope.launch {
            try {
                when (event) {


                    is CompleteInfoEvent.NameChanged -> {
                        formState = formState.copy(name = event.name)
                        validateName()

                    }

                    is CompleteInfoEvent.EmailChanged -> {
                        formState = formState.copy(email = event.email)
                        validateEmail()
                    }



                    CompleteInfoEvent.Submit -> {

                        if (validateEmail() && validateName()) {
                            updateProfile()
                        }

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




    private suspend fun validateName(): Boolean {
        val nameResult = validateNameUseCase.execute(formState.name)
        formState = formState.copy(nameError = nameResult.errorMessage)
        return nameResult.successful
    }


    private suspend fun validateEmail(): Boolean {
        val emailResult = validateEmailUseCase.execute(formState.email)
        formState = formState.copy(emailError = emailResult.errorMessage)
        return emailResult.successful
    }

    private suspend fun updateProfile() {
        updateProfileUseCase.execute(
            UpdateProfileRequest(
                fullName = formState.name,
                email = formState.email,
                language = AppPreferences.getLocale(),
                notificationsEnabled = true,
            )
        ).collect {
            _updateProfileState.value = it
            if (it is DataState.Success) {
                AppPreferences.storeCurrentUser(it.data.user, true)
                _events.emit(CompleteInfoEvents.NavigateToHome)
            }
        }
    }






}

sealed class CompleteInfoEvent {
    data class NameChanged(val name: String) : CompleteInfoEvent()
    data class EmailChanged(val email: String) : CompleteInfoEvent()
    object Submit : CompleteInfoEvent()

}

data class CompleteInfoState(
    val name: String = AppPreferences.getCurrentUser()?.fullName ?: "",
    val nameError: UiText? = null,
    val email: String = AppPreferences.getCurrentUser()?.email ?: "",
    val emailError: UiText? = null,
)


sealed interface CompleteInfoEvents {
    data object NavigateToHome : CompleteInfoEvents
}