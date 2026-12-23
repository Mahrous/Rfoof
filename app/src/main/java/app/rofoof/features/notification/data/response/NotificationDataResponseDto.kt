
package app.rofoof.features.notification.data.response

import com.google.gson.annotations.SerializedName

data class NotificationDataResponseDto(
    @SerializedName("appointment_id")
    val appointment_id: Int,

    @SerializedName("appointment_number")
    val appointment_number: String,
)
