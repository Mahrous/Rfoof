package app.rofoof.features.profile.data.response

import com.google.gson.annotations.SerializedName

data class RecentlyViewResponseDto(
    @SerializedName("count")
    val count: Int,

    @SerializedName("next")
    val next: String? = null,

    @SerializedName("previous")
    val previous: String? = null,

    @SerializedName("results")
    val results: List<RecentlyViewDto>? = null,
)