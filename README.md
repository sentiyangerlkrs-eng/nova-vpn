# NOVA VPN — Android starter prototype

This is a **UI-first Android prototype**, not a working VPN service.

## Included
- Premium dark Jetpack Compose interface
- Connect/disconnect demo state
- Server selection UI (demo locations only)
- Connection timer placeholder
- Privacy and server-status notes

## Not included yet
- VPN tunnel implementation
- VPN server or WireGuard/OpenVPN credentials
- DNS leak protection / kill switch
- AdMob SDK or production ads
- Privacy policy / Play Store listing

Do not advertise this prototype as a working VPN. The Connect button currently changes local demo UI only.

## Open
1. Install Android Studio on a suitable computer.
2. Create/open this project folder.
3. Use Android Gradle Plugin 8.6.1 and Kotlin 2.0.21 (or let Android Studio update compatible versions).
4. Sync Gradle and run on an Android emulator/device.

For phone-only editing, you can inspect and edit the Kotlin files, but building a signed release APK is easier with Android Studio on a computer.

## Next engineering milestone
Choose a reputable VPN protocol and operate or contract a real server. Then implement Android `VpnService`, authenticated tunnel setup, DNS routing, reconnect handling, and leak testing before claiming VPN protection.
