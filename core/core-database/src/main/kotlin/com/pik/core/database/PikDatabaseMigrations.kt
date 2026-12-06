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
}
