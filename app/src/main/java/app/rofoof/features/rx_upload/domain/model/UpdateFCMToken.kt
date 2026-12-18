package app.rofoof.features.rx_upload.domain.model

import app.rofoof.core.app.AppPreferences
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UpdateFCMToken(
    val language: String = AppPreferences.getLocale(),

    )