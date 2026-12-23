package app.rofoof.features.stores.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import kotlinx.coroutines.flow.Flow


interface StoresRepository {

    suspend fun getStores(model: StoresFilter): Flow<DataState<Stores>>
    suspend fun getStoresWithCategory( id: String): Flow<DataState<Stores>>
    suspend fun getStoreDetails(id: String): Flow<DataState<Store>>
    suspend fun getRegisteredStores(): Flow<DataState<List<Store>>>

}