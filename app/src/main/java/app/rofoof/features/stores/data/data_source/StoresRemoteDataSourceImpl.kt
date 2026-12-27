package app.rofoof.features.stores.data.data_source


import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.stores.data.request.CreateStoreRequestDto
import app.rofoof.features.stores.data.request.StoresFilterRequestDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto
import app.rofoof.features.stores.domain.model.StoresFilter
import javax.inject.Inject

class StoresRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : StoresRemoteDataSource {
    override suspend fun getStores(
        token: String, model: StoresFilterRequestDto
    ): ResponseDto<StoresResponseDto> {
        return api.getStores(
            token = token,
            isTop = model.isTop,
            isRecommended = model.isRecommended,
            isOffers = model.isOffers,
            isTrending = model.isTrending,
            isRecentlyAdded = model.isRecentlyAdded,
        )
    }

    override suspend fun getStoresWithCategory(
        token: String, id: String
    ): ResponseDto<StoresResponseDto> {
        return api.getStoresWithCategory(token = token, id = id)
    }

    override suspend fun getStoreDetails(
        token: String, id: String
    ): ResponseDto<StoreDto> {
        return api.getStoreDetails(token = token, id = id)
    }

    override suspend fun getRegisteredStores(token: String): ResponseDto<List<StoreDto>> {
        return api.getRegisteredStores(token = token)
    }

    override suspend fun createStore(
        token: String,
        model: CreateStoreRequestDto
    ): ResponseDto<Unit> {
        return api.createStore(token = token, model = model)
    }


}