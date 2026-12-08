package com.zkcarl.zhitang.migration

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import android.os.ParcelFileDescriptor
import java.io.File

/**
 * Signature-protected listing of this app's private files so a same-key install
 * under a new applicationId can copy them. The currently-installed old APK
 * does not have this provider until it is overlay-updated once.
 */
class LegacyDataMigrationProvider : ContentProvider() {

    override fun onCreate(): Boolean = true

    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor? {
        val context = context ?: return null
        if (uri.pathSegments.firstOrNull() != PATH_LIST) return null
        val rootName = uri.getQueryParameter(PARAM_ROOT) ?: return null
        val root = LegacyDataLayout.rootDir(context, rootName) ?: return null
        val cursor = MatrixCursor(arrayOf(COL_ROOT, COL_RELATIVE, COL_SIZE))
        if (root.isDirectory) {
            listFiles(root, root, rootName, cursor)
        }
        return cursor
    }

    override fun openFile(uri: Uri, mode: String): ParcelFileDescriptor? {
        if (!mode.startsWith("r")) return null
        val context = context ?: return null
        if (uri.pathSegments.firstOrNull() != PATH_FILE) return null
        val rootName = uri.getQueryParameter(PARAM_ROOT) ?: return null
        val relative = uri.getQueryParameter(PARAM_PATH) ?: return null
        val root = LegacyDataLayout.rootDir(context, rootName) ?: return null
        val file = LegacyDataLayout.resolveUnder(root, relative) ?: return null
        if (!file.isFile) return null
        return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
    }

    override fun getType(uri: Uri): String = "application/octet-stream"

    override fun insert(uri: Uri, values: ContentValues?): Uri? = null

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int = 0

    private fun listFiles(root: File, dir: File, rootName: String, cursor: MatrixCursor) {
        val children = dir.listFiles() ?: return
        for (child in children) {
            if (child.isDirectory) {
                listFiles(root, child, rootName, cursor)
            } else if (child.isFile && child.name != LegacyDataLayout.MARKER_NAME) {
                val relative = child.relativeTo(root).invariantSeparatorsPath
                if (LegacyDataLayout.sanitizeRelative(relative) != null) {
                    cursor.addRow(arrayOf<Any>(rootName, relative, child.length()))
                }
            }
        }
    }

    companion object {
        const val PATH_LIST = "list"
        const val PATH_FILE = "file"
        const val PARAM_ROOT = "root"
        const val PARAM_PATH = "p"
        const val COL_ROOT = "root"
        const val COL_RELATIVE = "relative_path"
        const val COL_SIZE = "size"

        fun listUri(authority: String, root: String): Uri =
            Uri.Builder()
                .scheme("content")
                .authority(authority)
                .appendPath(PATH_LIST)
                .appendQueryParameter(PARAM_ROOT, root)
                .build()

        fun fileUri(authority: String, root: String, relative: String): Uri =
            Uri.Builder()
                .scheme("content")
                .authority(authority)
                .appendPath(PATH_FILE)
                .appendQueryParameter(PARAM_ROOT, root)
                .appendQueryParameter(PARAM_PATH, relative)
                .build()
    }
}
