package com.example.campusnotedaily.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserPreferencesRepository(private val dataStore: DataStore<Preferences>) {
    private val KEY_SEARCH = stringPreferencesKey("last_search")

    val lastSearch: Flow<String> = dataStore.data.map { prefs ->
        prefs[KEY_SEARCH] ?: ""
    }

    suspend fun saveLastSearch(keyword: String) {
        dataStore.edit { prefs ->
            prefs[KEY_SEARCH] = keyword
        }
    }
}