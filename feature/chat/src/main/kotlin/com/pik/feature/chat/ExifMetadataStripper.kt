package com.pik.feature.chat

import android.content.ContentResolver
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import java.io.ByteArrayOutputStream

/**
 * Strips all EXIF, GPS, XMP, and camera metadata by decoding and re-encoding pixel data
 * before client-side AES-256-GCM encryption (REM-004).
 */
object ExifMetadataStripper {
    private const val MAX_DIMENSION_PX = 2048

    fun decodeAndStripMetadata(contentResolver: ContentResolver, uri: Uri): ByteArray {
        val rawBytes = contentResolver.openInputStream(uri)?.use { it.readBytes() }
            ?: error("Unable to open attachment URI")

        val decoded = BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size)
            ?: error("Unsupported or corrupt image attachment")

        val scaled = scaleDownIfNeeded(decoded)
        val out = ByteArrayOutputStream()
        val format = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Bitmap.CompressFormat.WEBP_LOSSY
        } else {
            @Suppress("DEPRECATION")
            Bitmap.CompressFormat.WEBP
        }
        scaled.compress(format, 85, out)
        if (scaled !== decoded) scaled.recycle()
        decoded.recycle()
        return out.toByteArray()
    }

    private fun scaleDownIfNeeded(bitmap: Bitmap): Bitmap {
        val maxSide = maxOf(bitmap.width, bitmap.height)
        if (maxSide <= MAX_DIMENSION_PX) return bitmap
        val ratio = MAX_DIMENSION_PX.toFloat() / maxSide.toFloat()
        val targetW = (bitmap.width * ratio).toInt().coerceAtLeast(1)
        val targetH = (bitmap.height * ratio).toInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(bitmap, targetW, targetH, true)
    }
}
