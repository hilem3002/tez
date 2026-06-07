package com.example.tez.service

import android.util.Base64
import com.example.tez.data.manager.DataStoreManager
import com.example.tez.data.manager.KeyStoreManager
import com.example.tez.model.dto.user.UserClientDTO
import kotlinx.coroutines.flow.first

class AccessTokenService(
    private val dataStoreManager: DataStoreManager,
    private val keyStoreManager: KeyStoreManager
) {

    suspend fun getDecryptedAccessToken() : String? {
        dataStoreManager.getData("accessToken").first()?.let { data ->
            val decryptedAccessToken =
                Base64.decode(data, Base64.DEFAULT)
                    ?: return null

            val accessToken = keyStoreManager.decrypt(decryptedAccessToken).decodeToString()
            return accessToken
        }
        return null
    }

    suspend fun saveCryptedAccessToken(userClientDto: UserClientDTO?) {
        userClientDto?.let { userClientDto ->
            val accessToken = userClientDto.accessToken
            val cryptedAccessToken = Base64.encodeToString(keyStoreManager.encrypt(accessToken.encodeToByteArray()), Base64.DEFAULT)
            dataStoreManager.saveData(cryptedAccessToken, "accessToken")
        }
    }

}