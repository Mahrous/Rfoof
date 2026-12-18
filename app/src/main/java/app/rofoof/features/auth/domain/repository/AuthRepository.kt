package app.rofoof.features.auth.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.auth.domain.model.Login
import app.rofoof.features.auth.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(domain: Login): Flow<DataState<User>>
}