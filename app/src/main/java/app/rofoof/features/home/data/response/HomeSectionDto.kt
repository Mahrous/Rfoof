package app.rofoof.features.home.data.response

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

data class HomeSectionDto(
    @SerializedName("type") val type: String,

    @SerializedName("title") val title: String,

    @SerializedName("style") val style: String,

    @SerializedName("data") val data: JsonElement
)