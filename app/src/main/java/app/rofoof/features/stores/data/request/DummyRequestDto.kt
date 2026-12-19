package app.rofoof.features.stores.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class DummyRequestDto(
    val device: String="android",

    )