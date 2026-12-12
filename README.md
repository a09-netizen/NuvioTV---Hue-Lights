# NuvioTV — Ambient Light Sync & Low-RAM IPTV Edition

A custom Android TV / Google TV fork of [NuvioTV](https://github.com/NuvioMedia/NuvioTV) built for **real-time ambient screen lighting** (Philips Hue, Govee LAN, and Nanoleaf) alongside **lightweight Xtream Codes / M3U / Stalker IPTV** — tuned specifically for low-RAM TV boxes like **Chromecast with Google TV**.

---

## Key Features

### Real-Time Ambient Light Sync (VOD & Live TV)
* **Philips Hue Bridge (LAN):** Automatic Bridge discovery, one-click pairing, 3-zone Left / Center / Right color mapping, fast local HTTP with HTTPS fallback, and rate-limited smooth transitions.
* **Govee LAN (UDP Port 4003):** Automatic LAN device discovery (including Glide Hexa Panels / H6061) with single-packet `colorwc` dynamic-brightness sync designed to avoid Wi-Fi MCU lockups.
* **Nanoleaf (Local OpenAPI):** Automatic subnet pairing and 3-zone screen sync.
* **VOD + Live TV Support:** Automatically switches `ExoPlayer` / `LivePlayerSurface` to `TextureView` capture when Ambient Light Sync is ON and returns to native `SurfaceView` when OFF.
* **In-Player & Settings Controls:** Adjust brightness range, saturation boost, sync speed, and per-light zones directly from the player bar or **Settings → Playback → Ambient Light Sync Settings**.
* **Built-In Crash & Diagnostic Log Viewer:** Inspect live logs and sync telemetry right on the TV or from any phone/PC browser on your local network (`http://<tv-ip>:8989/`).

### Lightweight IPTV (Xtream Codes, M3U & Stalker)
* **Xtream Codes, M3U & Stalker Portals:** Watch Live TV and provider On Demand (Movies & Series) with built-in per-playlist EPG and phone-assisted QR login (**Settings → Live TV**).
* **Optimized for Low-RAM Devices (2 GB TV Boxes):**
  * **No built-in WireGuard / OpenVPN engines** — stripped completely to save APK size, RAM, and background processes.
  * **Single-guide mode (no Multi-Guide merging)** — each playlist uses its own built-in EPG without cross-merging multiple XMLTV guides.
  * **Lean memory footprint** — capped in-memory EPG cache (`60` channels / `4,000` programs), proactive memory trimming at `68%` heap, on-demand Live TV loading (zero background EPG preload on Home), and guide video preview disabled by default for smooth scrolling.

---

## Downloads & In-Place Updates

Download the APK matching your TV device from the [Latest Release](https://github.com/a09-netizen/NuvioTV---Hue-Lights/releases/latest):

* **`NuvioTV-Hue-Sync-armeabi-v7a.apk`** — 32-bit ARM (recommended for **Chromecast with Google TV** and most Android TV sticks)
* **`NuvioTV-Hue-Sync-arm64-v8a.apk`** — 64-bit ARM (Nvidia Shield TV Pro, Google TV Streamer, Onn 4K Pro, newer 64-bit boxes)
* **`NuvioTV-Hue-Sync-Universal.apk`** — Universal ARM APK

Already installed? Update directly on your TV via **Settings → About → Check for updates** — releases use a persistent signing key and package ID (`com.nuviodebug.com`) for seamless in-place upgrades.

---

## Credits

* Built on [NuvioMedia/NuvioTV](https://github.com/NuvioMedia/NuvioTV) (`1.2.0-beta.6`)
* IPTV & Live TV foundation adapted from [homelessbrian/NuvioPlusIPTV](https://github.com/homelessbrian/NuvioPlusIPTV) (`1.2.0-beta.6.2`) with VPN engines and multi-guide removed and memory usage tuned for low-RAM devices.
