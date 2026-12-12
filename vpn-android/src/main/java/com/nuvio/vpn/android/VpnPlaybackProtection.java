package com.nuvio.vpn.android;

import android.content.Context;
import com.nuvio.vpn.core.ProtectionMode;
import com.nuvio.vpn.core.StreamRoutePolicy;
import java.io.IOException;
import java.net.URI;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/** Zero-overhead pass-through: WireGuard and OpenVPN engines are removed in this low-RAM build. */
public final class VpnPlaybackProtection {
    private static final AutoCloseable NO_OP_CLOSEABLE = () -> {};
    public static volatile Consumer<String> diagnostics;
    private static volatile int activeUserProfile = 1;

    private VpnPlaybackProtection() {}

    public static final class NativeProxy implements AutoCloseable {
        public String address() { return ""; }
        @Override public void close() {}
    }

    public static String reportLine() { return "VPN: removed (low-RAM build)"; }
    public static StreamRoutePolicy.Route playbackRoute(URI uri, ProtectionMode mode) { return StreamRoutePolicy.Route.DIRECT; }
    public static int activeUserProfile() { return activeUserProfile; }
    public static void setActiveUserProfile(int id) { activeUserProfile = id; }
    public static void initializeActiveUserProfile(int id) { activeUserProfile = id; }
    public static void removeUserProfile(int id) throws IOException {}
    public static long settingsRevision() { return 0L; }
    public static boolean isOn() { return false; }
    public static String requireUniformHttpRouting() throws IOException { return null; }
    public static AutoCloseable observeSettings(Runnable listener) { return NO_OP_CLOSEABLE; }
    public static long networkRecoveryRevision() { return 0L; }
    public static AutoCloseable observeNetworkRecovery(Runnable listener) { return NO_OP_CLOSEABLE; }
    public static AutoCloseable observeConnectionRecovered(Runnable listener) { return NO_OP_CLOSEABLE; }
    public static void setPlaybackActive(boolean active) {}
    public static AutoCloseable observeBackupChanges(Runnable listener) { return NO_OP_CLOSEABLE; }
    public static void beforeRequest(String source) throws IOException {}
    public static void beforeRequest(String source, BooleanSupplier cancelled) throws IOException {}
    public static CompletableFuture<NativeProxy> proxyForNativePlayer(Context context) {
        return CompletableFuture.completedFuture(null);
    }
    public static CompletableFuture<Void> prepare(Context context, String source) {
        return CompletableFuture.completedFuture(null);
    }
}
