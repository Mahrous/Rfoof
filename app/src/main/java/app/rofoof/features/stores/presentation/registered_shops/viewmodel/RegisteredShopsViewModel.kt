package app.rofoof.features.stores.presentation.registered_shops.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.usecase.GetRegisteredStoresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException

import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class RegisteredShopsViewModel @Inject constructor(
    private val getRegisteredStoresUseCase: GetRegisteredStoresUseCase,

    ) : ViewModel() {


    private val _registeredStoresState =
        mutableStateOf<DataState<List<Store>>>(DataState.Init)
    val registeredStoresState: State<DataState<List<Store>>> =
        _registeredStoresState




    private suspend fun getRegisteredStores() {
        getRegisteredStoresUseCase.execute(Unit).collect {
            _registeredStoresState.value = it
        }
    }


    fun onEvent(event: RegisteredShopsEvent) {
        viewModelScope.launch {

            try {
                when (event) {


                    is RegisteredShopsEvent.GetRegisteredStores -> {
                        getRegisteredStores()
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




}



sealed class RegisteredShopsEvent {

    object GetRegisteredStores : RegisteredShopsEvent()


}