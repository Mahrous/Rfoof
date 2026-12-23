package app.rofoof.features.profile.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.auth.domain.model.RefreshRequest
import app.rofoof.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<RefreshRequest, Flow<DataState<Unit>>> {

    override suspend fun execute(input: RefreshRequest): Flow<DataState<Unit>> {
        return profileRepository.logOut(input)
    }
}