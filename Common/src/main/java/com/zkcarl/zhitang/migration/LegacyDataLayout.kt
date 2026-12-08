package com.zkcarl.zhitang.migration

import android.content.Context
import java.io.File

/**
 * The private trees a package-id change has to copy. Native glucose lives in
 * [files]; Room journals in [databases]; Compose/settings in [shared_prefs].
 */
object LegacyDataLayout {
    const val FILES = "files"
    const val DATABASES = "databases"
    const val SHARED_PREFS = "shared_prefs"
    const val EXTERNAL_FILES = "external_files"

    val ROOTS = listOf(FILES, DATABASES, SHARED_PREFS, EXTERNAL_FILES)

    const val MARKER_NAME = ".package_migrated"

    fun rootDir(context: Context, root: String): File? = when (root) {
        FILES -> context.filesDir
        DATABASES -> File(context.applicationInfo.dataDir, "databases")
        SHARED_PREFS -> File(context.applicationInfo.dataDir, "shared_prefs")
        EXTERNAL_FILES -> context.getExternalFilesDir(null)
        else -> null
    }

    /** Reject `..`, absolute paths and empty segments so a provider cannot escape its root. */
    fun sanitizeRelative(relative: String): String? {
        val trimmed = relative.trim()
        if (trimmed.isEmpty() || trimmed.startsWith("/")) return null
        val parts = trimmed.split('/')
        if (parts.any { it.isEmpty() || it == "." || it == ".." }) return null
        return parts.joinToString("/")
    }

    fun resolveUnder(root: File, relative: String): File? {
        val safe = sanitizeRelative(relative) ?: return null
        val file = File(root, safe)
        val rootPath = root.canonicalFile
        val filePath = file.canonicalFile
        if (filePath != rootPath && !filePath.path.startsWith(rootPath.path + File.separator)) {
            return null
        }
        return file
    }

    /**
     * `Context.getSharedPreferences(packageName + "_preferences")` follows the
     * applicationId. Copying the XML under the old name would leave the new
     * install reading an empty file.
     */
    fun mappedFileName(root: String, relative: String, fromPackage: String, toPackage: String): String {
        if (root != SHARED_PREFS) return relative
        val safe = sanitizeRelative(relative) ?: return relative
        if (safe == "${fromPackage}_preferences.xml") {
            return "${toPackage}_preferences.xml"
        }
        return safe
    }

    fun hasNativeSettings(filesDir: File): Boolean =
        File(filesDir, "settings.dat").isFile

    fun markerFile(filesDir: File): File = File(filesDir, MARKER_NAME)
}
