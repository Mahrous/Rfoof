package app.rofoof.features.notification.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.notification.domain.model.NotificationsResponse
import app.rofoof.features.notification.domain.repository.NotificationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNotificationUseCase @Inject constructor(
    private val notificationRepository: NotificationRepository
) : BaseUseCase<Unit, Flow<DataState<NotificationsResponse>>> {

    override suspend fun execute(input: Unit): Flow<DataState<NotificationsResponse>> {
        return notificationRepository.getNotifications(input)
    }
}