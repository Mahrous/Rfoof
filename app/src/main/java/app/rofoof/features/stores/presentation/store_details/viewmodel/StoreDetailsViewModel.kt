package app.rofoof.features.stores.presentation.store_details.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.usecase.GetStoreDetailsUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StoreDetailsViewModel @Inject constructor(
    private val storeDetailsUseCase: GetStoreDetailsUseCase,
    private val savedStateHandle: SavedStateHandle

) : ViewModel() {


    var formState by mutableStateOf(StoreDetailsState())

    private val _storeDetailsState = mutableStateOf<DataState<Store>>(DataState.Init)
    val storeDetailsState: State<DataState<Store>> = _storeDetailsState


//    init {
//        val storeID = savedStateHandle.get<String>("storeID") ?: ""
//        if (formState.storeID.isNotEmpty()) {
//            onEvent(StoreDetailsEvent.SetStoreID(storeID))
//        }
//    }


    fun onEvent(event: StoreDetailsEvent) {
        viewModelScope.launch {
            when (event) {


                is StoreDetailsEvent.SetStoreID -> {
                    formState = formState.copy(storeID = event.storeID)
                    getStoreDetails(event.storeID)
                }


            }
        }
    }

    private suspend fun getStoreDetails(storeID: String) {
        storeDetailsUseCase.execute(storeID).collect {
            _storeDetailsState.value = it
        }
    }


}

sealed class StoreDetailsEvent {

    data class SetStoreID(val storeID: String) : StoreDetailsEvent()

}

data class StoreDetailsState(
    val storeID: String = "",


    )
