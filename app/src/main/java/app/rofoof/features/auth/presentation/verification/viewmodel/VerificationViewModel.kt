package app.rofoof.features.auth.presentation.verification.viewmodel


import android.app.Activity
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.firebase.FirebasePhoneAuthSession
import app.rofoof.features.auth.domain.model.LoginRequest
import app.rofoof.features.auth.domain.model.LoginResponse
import app.rofoof.features.auth.domain.usecase.SignInUseCase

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
class VerificationViewModel @Inject constructor(
    private val signInUseCase: SignInUseCase,

    ) : ViewModel() {


    var formState by mutableStateOf(VerificationState())
    private val authManager = FirebasePhoneAuthSession.authManager


    private val _signInState = mutableStateOf<DataState<LoginResponse>>(DataState.Init)
    val signInState: State<DataState<LoginResponse>> = _signInState




    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _events = MutableSharedFlow<VerificationEvents>()
    val events = _events.asSharedFlow()


    fun onEvent(event: VerificationEvent) {
        viewModelScope.launch {
            try {
                when (event) {


                    is VerificationEvent.Code1Changed -> {
                        formState = formState.copy(code1 = event.code1)
                    }

                    is VerificationEvent.Code2Changed -> {
                        formState = formState.copy(code2 = event.code2)
                    }

                    is VerificationEvent.Code3Changed -> {
                        formState = formState.copy(code3 = event.code3)
                    }

                    is VerificationEvent.Code4Changed -> {
                        formState = formState.copy(code4 = event.code4)
                    }

                    is VerificationEvent.Code5Changed -> {
                        formState = formState.copy(code5 = event.code5)
                    }

                    is VerificationEvent.Code6Changed -> {
                        formState = formState.copy(code6 = event.code6)
                    }


                    is VerificationEvent.Submit -> {
                        if (formState.code1.isEmpty()) {
                            formState = formState.copy(codeError1 = true)
                        }
                        if (formState.code2.isEmpty()) {
                            formState = formState.copy(codeError2 = true)
                        }
                        if (formState.code3.isEmpty()) {
                            formState = formState.copy(codeError3 = true)
                        }
                        if (formState.code4.isEmpty()) {
                            formState = formState.copy(codeError4 = true)
                        }
                        if (formState.code5.isEmpty()) {
                            formState = formState.copy(codeError5 = true)
                        }
                        if (formState.code6.isEmpty()) {
                            formState = formState.copy(codeError6 = true)
                        }

                        val code =
                            formState.code1 + formState.code2 + formState.code3 + formState.code4 + formState.code5 + formState.code6
                        if (code.length == 6) {
                            verifyOTP(code)
                        }
                    }

                    is VerificationEvent.ResendCode -> {
                        resendOtp(event.activity)
                    }

                    is VerificationEvent.SignIn -> {
                        signIn()
                    }


                    is VerificationEvent.TimerDown -> {
                        var ticks = formState.ticks
                        if (ticks > 0) {
                            ticks -= 1
                            formState = formState.copy(ticks = ticks)
                            updateTime()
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



    private suspend fun signIn() {
        signInUseCase.execute(LoginRequest(idToken = AppPreferences.getFireBaseToken())).collect {
            _signInState.value = it
            if (it is DataState.Loading) {
                _isLoading.value = true

            }
            else if (it is DataState.Success) {
                _isLoading.value = false
                Log.e("TAG", "SignIn Response: $it")
                AppPreferences.storeAccessToken(it.data.accessToken)
                AppPreferences.storeRefreshToken(it.data.refreshToken)
                AppPreferences.storeCurrentUser(it.data.user, !it.data.isNewUser)
                    if (it.data.isNewUser)
                        _events.emit(VerificationEvents.NavigateToComplete)
                    else
                        _events.emit(VerificationEvents.NavigateToHome)


            } else if (it is DataState.Failure) {
                _isLoading.value = false
            }

        }
    }



    private fun resendOtp(activity: Activity) {
        clearTimer()

        viewModelScope.launch {
            _error.value = null

            authManager.sendOtp(
                activity = activity,
                phoneNumber = AppPreferences.getCurrentPhone() ?: "",
                onCodeSent = {},
                onAutoVerified = {},
                onError = { message ->
                    viewModelScope.launch {
                        _isLoading.value = false
                        _error.value = message
                    }
                }
            )
        }
    }


    private fun verifyOTP(code: String) {

        if (_isLoading.value) return
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            authManager.verifyOtp(
                code = code,
                onSuccess = {
                    Log.e("TAG", "verifyOTP: id_token old ${AppPreferences.getFireBaseToken()}", )
                    AppPreferences.storeFireBaseToken(it)
                    Log.e("TAG", "verifyOTP: id_token new ${AppPreferences.getFireBaseToken()}", )
                    Log.e("TAG", "verifyOTP: id_token it $it", )

                        onEvent(VerificationEvent.SignIn)


                },
                onError = { message ->
                    viewModelScope.launch {
                        _isLoading.value = false
                        _error.value = message
                    }
                    Log.e("TAG", "Content: err $message ")
                }


            )

        }


    }


    private fun updateTime() {
        val ticks = formState.ticks
        val min = if ((ticks / 60) in 0..9) "0${ticks / 60}" else "${ticks / 60}"
        val sec = if ((ticks % 60) in 0..9) "0${ticks % 60}" else "${ticks % 60}"
        formState = formState.copy(time = "$min:$sec")
    }

    private fun clearTimer() {
        formState = formState.copy(ticks = Constants.TIME_COUNTDOWN)
        formState = formState.copy(time = "01:30")
    }

}

sealed class VerificationEvent {

    data class Code1Changed(val code1: String) : VerificationEvent()
    data class Code2Changed(val code2: String) : VerificationEvent()
    data class Code3Changed(val code3: String) : VerificationEvent()
    data class Code4Changed(val code4: String) : VerificationEvent()
    data class Code5Changed(val code5: String) : VerificationEvent()
    data class Code6Changed(val code6: String) : VerificationEvent()
    object TimerDown : VerificationEvent()
    object Submit : VerificationEvent()
    object SignIn : VerificationEvent()
    data class ResendCode(val activity: Activity) : VerificationEvent()
}

data class VerificationState(
    val code1: String = "",
    val codeError1: Boolean = false,
    val code2: String = "",
    val codeError2: Boolean = false,
    val code3: String = "",
    val codeError3: Boolean = false,
    val code4: String = "",
    val codeError4: Boolean = false,
    val code5: String = "",
    val codeError5: Boolean = false,
    val code6: String = "",
    val codeError6: Boolean = false,

    val ticks: Int = Constants.TIME_COUNTDOWN,
    val time: String = "00:20"
)


sealed interface VerificationEvents {
    data object NavigateToComplete : VerificationEvents
    data object NavigateToHome : VerificationEvents
}