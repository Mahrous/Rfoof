package app.rofoof.features.notification.data.mapper

import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.data.response.NotificationDataResponseDto
import app.rofoof.features.notification.data.response.NotificationsResponseDto
import app.rofoof.features.notification.data.response.NotificationResponseDto
import app.rofoof.features.notification.domain.model.Notification
import app.rofoof.features.notification.domain.model.NotificationData
import app.rofoof.features.notification.domain.model.NotificationsResponse
import app.rofoof.features.notification.domain.model.RegisterDeviceRequest


fun NotificationsResponseDto.mapFromModel() = NotificationsResponse(
    count = this.count,
    next = this.next,
    previous = this.previous,
    results = this.results.map { it.mapFromModel() },
)

fun NotificationResponseDto.mapFromModel() = Notification(
    id = this.id,
    type = this.type,
    title = this.title,
    body = this.body,
    user = this.user,
    isRead = this.is_read,
    createdAt = this.created_at,
)

fun NotificationDataResponseDto.mapFromModel() = NotificationData(
    appointmentId = this.appointment_id,
    appointmentNumber = this.appointment_number,
)

fun NotificationsResponse.mapFromDomain() = NotificationsResponseDto(
    count = this.count,
    next = this.next,
    previous = this.previous,
    results = this.results.map { it.mapFromDomain1() },
)

fun Notification.mapFromDomain1() = NotificationResponseDto(
    id = this.id,
    type = this.type,
    title = this.title,
    body = this.body,
    user = this.user,
    is_read = this.isRead,
    created_at = this.createdAt,
)

fun NotificationData.mapFromDomain1() = NotificationDataResponseDto(
    appointment_id = this.appointmentId,
    appointment_number = this.appointmentNumber,
)

fun RegisterDeviceRequestDto.mapFromModel2() = RegisterDeviceRequest(
    token = this.token,
    platform = this.platform,
    deviceId = this.device_id,
)

fun RegisterDeviceRequest.mapFromDomain2() = RegisterDeviceRequestDto(
    token = this.token,
    platform = this.platform,
    device_id = this.deviceId,
)