package com.zkcarl.zhitang.migration

import android.content.Context
import com.zkcarl.zhitang.Log
import java.nio.charset.StandardCharsets

/**
 * Runs once, before native `setfilesdir`, so the new applicationId already has
 * `settings.dat` and the sensor trees when Zhitang opens them.
 */
object LegacyPackageMigrator {
    private const val LOG_ID = "LegacyPackageMigrator"

    @Volatile
    var lastResult: Result = Result.NotRun
        private set

    enum class Result {
        NotRun,
        AlreadyCurrentId,
        AlreadyHasData,
        AlreadyMigrated,
        NoLegacyInstall,
        Copied,
        ProviderMissing,
        Failed,
    }

    @JvmStatic
    fun migrateBeforeNativeInit(context: Context): Result {
        val app = context.applicationContext
        val result = runCatching { migrate(app) }.getOrElse { error ->
            Log.stack(LOG_ID, "migrate", error)
            Result.Failed
        }
        lastResult = result
        Log.i(LOG_ID, "result=$result package=${app.packageName}")
        return result
    }

    private fun migrate(context: Context): Result {
        // Overlay update of com.zkcarl.zhitang.ng (or a dub/debug suffix): the files
        // never moved. This build still ships the provider so a later install
        // under com.zkcarl.zhitang can pull them.
        if (PackageIdentity.LEGACY_APPLICATION_IDS.contains(context.packageName)) {
            return Result.AlreadyCurrentId
        }

        val filesDir = context.filesDir
        filesDir.mkdirs()
        val marker = LegacyDataLayout.markerFile(filesDir)
        if (marker.isFile) return Result.AlreadyMigrated
        val hadSettings = LegacyDataLayout.hasNativeSettings(filesDir)

        var sawLegacy = false
        var sawProviderGap = false
        for (legacy in PackageIdentity.legacyCandidates(context.packageName)) {
            if (!PackageIdentity.isPackageInstalled(context, legacy)) continue
            sawLegacy = true
            if (!PackageIdentity.sameSigningIdentity(context, legacy)) {
                Log.i(LOG_ID, "skip $legacy: signing identity differs")
                continue
            }
            when (copyFromProvider(context, PackageIdentity.authorityFor(legacy), legacy)) {
                CopyOutcome.Copied -> {
                    marker.writeText("$legacy\n", StandardCharsets.UTF_8)
                    return Result.Copied
                }
                CopyOutcome.MissingProvider -> {
                    sawProviderGap = true
                    Log.i(LOG_ID, "legacy $legacy has no migration provider yet")
                }
                CopyOutcome.Empty -> Log.i(LOG_ID, "legacy $legacy exported nothing")
                CopyOutcome.Failed -> {
                    Log.i(LOG_ID, "legacy $legacy copy failed")
                    return Result.Failed
                }
            }
        }
        return when {
            hadSettings -> Result.AlreadyHasData
            !sawLegacy -> Result.NoLegacyInstall
            sawProviderGap -> Result.ProviderMissing
            else -> Result.NoLegacyInstall
        }
    }

    private enum class CopyOutcome { Copied, MissingProvider, Empty, Failed }

    private fun copyFromProvider(context: Context, authority: String, fromPackage: String): CopyOutcome {
        val resolver = context.contentResolver
        var copied = 0
        try {
            for (root in LegacyDataLayout.ROOTS) {
                val cursor = try {
                    resolver.query(
                        LegacyDataMigrationProvider.listUri(authority, root),
                        null,
                        null,
                        null,
                        null
                    )
                } catch (error: SecurityException) {
                    Log.stack(LOG_ID, "query $root", error)
                    return CopyOutcome.MissingProvider
                } catch (error: IllegalArgumentException) {
                    Log.stack(LOG_ID, "query $root", error)
                    return CopyOutcome.MissingProvider
                } ?: return CopyOutcome.MissingProvider
                cursor.use { rows ->
                    val relIdx = rows.getColumnIndex(LegacyDataMigrationProvider.COL_RELATIVE)
                    if (relIdx < 0) return@use
                    while (rows.moveToNext()) {
                        val relative = rows.getString(relIdx) ?: continue
                        val destName = LegacyDataLayout.mappedFileName(
                            root,
                            relative,
                            fromPackage,
                            context.packageName
                        )
                        val destRoot = LegacyDataLayout.rootDir(context, root) ?: continue
                        val dest = LegacyDataLayout.resolveUnder(destRoot, destName) ?: continue
                        if (dest.exists()) continue
                        dest.parentFile?.mkdirs()
                        val uri = LegacyDataMigrationProvider.fileUri(authority, root, relative)
                        resolver.openInputStream(uri)?.use { input ->
                            dest.outputStream().use { output -> input.copyTo(output) }
                        } ?: continue
                        copied++
                    }
                }
            }
        } catch (error: Throwable) {
            Log.stack(LOG_ID, "copyFromProvider", error)
            return CopyOutcome.Failed
        }
        return if (copied > 0) CopyOutcome.Copied else CopyOutcome.Empty
    }
}
