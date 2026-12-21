package app.rofoof.features.auth.presentation.on_boarding.viewmodel

import android.app.Activity
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.UiText
import app.rofoof.core.firebase.FirebasePhoneAuthSession
import app.rofoof.features.auth.domain.model.ValidatePhoneModel
import app.rofoof.features.auth.domain.usecase.ValidatePhoneNumberUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnBoardingViewModel @Inject constructor(
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase,

    ) : ViewModel() {


    private val authManager = FirebasePhoneAuthSession.authManager

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _events = MutableSharedFlow<OnBoardingEvents>()
    val events = _events.asSharedFlow()


    var formState by mutableStateOf(OnBoardingState())



    init {
        val defaultCode=when(AppPreferences.getCurrentCountry()){

            "Saudi Arabia"->{
                "+966"
            }
            "السعودية"->{
                "+966"
            }
            "UAE"->{
                "+971"
            }
            "الامارات"->{
                "+971"
            }
            "Egypt"->{
                "+20"
            }
            "مصر"->{
                "+20"
            }
            else ->{
                "+971"
            }
        }
        onEvent(OnBoardingEvent.AddCountryCode(defaultCode))

    }


    fun onEvent(event: OnBoardingEvent) {
        viewModelScope.launch {
            when (event) {

                is OnBoardingEvent.PhoneNumberChanged -> {
                    formState = formState.copy(phoneNumber = event.phoneNumber)
                    validatePhone()

                }

                is OnBoardingEvent.AddCountryCode -> {
                    formState = formState.copy(countryCode = event.countryCode)
                }

               is OnBoardingEvent.SendOTP -> {
                   Log.e("TAG", "onEvent: SendOTP", )
                     sendOtp(event.activity)
                }
            }
        }
    }



   private fun sendOtp(
        activity: Activity,
    ) {
        if (_isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            authManager.sendOtp(
                activity = activity,
                phoneNumber = formState.countryCode + formState.phoneNumber,
                onCodeSent = {
                    viewModelScope.launch {
                        _isLoading.value = false
                        _events.emit(OnBoardingEvents.NavigateToVerification)
                    }


                },
                onAutoVerified = { idToken ->
                    viewModelScope.launch {
                        _isLoading.value = false
                        _events.emit(
                            OnBoardingEvents.PhoneVerifiedAutomatically(idToken)
                        )
                    }
                },
                onError = { message ->
                    viewModelScope.launch {
                        _isLoading.value = false
                        _error.value = message

                        Log.e("TAG", "sendOtp viewModelScope:$message ", )

                    }

                    Log.e("TAG", "sendOtp :$message ", )

                }
            )
        }
    }




    private suspend fun validatePhone(): Boolean {
        val phoneResult = validatePhoneNumberUseCase.execute(
            ValidatePhoneModel(
                formState.countryCode,
                formState.phoneNumber
            ),
        )
        formState = formState.copy(phoneNumberError = phoneResult.errorMessage)
        return phoneResult.successful
    }


}

sealed class OnBoardingEvent {

    data class PhoneNumberChanged(val phoneNumber: String) : OnBoardingEvent()
    data class  SendOTP (val activity: Activity) : OnBoardingEvent()
    data class AddCountryCode(val countryCode: String) : OnBoardingEvent()

}

data class OnBoardingState(
    val phoneNumber: String = "",
    val phoneNumberError: UiText? = null,
    val countryCode: String = "+971",


    )


sealed interface OnBoardingEvents {
    data object NavigateToVerification : OnBoardingEvents
    data class PhoneVerifiedAutomatically(val idToken: String) : OnBoardingEvents
}