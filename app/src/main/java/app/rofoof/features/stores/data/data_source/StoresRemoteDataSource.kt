package app.rofoof.features.stores.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.stores.data.request.CreateStoreRequestDto
import app.rofoof.features.stores.data.request.StoresFilterRequestDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto
import app.rofoof.features.stores.domain.model.StoresFilter
import okhttp3.MultipartBody

interface StoresRemoteDataSource {

    suspend fun getStores(
        token: String,
        model: StoresFilterRequestDto
    ): ResponseDto<StoresResponseDto>

    suspend fun getStoresWithCategory(token: String, id: String): ResponseDto<StoresResponseDto>
    suspend fun getStoreDetails(token: String, id: String): ResponseDto<StoreDto>
    suspend fun getRegisteredStores(token: String): ResponseDto<List<StoreDto>>
    suspend fun createStore(
        token: String,
        model: CreateStoreRequestDto,
    ): ResponseDto<Unit>

    suspend fun updateStore(
        token: String,
        model: CreateStoreRequestDto,
    ): ResponseDto<Unit>


}