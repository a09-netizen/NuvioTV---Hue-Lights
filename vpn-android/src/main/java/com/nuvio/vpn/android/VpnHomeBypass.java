package com.nuvio.vpn.android;

import android.content.Context;
import java.util.Collection;

/** Zero-overhead no-op (WireGuard/OpenVPN removed). */
public final class VpnHomeBypass {
    private VpnHomeBypass() {}

    public static void set(Context context, Collection<String> addresses) {}
    public static String skipped() { return ""; }
    public static String hint(Context context, String host) { return null; }
    public static boolean fullAppOn(Context context) { return false; }
    public static boolean awaitConnected(Context context, long timeoutMs) { return false; }
}
