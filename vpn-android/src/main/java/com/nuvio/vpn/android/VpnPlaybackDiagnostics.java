package com.nuvio.vpn.android;

/** Zero-overhead diagnostics stub (WireGuard/OpenVPN removed). */
public final class VpnPlaybackDiagnostics {
    private VpnPlaybackDiagnostics() {}

    public static String playbackSample(String source) {
        return "OFF/direct";
    }

    public static String appCpuSample() {
        return "app_cpu_pct_of_one_core=unavailable; cpu_window_ms=0; cpu_scope=app_only_excludes_children";
    }
}
