package com.pik.core.database

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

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

@Entity(tableName = "user_sessions")
data class UserSessionEntity(
    @PrimaryKey val userId: String,
    val displayName: String,
    val activeMode: String,
    val isAgeVerified: Boolean,
    val updatedAtEpochMs: Long,
)

@Dao
interface LocalDraftDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(draft: LocalDraftEntity)

    @Query("SELECT * FROM local_drafts WHERE conversationId = :conversationId LIMIT 1")
    suspend fun getByConversation(conversationId: String): LocalDraftEntity?

    @Query("SELECT * FROM local_drafts WHERE conversationId = :conversationId LIMIT 1")
    fun observeByConversation(conversationId: String): Flow<LocalDraftEntity?>

    @Query("DELETE FROM local_drafts WHERE conversationId = :conversationId")
    suspend fun deleteByConversation(conversationId: String)
}

@Dao
interface AttachmentRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(record: AttachmentRecordEntity)

    @Query("SELECT * FROM pending_attachments WHERE conversationId = :conversationId ORDER BY updatedAtEpochMs ASC")
    suspend fun getByConversation(conversationId: String): List<AttachmentRecordEntity>

    @Query("DELETE FROM pending_attachments WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface UserSessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(session: UserSessionEntity)

    @Query("SELECT * FROM user_sessions ORDER BY updatedAtEpochMs DESC LIMIT 1")
    suspend fun getLatest(): UserSessionEntity?

    @Query("SELECT * FROM user_sessions ORDER BY updatedAtEpochMs DESC LIMIT 1")
    fun observeLatest(): Flow<UserSessionEntity?>

    @Query("DELETE FROM user_sessions")
    suspend fun clearAll()
}

@Database(
    entities = [
        LocalDraftEntity::class,
        AttachmentRecordEntity::class,
        UserSessionEntity::class,
    ],
    version = 3,
    exportSchema = false,
)
abstract class PikDatabase : RoomDatabase() {
    abstract fun localDraftDao(): LocalDraftDao
    abstract fun attachmentRecordDao(): AttachmentRecordDao
    abstract fun userSessionDao(): UserSessionDao
}
