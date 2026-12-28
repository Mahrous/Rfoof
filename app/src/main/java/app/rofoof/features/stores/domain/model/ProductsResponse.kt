package app.rofoof.features.stores.domain.model



data class ProductsResponse(

    val previous: String?,
    val results: List<Product>,
    val count: Int,
    val next: String?

)
