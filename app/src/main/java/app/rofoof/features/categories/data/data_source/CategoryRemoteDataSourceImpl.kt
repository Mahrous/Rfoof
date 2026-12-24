package app.rofoof.features.categories.data.data_source


import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.categories.data.response.CategoriesResponseDto
import app.rofoof.features.categories.data.response.CategoryDto
import app.rofoof.features.stores.data.data_source.StoresRemoteDataSource
import app.rofoof.features.stores.data.request.StoresFilterRequestDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto
import app.rofoof.features.stores.domain.model.StoresFilter
import javax.inject.Inject

class CategoryRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : CategoryRemoteDataSource {

    override suspend fun getStoresWithCategory(
        token: String, id: String
    ): ResponseDto<StoresResponseDto> {
        return api.getStoresWithCategory(token = token, id = id)
    }

    override suspend fun getCategories(token: String): ResponseDto<CategoriesResponseDto> {
        return api.getCategories()
    }


}