
package app.rofoof.features.notification.data.request

import com.google.gson.annotations.SerializedName
import app.rofoof.core.app.AppPreferences

data class RegisterDeviceRequestDto(
    @SerializedName("token")
    val token: String = AppPreferences.getCurrentFCMToken(),

    @SerializedName("platform")
    val platform: String = "android",

    @SerializedName("device_id")
    val device_id: String = "",
)
