package app.rofoof.features.profile.presentation.recently_viewed.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.common.DataState
import app.rofoof.features.profile.domain.model.RecentlyViews
import app.rofoof.features.profile.domain.usecase.GetRecentlyViewedUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecentlyViewedViewModel @Inject constructor(
    private val getRecentlyViewedUseCase: GetRecentlyViewedUseCase,

    ) : ViewModel() {


    var formState by mutableStateOf(RecentlyViewedState())
    private val _getRecentlyViewedState = mutableStateOf<DataState<RecentlyViews>>(DataState.Init)
    val getRecentlyViewedState: State<DataState<RecentlyViews>> = _getRecentlyViewedState

    init {
        onEvent(RecentlyViewedEvent.GetRecentlyViewed)
    }


    fun onEvent(event: RecentlyViewedEvent) {
        viewModelScope.launch {
            when (event) {

                is RecentlyViewedEvent.GetRecentlyViewed -> {
                    getRecentlyViewed()
                }


            }
        }
    }

    private suspend fun getRecentlyViewed() {
        getRecentlyViewedUseCase.execute(Unit).collect {
            _getRecentlyViewedState.value = it

        }
    }


}

sealed class RecentlyViewedEvent {

    object GetRecentlyViewed : RecentlyViewedEvent()

}

data class RecentlyViewedState(
    val currentFCMToken: String = AppPreferences.getCurrentFCMToken(),


    )
