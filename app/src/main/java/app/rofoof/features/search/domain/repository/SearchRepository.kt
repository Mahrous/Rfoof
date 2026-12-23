package app.rofoof.features.search.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.search.domain.model.SearchResponse
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    suspend fun search(domain: String): Flow<DataState<SearchResponse>>

}