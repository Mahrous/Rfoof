package app.rofoof.features.notification.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.domain.repository.NotificationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterDeviceForNotificationsUseCase @Inject constructor(
    private val notificationRepository: NotificationRepository
) : BaseUseCase<RegisterDeviceRequestDto, Flow<DataState<Unit>>> {

    override suspend fun execute(input: RegisterDeviceRequestDto): Flow<DataState<Unit>> {
        return notificationRepository.registerDeviceForNotifications(input)
    }
}