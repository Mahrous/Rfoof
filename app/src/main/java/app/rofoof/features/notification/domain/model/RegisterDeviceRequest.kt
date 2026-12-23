package app.rofoof.features.notification.domain.model

data class RegisterDeviceRequest(
    val token: String,
    val platform: String,
    val deviceId: String,
)