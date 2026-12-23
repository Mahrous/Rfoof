package app.rofoof.features.notification.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.data.response.NotificationsResponseDto
import app.rofoof.features.notification.domain.model.NotificationsResponse
import kotlinx.coroutines.flow.Flow


interface NotificationRepository {
    suspend fun getNotifications(domain: Unit): Flow<DataState<NotificationsResponse>>
    suspend fun markAllNotificationsAsRead(domain: Unit): Flow<DataState<Unit>>
    suspend fun markNotificationAsRead(id: Int): Flow<DataState<Unit>>
    suspend fun registerDeviceForNotifications(
        model: RegisterDeviceRequestDto
    ): Flow<DataState<Unit>>

    suspend fun unregisterDeviceForNotifications(domain: Unit): Flow<DataState<Unit>>


}