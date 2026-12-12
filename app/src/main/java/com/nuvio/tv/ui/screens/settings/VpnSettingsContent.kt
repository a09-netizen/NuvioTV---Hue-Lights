package com.nuvio.tv.ui.screens.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.focus.FocusRequester

/** Built-in VPN engines (WireGuard/OpenVPN) are removed in this low-RAM build. */
@Composable
fun VpnSettingsContent(initialFocusRequester: FocusRequester? = null) = Unit
