package app.rofoof.features.categories.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.categories.data.response.CategoriesResponseDto
import app.rofoof.features.stores.data.response.StoresResponseDto

interface CategoryRemoteDataSource {

    suspend fun getStoresWithCategory(token: String, id: String): ResponseDto<StoresResponseDto>
    suspend fun getCategories(token: String): ResponseDto<CategoriesResponseDto>







}