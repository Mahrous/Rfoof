package app.rofoof.features.categories.data.request

import app.rofoof.core.app.AppPreferences
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class DummyRequestDto(
    val device: String="android",

    )