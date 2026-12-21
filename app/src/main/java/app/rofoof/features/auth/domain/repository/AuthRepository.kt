package app.rofoof.features.auth.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.auth.domain.model.LoginRequest
import app.rofoof.features.auth.domain.model.LoginResponse
import app.rofoof.features.auth.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(domain: LoginRequest): Flow<DataState<LoginResponse>>
}