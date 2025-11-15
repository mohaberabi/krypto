# 🔐 Krypto – Secure Encryption in Kotlin Multiplatform

A minimal Kotlin Multiplatform (Android + iOS)  showing how to use **platform-native encryption
** (Android Keystore / iOS Keychain) from **shared Kotlin code**.

```kotlin
expect object Krypto {
    fun encrypt(bytes: ByteArray): ByteArray
    fun decrypt(bytes: ByteArray): ByteArray
}