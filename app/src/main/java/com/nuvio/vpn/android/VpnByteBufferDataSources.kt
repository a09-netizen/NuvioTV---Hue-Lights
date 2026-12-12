@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.nuvio.vpn.android

import androidx.media3.datasource.HttpDataSource

/** Direct pass-through: WireGuard/OpenVPN engines are stripped for low-RAM devices. */
internal object VpnByteBufferDataSources {
    fun observe(upstream: HttpDataSource.Factory): HttpDataSource.Factory = upstream
}
