//package app.rofoof.features.profile.presentation.terms.viewmodel
//
//
//import androidx.compose.runtime.State
//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import app.rofoof.core.common.DataState
//import app.rofoof.features.profile.domain.model.StaticPage
//import app.rofoof.features.profile.domain.usecase.GetTermsUseCase
//
//import dagger.hilt.android.lifecycle.HiltViewModel
//import kotlinx.coroutines.launch
//import javax.inject.Inject
//
//@HiltViewModel
//class TermsViewModel @Inject constructor(
//
//    private val termsUseCase: GetTermsUseCase,
//
//    ) : ViewModel() {
//
//
//    private val _termsState =
//        mutableStateOf<DataState<StaticPage>>(DataState.Init)
//    val termsState: State<DataState<StaticPage>> =
//        _termsState
//
//
//    init {
//        onEvent(TermsEvent.GetTerms)
//    }
//
//    fun onEvent(event: TermsEvent) {
//        viewModelScope.launch {
//            when (event) {
//
//
//                TermsEvent.GetTerms -> {
//                    getTerms()
//                }
//            }
//        }
//    }
//
//
//
//    private suspend fun getTerms() {
//        termsUseCase.execute(Unit).collect {
//            _termsState.value = it
//
//        }
//    }
//
//
//}
//
//sealed class TermsEvent {
//
//
//    object GetTerms : TermsEvent()
//}
//
