package app.rofoof.features.notification.domain.model

data class NotificationsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Notification>,
)
