package app.rofoof.features.stores.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.stores.data.request.AddAndUpdateBranchRequestDto
import app.rofoof.features.stores.data.request.AddAndUpdateProductRequestDto
import app.rofoof.features.stores.data.request.AddAndUpdateStoreRequestDto
import app.rofoof.features.stores.data.request.AddFavoriteRequestDto
import app.rofoof.features.stores.data.request.StoresFilterRequestDto
import app.rofoof.features.stores.data.response.BranchesResponseDto
import app.rofoof.features.stores.data.response.ProductResponseDto
import app.rofoof.features.stores.data.response.ProductsResponseDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto

interface StoresRemoteDataSource {

    suspend fun getStores(
        token: String,
        model: StoresFilterRequestDto
    ): ResponseDto<StoresResponseDto>

    suspend fun getStoresWithCategory(token: String, id: String): ResponseDto<StoresResponseDto>
    suspend fun getStoreDetails(token: String, id: String): ResponseDto<StoreDto>
    suspend fun getRegisteredStores(token: String): ResponseDto<List<StoreDto>>
    suspend fun createStore(token: String, model: AddAndUpdateStoreRequestDto, ): ResponseDto<Unit>
    suspend fun updateStore(token: String, model: AddAndUpdateStoreRequestDto, ): ResponseDto<Unit>
    suspend fun deleteStore(token: String, id: String): ResponseDto<Unit>
    suspend fun addFavorite(token: String, model: AddFavoriteRequestDto): ResponseDto<Unit>


    suspend fun addProduct(token: String, model: AddAndUpdateProductRequestDto): ResponseDto<Unit>
    suspend fun updateProduct(token: String, model: AddAndUpdateProductRequestDto): ResponseDto<Unit>
    suspend fun getProducts(token: String, storeId: String): ResponseDto<List<ProductResponseDto>>
    suspend fun getProduct(token: String, id: String): ResponseDto<ProductResponseDto>
    suspend fun deleteProduct(token: String, id: String): ResponseDto<Unit>


















//
//    suspend fun updateBranch(token: String, storeId: Int, branchId: Int, request: AddAndUpdateBranchRequestDto): ResponseDto<Unit>
//
//    suspend fun addBranch(token: String, storeId: Int, request: AddAndUpdateBranchRequestDto): ResponseDto<Unit>
//
//    suspend fun getBranches(
//        token: String,
//        storeId: Int
//    ): ResponseDto<BranchesResponseDto>

}