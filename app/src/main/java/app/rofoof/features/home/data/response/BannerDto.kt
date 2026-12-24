package app.rofoof.features.home.data.response

import com.google.gson.annotations.SerializedName

data class BannerDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String? = null,
    @SerializedName("title_en") val titleEn: String? = null,
    @SerializedName("title_ar") val titleAr: String? = null,
    @SerializedName("subtitle") val subtitle: String? = null,
    @SerializedName("subtitle_en") val subtitleEn: String? = null,
    @SerializedName("subtitle_ar") val subtitleAr: String? = null,
    @SerializedName("image") val image: String? = null,
    @SerializedName("cover") val cover: String? = null,
    @SerializedName("cta_text") val ctaText: String? = null,
    @SerializedName("cta_text_en") val ctaTextEn: String? = null,
    @SerializedName("cta_text_ar") val ctaTextAr: String? = null,
    @SerializedName("cta_url") val ctaUrl: String? = null,
    @SerializedName("deeplink") val deeplink: String? = null,
    @SerializedName("placement") val placement: String? = null,
    @SerializedName("display_order") val displayOrder: Int? = null,
    @SerializedName("is_active") val isActive: Boolean? = null,
    @SerializedName("show_in_category") val showInCategory: Boolean? = null,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("updated_at") val updatedAt: String? = null
)