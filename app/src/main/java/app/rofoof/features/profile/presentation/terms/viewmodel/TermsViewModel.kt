package app.rofoof.features.profile.presentation.terms.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.profile.domain.model.About
import app.rofoof.features.profile.domain.usecase.TermsUseCase


import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TermsViewModel @Inject constructor(

    private val termsUseCase: TermsUseCase,

    ) : ViewModel() {


    private val _termsState =
        mutableStateOf<DataState<About>>(DataState.Init)
    val termsState: State<DataState<About>> =
        _termsState


    init {
        onEvent(TermsEvent.GetTerms)
    }

    fun onEvent(event: TermsEvent) {
        viewModelScope.launch {
            when (event) {


                TermsEvent.GetTerms -> {
                    getTerms()
                }
            }
        }
    }


    private suspend fun getTerms() {
        termsUseCase.execute(Unit).collect {
            _termsState.value = it

        }
    }


}

sealed class TermsEvent {


    object GetTerms : TermsEvent()
}

