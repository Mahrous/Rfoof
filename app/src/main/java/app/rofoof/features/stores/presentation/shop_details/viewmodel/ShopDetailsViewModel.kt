package app.rofoof.features.stores.presentation.shop_details.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.usecase.DeleteStoreUseCase
import app.rofoof.features.stores.domain.usecase.GetStoreDetailsUseCase
import app.rofoof.features.stores.presentation.store_details.viewmodel.StoreDetailsEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException

import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class ShopDetailsViewModel @Inject constructor(
    private val storeDetailsUseCase: GetStoreDetailsUseCase,

    ) : ViewModel() {


    private val _shopDetailsState = mutableStateOf<DataState<Store>>(DataState.Init)
    val shopDetailsState: State<DataState<Store>> = _shopDetailsState




    var formState by mutableStateOf(ShopDetailsState())


    private suspend fun getShopDetails() {
        storeDetailsUseCase.execute(formState.shopId).collect {
            _shopDetailsState.value = it
            if (it is DataState.Success) {
                formState = formState.copy(shopName = it.data.name ?: "")
            }
        }
    }

    fun onEvent(event: ShopDetailsEvent) {
        viewModelScope.launch {

            try {
                when (event) {
                    ShopDetailsEvent.GetShopDetails -> {
                        getShopDetails()
                    }

                    is ShopDetailsEvent.SetShopID -> {
                        formState = formState.copy(shopId = event.shopId)
                        getShopDetails()
                    }
                    is ShopDetailsEvent.SetShopName -> {
                        formState = formState.copy(shopName = event.shopName)
                    }

                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: SocketTimeoutException) {
                Log.e("HomeViewModel", "Socket timeout", exception)
            } catch (exception: Exception) {
                Log.e("HomeViewModel", "Unexpected error", exception)
            }

        }
    }


}

data class ShopDetailsState(
    val shopId: String = "",
    val shopName: String = "",

    )

sealed class ShopDetailsEvent {

   object GetShopDetails: ShopDetailsEvent()
    data class SetShopID(val shopId: String) : ShopDetailsEvent()
    data class SetShopName(val shopName: String) : ShopDetailsEvent()


}