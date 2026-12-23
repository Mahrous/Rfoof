package app.rofoof.features.search.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.auth.domain.model.RefreshRequest
import app.rofoof.features.profile.domain.repository.ProfileRepository
import app.rofoof.features.search.domain.model.SearchResponse
import app.rofoof.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchUseCase @Inject constructor(
    private val searchRepository: SearchRepository
) : BaseUseCase<String, Flow<DataState<SearchResponse>>> {

    override suspend fun execute(input: String): Flow<DataState<SearchResponse>> {
        return searchRepository.search(input)
    }
}