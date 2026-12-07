package com.pik.core.database

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Explicit Room v1 -> v2 migration adding pending_attachments table (REM-027).
 */
object PikDatabaseMigrations {
    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS pending_attachments (
                    id TEXT NOT NULL PRIMARY KEY,
                    conversationId TEXT NOT NULL,
                    uriString TEXT NOT NULL,
                    mimeType TEXT,
                    sizeBytes INTEGER,
                    status TEXT NOT NULL,
                    uploadWorkId TEXT,
                    encryptedObjectId TEXT,
                    errorCode TEXT,
                    updatedAtEpochMs INTEGER NOT NULL
                )
                """.trimIndent(),
            )
        }
    }

    val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS user_sessions (
                    userId TEXT NOT NULL PRIMARY KEY,
                    displayName TEXT NOT NULL,
                    activeMode TEXT NOT NULL,
                    isAgeVerified INTEGER NOT NULL,
                    updatedAtEpochMs INTEGER NOT NULL
                )
                """.trimIndent(),
            )
        }
    }

    val MIGRATION_3_4 = object : Migration(3, 4) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS e2ee_sessions (
                    conversationId TEXT NOT NULL PRIMARY KEY,
                    rootKeyWrappedB64 TEXT NOT NULL,
                    sendChainKeyWrappedB64 TEXT NOT NULL,
                    recvChainKeyWrappedB64 TEXT NOT NULL,
                    sendCounter INTEGER NOT NULL,
                    recvCounter INTEGER NOT NULL,
                    updatedAtEpochMs INTEGER NOT NULL
                )
                """.trimIndent(),
            )
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS e2ee_prekeys (
                    keyId TEXT NOT NULL PRIMARY KEY,
                    keyType TEXT NOT NULL,
                    publicKeyB64 TEXT NOT NULL,
                    privateKeyWrappedB64 TEXT NOT NULL,
                    isUsed INTEGER NOT NULL,
                    createdAtEpochMs INTEGER NOT NULL
                )
                """.trimIndent(),
            )
        }
    }
}
