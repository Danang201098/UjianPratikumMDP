package com.example.mdpbooks.util

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore("session")

class DataStoreManager(private val context: Context) {
    companion object { private val KEY_EMAIL = stringPreferencesKey("email") }

    suspend fun saveEmail(email: String) {
        context.dataStore.edit { it[KEY_EMAIL] = email }
    }
    suspend fun getEmail(): String? {
        val prefs: Preferences = context.dataStore.data.first()
        return prefs[KEY_EMAIL]
    }
    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
