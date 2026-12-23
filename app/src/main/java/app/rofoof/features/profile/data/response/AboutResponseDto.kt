package app.rofoof.features.profile.data.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AboutResponseDto(
    val content: String,
    @SerialName("content_en")
    val contentEn: String,
    @SerialName("content_ar")
    val contentAr: String,
    @SerialName("version_label")
    val versionLabel: String,
    @SerialName("build_info")
    val buildInfo: String,
    @SerialName("copyright_text")
    val copyrightText: String,
    @SerialName("updated_at")
    val updatedAt: String,
)