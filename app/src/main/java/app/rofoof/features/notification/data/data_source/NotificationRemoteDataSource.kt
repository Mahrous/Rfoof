package app.rofoof.features.notification.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.data.response.NotificationsResponseDto


interface NotificationRemoteDataSource {
    suspend fun getNotifications(token: String): ResponseDto<NotificationsResponseDto>
    suspend fun markAllNotificationsAsRead(token: String): ResponseDto<Unit>
    suspend fun markNotificationAsRead(token: String, id: Int): ResponseDto<Unit>
    suspend fun registerDeviceForNotifications(token: String, model: RegisterDeviceRequestDto): ResponseDto<Unit>
  suspend fun unregisterDeviceForNotifications(token: String, ): ResponseDto<Unit>


}