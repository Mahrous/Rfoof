package app.rofoof.features.categories.data.response

import com.google.gson.annotations.SerializedName

data class CategoriesResponseDto(
    @SerializedName("count") val count: Int,
    @SerializedName("next") val next: Int? = null,
    @SerializedName("previous") val previous: Int? = null,
    @SerializedName("results") val results: List<CategoryDto>? = emptyList(),
)