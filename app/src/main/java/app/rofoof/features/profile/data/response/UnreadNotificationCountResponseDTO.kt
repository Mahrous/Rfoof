
package app.rofoof.features.profile.data.response

import com.google.gson.annotations.SerializedName

data class UnreadNotificationCountResponseDTO(
    @SerializedName("unread")
    val unread: Int,
)
