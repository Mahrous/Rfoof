package app.rofoof.features.profile.domain.model

data class About(
    val content: String,
    val contentEn: String,
    val contentAr: String,
    val versionLabel: String,
    val buildInfo: String,
    val copyrightText: String,
    val updatedAt: String,
)