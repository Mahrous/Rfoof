package app.rofoof.features.home.domain.model

data class Banner(
    val id: Int,
    val title: String? = null,
    val titleEn: String? = null,
    val titleAr: String? = null,
    val subtitle: String? = null,
    val subtitleEn: String? = null,
    val subtitleAr: String? = null,
    val image: String? = null,
    val cover: String? = null,
    val ctaText: String? = null,
    val ctaTextEn: String? = null,
    val ctaTextAr: String? = null,
    val ctaUrl: String? = null,
    val deeplink: String? = null,
    val placement: String? = null,
    val displayOrder: Int? = null,
    val isActive: Boolean? = null,
    val showInCategory: Boolean? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null
)