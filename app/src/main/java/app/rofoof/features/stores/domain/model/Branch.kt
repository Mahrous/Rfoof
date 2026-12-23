package app.rofoof.features.stores.domain.model

data class Branch(
    val id: Int?,
    val address: String?,
    val latitude: String?,
    val longitude: String?,
    val isOpen: Boolean?,
    val openHours: String?,
)
