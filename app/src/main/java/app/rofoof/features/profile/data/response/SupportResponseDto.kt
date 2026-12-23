package app.rofoof.features.profile.data.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupportResponseDto(
    @SerialName("whatsapp_number")
    val whatsappNumber: String,
    @SerialName("instagram_handle")
    val instagramHandle: String,
    @SerialName("chat_url")
    val chatUrl: String,
    @SerialName("phone_number")
    val phoneNumber: String,
    val email: String,
    @SerialName("updated_at")
    val updatedAt: String,
)