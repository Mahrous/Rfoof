package app.rofoof.features.auth.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.auth.domain.model.LoginRequest
import app.rofoof.features.auth.domain.model.LoginResponse
import app.rofoof.features.auth.domain.model.User
import app.rofoof.features.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val userRepository: AuthRepository
) : BaseUseCase<LoginRequest, Flow<DataState<LoginResponse>>> {

    override suspend fun execute(input: LoginRequest): Flow<DataState<LoginResponse>> {
        return userRepository.login(input)
    }
}