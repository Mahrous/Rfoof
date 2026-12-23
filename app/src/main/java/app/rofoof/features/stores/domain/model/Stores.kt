package app.rofoof.features.stores.domain.model

data class Stores(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Store>,
)
