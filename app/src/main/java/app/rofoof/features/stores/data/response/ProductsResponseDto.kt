package app.rofoof.features.stores.data.response

import com.google.gson.annotations.SerializedName

data class ProductsResponseDto(

    @SerializedName("previous")
    val previous: String?,

    @SerializedName("results")
    val results: List<ProductResponseDto>,

    @SerializedName("count")
    val count: Int,

    @SerializedName("next")
    val next: String?

)
