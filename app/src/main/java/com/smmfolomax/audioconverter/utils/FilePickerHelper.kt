package com.smmfolomax.audioconverter.utils

import android.app.Activity
import android.content.ContentResolver
import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.net.Uri
import android.os.Build
import android.provider.OpenableColumns
import android.webkit.MimeTypeMap
import androidx.core.content.ContextCompat

class FilePickerHelper {

    companion object {
        const val REQUEST_PICK_VIDEO = 1001
        const val REQUEST_PICK_MULTIPLE_VIDEOS = 1002
    }

    fun pickVideo(activity: Activity) {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "video/*"
            addCategory(Intent.CATEGORY_OPENABLE)
        }
        activity.startActivityForResult(intent, REQUEST_PICK_VIDEO)
    }

    fun pickMultipleVideos(activity: Activity) {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "video/*"
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
            addCategory(Intent.CATEGORY_OPENABLE)
        }
        activity.startActivityForResult(intent, REQUEST_PICK_MULTIPLE_VIDEOS)
    }

    fun getFileName(context: Context, uri: Uri): String? {
        val resolver: ContentResolver = context.contentResolver
        var cursor: Cursor? = null
        return try {
            cursor = resolver.query(uri, null, null, null, null) ?: return null
            val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (nameIndex != -1 && cursor.moveToFirst()) {
                cursor.getString(nameIndex)
            } else null
        } finally {
            cursor?.close()
        }
    }

    fun getFileSize(context: Context, uri: Uri): Long {
        val resolver: ContentResolver = context.contentResolver
        var cursor: Cursor? = null
        return try {
            cursor = resolver.query(uri, null, null, null, null) ?: return 0
            val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
            if (sizeIndex != -1 && cursor.moveToFirst()) {
                cursor.getLong(sizeIndex)
            } else 0
        } finally {
            cursor?.close()
        }
    }

    fun getMimeType(context: Context, uri: Uri): String? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            context.contentResolver.getType(uri)
        } else {
            MimeTypeMap.getSingleton()
                .getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()))
        }
    }
}
