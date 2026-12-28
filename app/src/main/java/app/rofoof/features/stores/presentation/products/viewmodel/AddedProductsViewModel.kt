package app.rofoof.features.stores.presentation.products.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.stores.domain.model.Product
import app.rofoof.features.stores.domain.model.ProductsResponse
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.usecase.GetProductsUseCase
import app.rofoof.features.stores.domain.usecase.GetRegisteredStoresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException

import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class AddedProductsViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,

    ) : ViewModel() {


        var formState by mutableStateOf(AddedProductsState())
    private val _registeredStoresState =
        mutableStateOf<DataState<List<Product>>>(DataState.Init)
    val registeredStoresState: State<DataState<List<Product>>> =
        _registeredStoresState




    private suspend fun getAddedProducts() {
        getProductsUseCase.execute(formState.shopId).collect {
            _registeredStoresState.value = it
        }
    }


    fun onEvent(event: AddedProductsEvent) {
        viewModelScope.launch {

            try {
                when (event) {




                    is AddedProductsEvent.SetShopId -> {
                        formState = formState.copy(shopId = event.shopId)
                        getAddedProducts()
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

data class AddedProductsState(
    val shopId: String = "0",
)

sealed class AddedProductsEvent {

    data class SetShopId(val shopId: String) : AddedProductsEvent()


}