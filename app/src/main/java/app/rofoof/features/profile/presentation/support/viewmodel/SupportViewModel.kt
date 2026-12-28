package app.rofoof.features.profile.presentation.support.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.profile.domain.model.Support
import app.rofoof.features.profile.domain.usecase.SupportUseCase


import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SupportViewModel @Inject constructor(

    private val supportUseCase: SupportUseCase,

    ) : ViewModel() {


        var formState by mutableStateOf(SupportState())
    private val _supportState =
        mutableStateOf<DataState<Support>>(DataState.Init)
    val supportState: State<DataState<Support>> = _supportState


    init {
        onEvent(SupportEvent.GetSupport)
    }

    fun onEvent(event: SupportEvent) {
        viewModelScope.launch {
            when (event) {


                SupportEvent.GetSupport -> {
                    getSupport()
                }
            }
        }
    }


    private suspend fun getSupport() {
        supportUseCase.execute(Unit).collect {
            _supportState.value = it
            if (it is DataState.Success) {
                formState = formState.copy(
                    whatsappNumber = it.data.whatsappNumber,
                    instagramHandle = it.data.instagramHandle,
                    chatUrl = it.data.chatUrl,
                    phoneNumber = it.data.phoneNumber,
                    email = it.data.email
                )
            }

        }
    }


}

data class SupportState(
    val whatsappNumber: String = "",
    val instagramHandle: String="",
    val chatUrl: String = "",
    val phoneNumber: String = "",
    val email: String = "",
)
sealed class SupportEvent {


    object GetSupport : SupportEvent()
}

