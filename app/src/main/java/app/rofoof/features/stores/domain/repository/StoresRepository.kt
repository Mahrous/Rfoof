package app.rofoof.features.stores.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.stores.data.request.AddFavoriteRequestDto
import app.rofoof.features.stores.data.response.BranchesResponseDto
import app.rofoof.features.stores.data.response.ProductResponseDto
import app.rofoof.features.stores.domain.model.AddAndUpdateBranchRequest
import app.rofoof.features.stores.domain.model.AddAndUpdateProductRequest
import app.rofoof.features.stores.domain.model.AddAndUpdateStoreRequest
import app.rofoof.features.stores.domain.model.Product
import app.rofoof.features.stores.domain.model.ProductsResponse
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import kotlinx.coroutines.flow.Flow


interface StoresRepository {

    suspend fun getStores(model: StoresFilter): Flow<DataState<Stores>>
    suspend fun getStoreDetails(id: String): Flow<DataState<Store>>
    suspend fun getRegisteredStores(): Flow<DataState<List<Store>>>
    suspend fun updateStore( model: AddAndUpdateStoreRequest): Flow<DataState<Unit>>
    suspend fun deleteStore( id: String): Flow<DataState<Unit>>
    suspend fun addFavorite( model: AddFavoriteRequestDto): Flow<DataState<Unit>>

    suspend fun createStore( model: AddAndUpdateStoreRequest): Flow<DataState<Unit>>
    suspend fun addProduct( model: AddAndUpdateProductRequest): Flow<DataState<Unit>>
    suspend fun updateProduct( model: AddAndUpdateProductRequest): Flow<DataState<Unit>>
    suspend fun deleteProduct( id: String): Flow<DataState<Unit>>
    suspend fun getProducts( storeId: String): Flow<DataState<List<Product>>>
    suspend fun getProduct( id: String): Flow<DataState<Product>>
//    suspend fun addBranch( request: AddAndUpdateBranchRequest): Flow<DataState<Unit>>
//    suspend fun updateBranch( request: AddAndUpdateBranchRequest): Flow<DataState<Unit>>
//    suspend fun getBranches( storeId: String): Flow<DataState<BranchesResponseDto>>



}


