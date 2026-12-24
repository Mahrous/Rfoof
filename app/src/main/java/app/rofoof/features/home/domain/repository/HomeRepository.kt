package app.rofoof.features.home.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.home.domain.model.HomeSection
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    suspend fun getHome(domain: Unit): Flow<DataState<List<HomeSection>>>
}