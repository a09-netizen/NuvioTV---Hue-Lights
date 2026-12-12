package com.nuvio.vpn.android;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.HttpDataSource;

/** Zero-overhead direct DataSource pass-through (WireGuard/OpenVPN removed). */
@UnstableApi
public final class VpnDataSources {
    private VpnDataSources() {}

    public static HttpDataSource.Factory observe(HttpDataSource.Factory upstream) {
        return upstream;
    }

    public static HttpDataSource.Factory route(HttpDataSource.Factory baseline, HttpDataSource.Factory httpOnly) {
        return baseline;
    }
}
