package app.rofoof.features.stores.domain.model


data class AddAndUpdateBranchRequest(
    val isOpen: Boolean,
    val latitude: String,
    val longitude: String,
    val openHours: String,
    val address: String
)