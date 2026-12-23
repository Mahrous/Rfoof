package app.rofoof.features.profile.data.response

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AboutResponseDto(
    @SerializedName("content")
    val content: String?,
    @SerializedName("content_en")
    val contentEn: String?,
    @SerializedName("content_ar")
    val contentAr: String?,
    @SerializedName("version_label")
    val versionLabel: String?,
    @SerializedName("build_info")
    val buildInfo: String?,
    @SerializedName("copyright_text")
    val copyrightText: String?,
    @SerializedName("updated_at")
    val updatedAt: String?,
)