package com.pik.feature.chat

import android.content.ContentResolver
import android.content.Intent
import android.net.Uri

/**
 * Persists read URI grant after Android Photo Picker returns so WorkManager
 * background uploads retain access across Activity destruction (REM-005).
 */
object PersistableUriHelper {
    fun takePersistableReadPermission(contentResolver: ContentResolver, uri: Uri): Result<Unit> {
        return runCatching {
            contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION,
            )
        }
    }
}
