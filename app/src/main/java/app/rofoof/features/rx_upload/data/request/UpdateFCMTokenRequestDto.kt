package app.rofoof.features.rx_upload.data.request

import app.rofoof.core.app.AppPreferences
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UpdateFCMTokenRequestDto(
    val fcm_token: String = AppPreferences.getCurrentFCMToken(),
    val device: String="android",
    val language: String = AppPreferences.getLocale(),

    )