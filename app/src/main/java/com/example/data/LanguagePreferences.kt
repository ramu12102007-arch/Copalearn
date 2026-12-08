package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.lesson.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "copa_learn_settings")

class LanguagePreferences(context: Context) {

    private val dataStore: DataStore<Preferences> = context.applicationContext.dataStore

    companion object {
        private val KEY_LANGUAGE = stringPreferencesKey("user_selected_language")
        private val KEY_TESTING_MODE = booleanPreferencesKey("testing_mode_active")

        @Volatile
        private var INSTANCE: LanguagePreferences? = null

        fun getInstance(context: Context): LanguagePreferences {
            return INSTANCE ?: synchronized(this) {
                val instance = LanguagePreferences(context.applicationContext)
                INSTANCE = instance
                instance
            }
        }
    }

    val languageFlow: Flow<AppLanguage> = dataStore.data.map { preferences ->
        val code = preferences[KEY_LANGUAGE]
        if (code != null) {
            AppLanguage.fromCode(code)
        } else {
            // Default language for first-time installation is ENGLISH
            AppLanguage.ENGLISH
        }
    }

    val testingModeFlow: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[KEY_TESTING_MODE] ?: false
    }

    suspend fun saveLanguage(language: AppLanguage) {
        dataStore.edit { preferences ->
            preferences[KEY_LANGUAGE] = language.code
        }
    }

    suspend fun saveTestingMode(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[KEY_TESTING_MODE] = enabled
        }
    }
}

