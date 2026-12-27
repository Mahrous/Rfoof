package app.rofoof.features.stores.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.stores.data.request.CreateStoreRequestDto
import app.rofoof.features.stores.domain.model.CreateStoreRequest
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import kotlinx.coroutines.flow.Flow


interface StoresRepository {

    suspend fun getStores(model: StoresFilter): Flow<DataState<Stores>>
    suspend fun getStoreDetails(id: String): Flow<DataState<Store>>
    suspend fun getRegisteredStores(): Flow<DataState<List<Store>>>
    suspend fun createStore( model: CreateStoreRequest): Flow<DataState<Unit>>
    suspend fun updateStore( model: CreateStoreRequest): Flow<DataState<Unit>>

}