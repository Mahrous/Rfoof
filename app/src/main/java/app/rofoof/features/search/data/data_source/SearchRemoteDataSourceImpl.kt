package app.rofoof.features.search.data.data_source


import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.search.data.response.SearchResponseDto
import javax.inject.Inject

class SearchRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : SearchRemoteDataSource {
    override suspend fun search(query: String?): ResponseDto<SearchResponseDto> {
        return api.search(query)
    }

}