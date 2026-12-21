package app.rofoof.core.app

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object GlobalAppState {

    private val _isForcedLogout = MutableStateFlow(false)
    val isForcedLogout: StateFlow<Boolean> = _isForcedLogout

    fun setForcedLogout(value: Boolean) {
        _isForcedLogout.value = value
    }

    fun reset() {
        _isForcedLogout.value = false
    }
}