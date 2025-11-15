package com.mohaberabi.krypto.krypto

expect object Krypto {

    fun encrypt(bytes: ByteArray): ByteArray
    fun decrypt(bytes: ByteArray): ByteArray
}