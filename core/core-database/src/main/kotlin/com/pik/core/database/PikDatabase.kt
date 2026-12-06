package com.pik.core.database

import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.RoomDatabase

@Entity(tableName = "local_drafts")
data class LocalDraftEntity(
    @PrimaryKey val conversationId: String,
    val draftText: String,
    val updatedAtEpochMs: Long,
)

@Entity(tableName = "pending_attachments")
data class AttachmentRecordEntity(
    @PrimaryKey val id: String,
    val conversationId: String,
    val uriString: String,
    val mimeType: String?,
    val sizeBytes: Long?,
    val status: String,
    val uploadWorkId: String? = null,
    val encryptedObjectId: String? = null,
    val errorCode: String? = null,
    val updatedAtEpochMs: Long,
)

@Database(
    entities = [LocalDraftEntity::class, AttachmentRecordEntity::class],
    version = 2,
    exportSchema = true,
)
abstract class PikDatabase : RoomDatabase()
