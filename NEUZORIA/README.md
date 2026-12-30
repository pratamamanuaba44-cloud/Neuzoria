# NEUZORIA Android starter

Futuristic Black + Neon Purple Android starter project built with Kotlin and Jetpack Compose.

## Included in this starter
- Home dashboard and bottom navigation
- Chat / calls feature preview
- Marketplace category browsing preview
- Interactive local virtual pet (feed/play stats)
- Music integration entry points
- Owner Control Center UI preview

## Important security and implementation notes
This is an initial UI + local-interaction starter, not a production-ready app and not a compiled APK.
There is no hidden camera/microphone access, WhatsApp data extraction, silent file access, or covert tracking.
Device features must use Android runtime permissions and clear user consent. Location sharing must be opt-in and revocable.
Owner authentication must be enforced by a backend (never a hardcoded password or client-only secret), with MFA,
server-side role checks, encrypted transport, and audit logs.

Spotify, YouTube Music, real-time chat, voice/video calls, marketplace payments, cloud pet progress,
and owner monitoring require separate provider/backend integrations.

## Build
Open this folder in Android Studio (Hedgehog or newer), allow Gradle sync, then:
Build > Build Bundle(s) / APK(s) > Build APK(s)

Recommended environment:
- JDK 17
- Android SDK Platform 35
- Android Gradle Plugin 8.7.3
- Kotlin 2.0.21
