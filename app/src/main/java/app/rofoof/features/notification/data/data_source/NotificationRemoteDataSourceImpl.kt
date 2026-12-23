package app.rofoof.features.notification.data.data_source

import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.data.response.NotificationsResponseDto
import javax.inject.Inject

class NotificationRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : NotificationRemoteDataSource {
    override suspend fun getNotifications(token: String): ResponseDto<NotificationsResponseDto> {
        return api.getNotifications(token)
    }

    override suspend fun markAllNotificationsAsRead(token: String): ResponseDto<Unit> {
        return api.markAllNotificationsAsRead(token)
    }

    override suspend fun markNotificationAsRead(
        token: String,
        id: Int
    ): ResponseDto<Unit> {
        return api.markNotificationAsRead(token, id)
    }

    override suspend fun registerDeviceForNotifications(
        token: String,
        model: RegisterDeviceRequestDto
    ): ResponseDto<Unit> {
        return api.registerDeviceForNotifications(token, model)
    }

    override suspend fun unregisterDeviceForNotifications(token: String): ResponseDto<Unit> {
        return api.unregisterDeviceForNotifications(token)
    }
}