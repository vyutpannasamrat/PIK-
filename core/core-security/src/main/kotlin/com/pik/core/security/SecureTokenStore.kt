package com.pik.core.security

import android.content.Context
import android.util.Base64
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.secureTokenDataStore by preferencesDataStore(name = "pik_secure_tokens")

data class StoredSessionTokens(
    val accessToken: String,
    val refreshToken: String,
    val tokenFamilyId: String,
)

/**
 * Abstraction over Keystore-encrypted token persistence so network providers
 * can be unit-tested with deterministic doubles without hardware Keystore.
 */
interface TokenVault {
    suspend fun saveTokens(tokens: StoredSessionTokens)
    suspend fun readTokens(): StoredSessionTokens?
    suspend fun clear()
}

/**
 * Keystore-encrypted session token storage backed by Preferences DataStore (SEC-02 / REM-003).
 * Tokens are encrypted with KeystoreCryptoManager before persistence so raw JWTs/refresh tokens
 * are never written to disk in plaintext.
 */
@Singleton
class SecureTokenStore @Inject constructor(
    @ApplicationContext private val context: Context,
    private val keystoreCryptoManager: KeystoreCryptoManager,
) : TokenVault {
    override suspend fun saveTokens(tokens: StoredSessionTokens) {
        val encAccess = encryptString(tokens.accessToken)
        val encRefresh = encryptString(tokens.refreshToken)
        val encFamily = encryptString(tokens.tokenFamilyId)
        context.secureTokenDataStore.edit { prefs ->
            prefs[KEY_ACCESS] = encAccess
            prefs[KEY_REFRESH] = encRefresh
            prefs[KEY_FAMILY] = encFamily
        }
    }

    override suspend fun readTokens(): StoredSessionTokens? {
        return context.secureTokenDataStore.data.map { prefs ->
            val encAccess = prefs[KEY_ACCESS] ?: return@map null
            val encRefresh = prefs[KEY_REFRESH] ?: return@map null
            val encFamily = prefs[KEY_FAMILY] ?: return@map null
            runCatching {
                StoredSessionTokens(
                    accessToken = decryptString(encAccess),
                    refreshToken = decryptString(encRefresh),
                    tokenFamilyId = decryptString(encFamily),
                )
            }.getOrNull()
        }.first()
    }

    override suspend fun clear() {
        context.secureTokenDataStore.edit { it.clear() }
    }

    private fun encryptString(value: String): String {
        val encrypted = keystoreCryptoManager.encrypt(TOKEN_KEY_ALIAS, value.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(encrypted, Base64.NO_WRAP)
    }

    private fun decryptString(encoded: String): String {
        val bytes = Base64.decode(encoded, Base64.NO_WRAP)
        return keystoreCryptoManager.decrypt(TOKEN_KEY_ALIAS, bytes).toString(Charsets.UTF_8)
    }

    companion object {
        private const val TOKEN_KEY_ALIAS = "pik_session_token_key"
        private val KEY_ACCESS = stringPreferencesKey("enc_access_token")
        private val KEY_REFRESH = stringPreferencesKey("enc_refresh_token")
        private val KEY_FAMILY = stringPreferencesKey("enc_token_family_id")
    }
}
