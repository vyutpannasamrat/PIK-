package com.pik.core.database

import android.content.Context
import com.pik.core.security.KeystoreCryptoManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun providePikDatabase(
        @ApplicationContext context: Context,
        cryptoManager: KeystoreCryptoManager,
    ): PikDatabase = EncryptedDatabaseFactory.create(context, cryptoManager)

    @Provides
    fun provideLocalDraftDao(db: PikDatabase): LocalDraftDao = db.localDraftDao()

    @Provides
    fun provideAttachmentRecordDao(db: PikDatabase): AttachmentRecordDao = db.attachmentRecordDao()

    @Provides
    fun provideUserSessionDao(db: PikDatabase): UserSessionDao = db.userSessionDao()

    @Provides
    fun provideE2eeKeyDao(db: PikDatabase): E2eeKeyDao = db.e2eeKeyDao()
}
