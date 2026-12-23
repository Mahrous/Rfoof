package app.rofoof.features.profile.domain.usecase


import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUnreadNotificationsUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<Unit, Flow<DataState<UnreadNotificationCountResponseDTO>>> {

    override suspend fun execute(input: Unit): Flow<DataState<UnreadNotificationCountResponseDTO>> {
        return profileRepository.getUnreadNotifications(input)
    }
}