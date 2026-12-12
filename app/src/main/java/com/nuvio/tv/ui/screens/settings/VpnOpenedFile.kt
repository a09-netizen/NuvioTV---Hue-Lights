package com.nuvio.tv.ui.screens.settings

import android.content.Context
import android.content.Intent
import android.net.Uri
import kotlinx.coroutines.flow.MutableStateFlow

/** No-op: built-in VPN engines (WireGuard/OpenVPN) are removed in this low-RAM build. */
object VpnOpenedFile {
    data class Request(val uri: Uri, val openVpn: Boolean)

    val pending = MutableStateFlow<Request?>(null)

    fun offer(context: Context, intent: Intent?): Boolean = false
}
