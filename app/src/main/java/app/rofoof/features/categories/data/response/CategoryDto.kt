package app.rofoof.features.categories.data.response

import com.google.gson.annotations.SerializedName

data class CategoryDto(
    @SerializedName("id") val id: Int,

    @SerializedName("name") val name: String,

    @SerializedName("name_en") val nameEn: String,

    @SerializedName("name_ar") val nameAr: String,

    @SerializedName("icon") val icon: String
)