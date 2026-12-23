package app.rofoof.features.search.domain.model

data class Event(
    val id: Int,
    val name: String? = null,
    val nameEn: String? = null,
    val nameAr: String? = null,
    val logo: String? = null,
    val cover: String? = null,
    val startDate: String? = null,
    val endDate: String? = null,
    val venueName: String? = null,
)