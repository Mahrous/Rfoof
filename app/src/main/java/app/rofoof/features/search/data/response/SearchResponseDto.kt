package app.rofoof.features.search.data.response


import app.rofoof.features.stores.data.response.StoreDto
import com.google.gson.annotations.SerializedName
import com.squareup.moshi.JsonClass

data class SearchResponseDto(
    @SerializedName("stores")
    val stores: List<StoreDto> = emptyList(),

    @SerializedName("products")
    val products: List<ProductDto> = emptyList(),

    @SerializedName("events")
    val events: List<EventDto> = emptyList()
)