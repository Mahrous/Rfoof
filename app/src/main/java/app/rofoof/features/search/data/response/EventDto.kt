package app.rofoof.features.search.data.response

import com.google.gson.annotations.SerializedName

data class EventDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String? = null,
    @SerializedName("name_en") val nameEn: String? = null,
    @SerializedName("name_ar") val nameAr: String? = null,
    @SerializedName("logo") val logo: String? = null,
    @SerializedName("cover") val cover: String? = null,
    @SerializedName("start_date") val startDate: String? = null,
    @SerializedName("end_date") val endDate: String? = null,
    @SerializedName("venue_name") val venueName: String? = null,
)