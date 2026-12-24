package app.rofoof.features.home.presentation.viewmodel

import android.net.Uri
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.common.DataState
import app.rofoof.features.home.domain.model.HomeSection
import app.rofoof.features.home.domain.usecase.GetHomeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getHomeUseCase: GetHomeUseCase,

    ) : ViewModel() {


    var formState by mutableStateOf(HomeState())
    private val _getHomeState = mutableStateOf<DataState<List<HomeSection>>>(DataState.Init)
    val getHomeState: State<DataState<List<HomeSection>>> = _getHomeState

    var capturedImageUri by
    mutableStateOf<Uri>(Uri.EMPTY)

    init {
        onEvent(HomeEvent.GetHome)
    }

    fun onEvent(event: HomeEvent) {
        viewModelScope.launch {
            when (event) {

                is HomeEvent.GetHome -> {
                    getHome()
                }


            }
        }
    }

    private suspend fun getHome() {

        getHomeUseCase.execute(Unit).collect {
            _getHomeState.value = it

        }
    }


}

sealed class HomeEvent {

    object GetHome : HomeEvent()

}

data class HomeState(
    val currentFCMToken: String = AppPreferences.getCurrentFCMToken(),


    )
