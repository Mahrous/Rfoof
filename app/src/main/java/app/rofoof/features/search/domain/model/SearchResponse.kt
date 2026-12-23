package app.rofoof.features.search.domain.model


import app.rofoof.features.stores.domain.model.Store


data class SearchResponse(
    val stores: List<Store> = emptyList(),
    val products: List<Product> = emptyList(),
    val events: List<Event> = emptyList()
)

