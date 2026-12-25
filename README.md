# NuvioTV — Ambient Light Sync Edition

A clean, fast Android TV / Google TV fork of [NuvioMedia/NuvioTV](https://github.com/NuvioMedia/NuvioTV) adding **real-time ambient screen lighting** for **Philips Hue**, **Govee LAN**, and **Nanoleaf** — staying 100% aligned with official upstream NuvioTV releases for maximum stability on Chromecast with Google TV and Android TV devices.

---

## Key Features

### Real-Time Ambient Light Sync
* **Philips Hue Bridge (LAN):** Automatic Bridge discovery, one-click pairing, 3-zone Left / Center / Right color mapping, fast local HTTP with HTTPS fallback, and rate-limited smooth transitions.
* **Govee LAN (UDP Port 4003):** Automatic LAN device discovery (including Glide Hexa Panels / H6061) using single-packet `colorwc` dynamic-brightness sync to avoid Wi-Fi MCU lockups.
* **Nanoleaf (Local OpenAPI):** Automatic subnet pairing and 3-zone screen sync.
* **Smart Surface Switching:** Uses `TextureView` capture when Ambient Light Sync is ON and switches cleanly back to native `SurfaceView` when OFF (with remote-interaction cooldown so D-pad controls stay smooth).
* **In-Player & Settings Controls:** Configure lights, brightness, saturation, speed, and per-light zones directly from the player bar or **Settings → Playback → Ambient Light Sync Settings**.

### Built-In Crash & Diagnostic Log Viewer
* Inspect crash reports, recent Android exit reasons, live Light Sync telemetry, and logcat directly on the TV (**Settings → Playback → Crash & Diagnostic Logs**) or from any phone/PC browser on your local Wi-Fi at `http://<tv-ip>:8989/`.

---

## Downloads & In-Place Updates

Download the APK matching your device from the [Latest Release](https://github.com/a09-netizen/NuvioTV---Hue-Lights/releases/latest):

* **`NuvioTV-Hue-Sync-armeabi-v7a.apk`** — 32-bit ARM *(Recommended for Chromecast with Google TV & most 32-bit Android TV sticks)*
* **`NuvioTV-Hue-Sync-arm64-v8a.apk`** — 64-bit ARM *(Nvidia Shield TV Pro, Google TV Streamer, Onn 4K Pro, 64-bit boxes)*
* **`NuvioTV-Hue-Sync-Universal.apk`** — Universal APK

Already installed? Update directly on your TV via **Settings → About → Check for updates** — all builds share the persistent signing key and package ID (`com.nuviodebug.com`) for seamless in-place updates.

---

## Upstream Base
* Built cleanly on official **[NuvioMedia/NuvioTV](https://github.com/NuvioMedia/NuvioTV) `1.2.0-beta.10`** (`29184842c`) with zero third-party IPTV/VPN/DVR native bloat.
