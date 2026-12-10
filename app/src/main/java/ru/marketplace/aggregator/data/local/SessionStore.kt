package ru.marketplace.aggregator.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

// Расширение должно быть объявлено на уровне файла (DataStore создаётся один раз).
private val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(name = "session")

/**
 * Хранилище текущей сессии (идентификатор вошедшего пользователя).
 */
@Singleton
class SessionStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {

    /** Поток идентификатора текущего пользователя (null — выход). */
    val currentUserIdFlow: Flow<String?> = context.sessionDataStore.data
        .map { preferences -> preferences[KEY_CURRENT_USER_ID] }

    /** Синхронное чтение идентификатора (внутри suspend-контекста). */
    suspend fun currentUserId(): String? =
        context.sessionDataStore.data.first()[KEY_CURRENT_USER_ID]

    /** Сохранить текущего пользователя. */
    suspend fun setCurrentUserId(userId: String?) {
        context.sessionDataStore.edit { preferences ->
            if (userId == null) {
                preferences.remove(KEY_CURRENT_USER_ID)
            } else {
                preferences[KEY_CURRENT_USER_ID] = userId
            }
        }
    }

    private companion object {
        val KEY_CURRENT_USER_ID = stringPreferencesKey("current_user_id")
    }
}
