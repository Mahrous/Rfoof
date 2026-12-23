package app.rofoof.features.search.domain.model

data class Event(
    val id: Int,
    val name: String,
    val nameEn: String,
    val nameAr: String,
    val logo: String,
    val cover: String,
    val startDate: String,
    val endDate: String,
    val venueName: String,
)