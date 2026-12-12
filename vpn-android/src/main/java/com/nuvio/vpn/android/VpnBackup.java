package com.nuvio.vpn.android;

import android.content.Context;

/** Pass-through backup cache helper (WireGuard/OpenVPN removed). */
public final class VpnBackup {
    public static final String KEY = "vpn_profiles_v1";

    private VpnBackup() {}

    public static String exportSetup() throws Exception { return ""; }
    public static String exportSetup(Context context) throws Exception { return ""; }
    public static void restoreSetup(String json) throws Exception {}
    public static void restoreSetup(Context context, String encoded) throws Exception {}
    public static String prepareExport(String legacySnapshot) throws Exception { return ""; }
    public static String prepareExport(Context context, String legacySnapshot) throws Exception { return ""; }
    public static String sealCache(String json) throws Exception { return json == null ? "" : json; }
    public static String openCache(String json) throws Exception { return json == null ? "" : json; }
}
