package com.envy.koperasi.utils

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "user_preferences")

@Singleton
class PreferencesManager @Inject constructor(@ApplicationContext private val context: Context) {

    private val dataStore = context.dataStore

    companion object {
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val TOKEN = stringPreferencesKey("token")
        val USER_ID = stringPreferencesKey("user_id")
        val USER_NAME = stringPreferencesKey("user_name")
    }

    val userNameFlow: Flow<String?>
        get() = dataStore.data.map { preferences -> preferences[USER_NAME] }

    suspend fun saveLoginSession(isLoggedIn: Boolean, token: String, userId: String, userName: String) {
        dataStore.edit { preferences ->
            preferences[IS_LOGGED_IN] = isLoggedIn
            preferences[TOKEN] = token
            preferences[USER_ID] = userId
            preferences[USER_NAME] = userName
        }
    }

    fun isLoggedIn(): Flow<Boolean> = dataStore.data.map { it[IS_LOGGED_IN] ?: false }

    fun getToken(): Flow<String> = dataStore.data.map { it[TOKEN] ?: "" }

    suspend fun clearSession() {
        dataStore.edit { it.clear() }
    }
}
