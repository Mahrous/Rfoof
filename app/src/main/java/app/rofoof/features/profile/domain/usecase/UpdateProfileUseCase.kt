package app.rofoof.features.profile.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import app.rofoof.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<UpdateProfileRequest, Flow<DataState<UpdateProfileResponse>>> {

    override suspend fun execute(input: UpdateProfileRequest): Flow<DataState<UpdateProfileResponse>> {
        return profileRepository.updateProfile(input)
    }
}