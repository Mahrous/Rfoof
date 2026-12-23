package app.rofoof.features.stores.data.response

import com.google.gson.annotations.SerializedName

data class PaymentMethodDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("icon") val icon: String? = null,
)