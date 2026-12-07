package com.pik.core.database

import android.content.Context
import androidx.room.Room
import com.pik.core.security.KeystoreCryptoManager
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
import java.io.File

/**
 * Opens Room backed by SQLCipher using a Keystore-wrapped random passphrase.
 * Zeroes the plaintext passphrase byte array immediately after initializing the helper.
 */
object EncryptedDatabaseFactory {
    private const val DB_KEY_ALIAS = "PIK_ROOM_DB_WRAPPING_KEY"
    private const val WRAPPED_KEY_FILE = "pik_db_key.bin"
    private const val DB_NAME = "pik_encrypted.db"

    fun create(context: Context, cryptoManager: KeystoreCryptoManager): PikDatabase {
        System.loadLibrary("sqlcipher")
        val passphrase = loadOrCreatePassphrase(context, cryptoManager)
        return try {
            val factory = SupportOpenHelperFactory(passphrase)
            Room.databaseBuilder(context.applicationContext, PikDatabase::class.java, DB_NAME)
                .openHelperFactory(factory)
                .addMigrations(
                    PikDatabaseMigrations.MIGRATION_1_2,
                    PikDatabaseMigrations.MIGRATION_2_3,
                    PikDatabaseMigrations.MIGRATION_3_4,
                )
                // Room 2.6.1: omitting fallbackToDestructiveMigration() preserves user data non-destructively.
                .build()
        } finally {
            passphrase.fill(0)
        }
    }

    private fun loadOrCreatePassphrase(context: Context, cryptoManager: KeystoreCryptoManager): ByteArray {
        val keyFile = File(context.filesDir, WRAPPED_KEY_FILE)
        return if (keyFile.exists()) {
            cryptoManager.decrypt(DB_KEY_ALIAS, keyFile.readBytes())
        } else {
            val raw = cryptoManager.generateRandomBytes(32)
            keyFile.writeBytes(cryptoManager.encrypt(DB_KEY_ALIAS, raw))
            raw
        }
    }
}
