package com.example.tez.config

import com.example.tez.BuildConfig
import com.example.tez.data.api.ApiGroupService
import com.example.tez.data.api.ApiUserService
import com.example.tez.data.manager.DataStoreManager
import com.example.tez.data.manager.KeyStoreManager
import com.example.tez.data.repository.GroupRepository
import com.example.tez.data.repository.UserRepository
import com.example.tez.service.AccessTokenService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiGroupService(retrofit: Retrofit) : ApiGroupService {
        return retrofit.create(ApiGroupService::class.java)
    }

    @Provides
    @Singleton
    fun provideApiUserService(retrofit: Retrofit) : ApiUserService {
        return retrofit.create(ApiUserService::class.java)
    }

    @Provides
    @Singleton
    fun provideKeyStoreManager() : KeyStoreManager {
        return KeyStoreManager()
    }

    @Provides
    @Singleton
    fun provideAccessTokenService(
        dataStoreManager: DataStoreManager,
        keyStoreManager: KeyStoreManager
    ) : AccessTokenService {
        return AccessTokenService(
            dataStoreManager = dataStoreManager,
            keyStoreManager = keyStoreManager
        )
    }

    @Provides
    @Singleton
    fun provideUserRepository(
        apiUserService: ApiUserService,
        accessTokenService: AccessTokenService
    ) : UserRepository {
        return UserRepository(
            apiUserService = apiUserService,
            accessTokenService = accessTokenService
        )
    }

    @Provides
    @Singleton
    fun provideGroupRepository(
        apiGroupService: ApiGroupService,
        accessTokenService: AccessTokenService
    ) : GroupRepository {
        return GroupRepository(
            apiGroupService = apiGroupService,
            accessTokenService = accessTokenService
        )
    }



}