package app.rofoof.features.auth.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.auth.domain.model.Login
import app.rofoof.features.auth.domain.model.User
import app.rofoof.features.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val userRepository: AuthRepository
) : BaseUseCase<Login, Flow<DataState<User>>> {

    override suspend fun execute(input: Login): Flow<DataState<User>> {
        return userRepository.login(input)
    }
}