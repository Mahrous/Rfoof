package app.rofoof.features.profile.presentation.about.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.profile.domain.model.About
import app.rofoof.features.profile.domain.usecase.AboutUseCase


import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AboutViewModel @Inject constructor(

    private val aboutUseCase: AboutUseCase,

    ) : ViewModel() {


    private val _aboutState =
        mutableStateOf<DataState<About>>(DataState.Init)
    val aboutState: State<DataState<About>> =
        _aboutState


    init {
        onEvent(AboutEvent.GetAbout)
    }

    fun onEvent(event: AboutEvent) {
        viewModelScope.launch {
            when (event) {


                AboutEvent.GetAbout -> {
                    getAbout()
                }
            }
        }
    }


    private suspend fun getAbout() {
        aboutUseCase.execute(Unit).collect {
            _aboutState.value = it

        }
    }


}

sealed class AboutEvent {


    object GetAbout : AboutEvent()
}

