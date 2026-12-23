package app.rofoof.features.stores.presentation.store_details.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.features.stores.domain.model.Category

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StoreDetailsViewModel @Inject constructor(


    ) : ViewModel() {


    var formState by mutableStateOf(StoreDetailsState())




    fun onEvent(event: StoreDetailsEvent) {
        viewModelScope.launch {
            when (event) {


                is StoreDetailsEvent.ChangeDummy -> {
                    formState = formState.copy(dummy = event.dummy)
                }


            }
        }
    }




}

sealed class StoreDetailsEvent {

    data class ChangeDummy(val dummy: String) : StoreDetailsEvent()

}

data class StoreDetailsState(
    val dummy: String = "Mahrous",



    )
