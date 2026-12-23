
package app.rofoof.features.notification.data.response

import com.google.gson.annotations.SerializedName

data class NotificationResponseDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("type")
    val type: String,

    @SerializedName("title")
    val title: String,

    @SerializedName("body")
    val body: String,

    @SerializedName("user")
    val user: Int,

    @SerializedName("is_read")
    val is_read: Boolean,

    @SerializedName("created_at")
    val created_at: String,
)
