package com.mohaberabi.krypto.krypto

import androidx.compose.runtime.key
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreCrypto.kCCAlgorithmAES
import platform.CoreCrypto.kCCEncrypt
import platform.CoreCrypto.kCCOptionPKCS7Padding


actual object Krypto {


    @OptIn(ExperimentalForeignApi::class)
    actual fun encrypt(bytes: ByteArray): ByteArray {
        if (bytes.isEmpty()) return byteArrayOf()
        return KotlinNativeKrypto.encrypt(bytes)
    }


    @OptIn(ExperimentalForeignApi::class)
    actual fun decrypt(bytes: ByteArray): ByteArray {
        if (bytes.isEmpty()) return byteArrayOf()
        return KotlinNativeKrypto.decrypt(bytes)
    }
}

