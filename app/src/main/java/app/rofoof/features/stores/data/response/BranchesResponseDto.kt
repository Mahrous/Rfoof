package app.rofoof.features.stores.data.response

import com.google.gson.annotations.SerializedName

data class BranchesResponseDto(
    @SerializedName("previous")
    val previous: String?,
)
