package com.example.tez.data.manager

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.Preferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "tokens")

class DataStoreManager @Inject constructor(@ApplicationContext private val context: Context) {

    suspend fun saveData(data: String, key: String) {
        val keyPreferences = stringPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[keyPreferences] = data
        }
    }

    fun getData(key: String): Flow<String?> {
        val keyPreferences = stringPreferencesKey(key)
        return context.dataStore.data.map { prefs ->
            prefs[keyPreferences]
        }
    }

}