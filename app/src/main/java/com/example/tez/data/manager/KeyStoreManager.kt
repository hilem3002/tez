package com.example.tez.data.manager

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import com.example.tez.util.KeyStoreUtils.Companion.ALGORITHM
import com.example.tez.util.KeyStoreUtils.Companion.BLOCK_MODE
import com.example.tez.util.KeyStoreUtils.Companion.PADDING
import com.example.tez.util.KeyStoreUtils.Companion.TRANSFORMATION
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.IvParameterSpec

class KeyStoreManager {

    fun encrypt(data: ByteArray): ByteArray {
        val cipher = getEncryptCipher()
        val encryptedBytes = cipher.doFinal(data)
        val iv = cipher.iv
        return iv + encryptedBytes
    }

    fun decrypt(data: ByteArray): ByteArray {
        val iv = data.copyOfRange(0, 16) // AES block size = 16 byte
        val encryptedBytes = data.copyOfRange(16, data.size)
        return getDecryptCipher(iv).doFinal(encryptedBytes)
    }

    private val keyStore = KeyStore.getInstance("AndroidKeyStore").apply {
        load(null)
    }

    private fun getEncryptCipher(): Cipher {
        return Cipher.getInstance(TRANSFORMATION).apply {
            init(Cipher.ENCRYPT_MODE, getKey())
        }
    }

    private fun getDecryptCipher(iv: ByteArray): Cipher {
        return Cipher.getInstance(TRANSFORMATION).apply {
            init(Cipher.DECRYPT_MODE, getKey(), IvParameterSpec(iv))
        }
    }

    private fun getKey(): SecretKey {
        val existingKey = keyStore.getEntry("secret", null) as? KeyStore.SecretKeyEntry
        return existingKey?.secretKey ?: createKey()
    }

    private fun createKey(): SecretKey {
        return KeyGenerator.getInstance(ALGORITHM).apply {
            init(
                KeyGenParameterSpec.Builder(
                    "secret",
                    KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
                )
                    .setBlockModes(BLOCK_MODE)
                    .setEncryptionPaddings(PADDING)
                    .setUserAuthenticationRequired(false)
                    .setRandomizedEncryptionRequired(true)
                    .build()
            )
        }.generateKey()
    }

}