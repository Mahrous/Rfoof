package app.rofoof.features.notification.domain.model

data class Notification(
    val id: Int,
    val type: String,
    val title: String,
    val body: String,
    val user: Int,
    val isRead: Boolean,
    val createdAt: String,
)
