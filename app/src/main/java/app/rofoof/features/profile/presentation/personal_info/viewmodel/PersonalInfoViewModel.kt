package app.rofoof.features.profile.presentation.personal_info.viewmodel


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
import app.rofoof.core.functions.splitPhoneNumber
import app.rofoof.features.auth.domain.model.ValidatePhoneModel
import app.rofoof.features.auth.domain.usecase.ValidateEmailUseCase
import app.rofoof.features.auth.domain.usecase.ValidateNameUseCase
import app.rofoof.features.auth.domain.usecase.ValidatePhoneNumberUseCase
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import app.rofoof.features.profile.domain.usecase.UpdateProfileUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class PersonalInfoViewModel @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validateNameUseCase: ValidateNameUseCase,
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase,
    private val updateProfileUseCase: UpdateProfileUseCase,

    ) : ViewModel() {


    var formState by mutableStateOf(PersonalInfoState())

    private val _updateProfileState =
        mutableStateOf<DataState<UpdateProfileResponse>>(DataState.Init)
    val updateProfileState: State<DataState<UpdateProfileResponse>> =
        _updateProfileState

    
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
        onEvent(PersonalInfoEvent.AddCountryCode(defaultCode))

    }
    fun onEvent(event: PersonalInfoEvent) {
        viewModelScope.launch {

            try {
                when (event) {


                    is PersonalInfoEvent.NameChanged -> {
                        formState = formState.copy(name = event.name)
                        validateName()

                    }



                    is PersonalInfoEvent.EmailChanged -> {
                        formState = formState.copy(email = event.email)
                        validateEmail()
                    }

                    PersonalInfoEvent.Submit -> {

                        if (validateEmail() && validateName() ) {
                            updateProfile()
                        }

                    }

                    is PersonalInfoEvent.AddCountryCode -> {
                        formState = formState.copy(countryCode = event.countryCode)
                    }
                    is PersonalInfoEvent.PhoneNumberChanged -> {
                        formState = formState.copy(phoneNumber = event.phoneNumber)
                        validatePhone()
                    }

                    is PersonalInfoEvent.UpdateProfile -> {
                        updateProfile()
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
        }
    }


}

sealed class PersonalInfoEvent {
    data class NameChanged(val name: String) : PersonalInfoEvent()
    data class EmailChanged(val email: String) : PersonalInfoEvent()
    object Submit : PersonalInfoEvent()
    object UpdateProfile : PersonalInfoEvent()
    data class PhoneNumberChanged(val phoneNumber: String) : PersonalInfoEvent()
    data class AddCountryCode(val countryCode: String) : PersonalInfoEvent()

}

data class PersonalInfoState(
    val name: String = AppPreferences.getCurrentUser()?.fullName ?: "",
    val nameError: UiText? = null,



    val email: String = AppPreferences.getCurrentUser()?.email ?: "",
    val emailError: UiText? = null,
    val phoneNumber: String = splitPhoneNumber( AppPreferences.getCurrentUser()?.phoneNumber ?: "").second
        ,
    val phoneNumberError: UiText? = null,
    val countryCode: String =  splitPhoneNumber( AppPreferences.getCurrentUser()?.phoneNumber ?: "").first,

    )
