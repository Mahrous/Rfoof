package app.rofoof.features.search.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.search.data.response.SearchResponseDto

interface SearchRemoteDataSource {
    suspend fun search(query: String? = null): ResponseDto<SearchResponseDto>

}