package app.rofoof.features.profile.domain.model


data class RecentlyViews(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<RecentlyView>,
)
