package app.rofoof.features.home.domain.repository

import app.rofoof.core.common.DataState
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    suspend fun updateFCMToken(domain: Unit): Flow<DataState<Unit>>
}