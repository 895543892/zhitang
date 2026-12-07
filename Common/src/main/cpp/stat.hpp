/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
///data/dalvik-cache/i386/system@framework@XposedBridge.jar@classes.dex/.trdpx
///data/dalvik-cache/i386/system@framework@arm64@boot.oat@xposed
constexpr const std::string_view statnames[] = {
#if defined(__aarch64__) ||  defined(__i386__)
	"/data/dalvik-cache/" archname "/system@framework@" archname "@boot.oat@xposed",
	"/data/dalvik-cache/oat/" archname "/xposed_XTypedArraySuperClass.odex",
#else
	"/data/dalvik-cache/oat/" archname "/xposed_XTypedArraySuperClass.odex",
	"/data/dalvik-cache/" archname "/system@framework@" archname "@boot.oat@xposed",
#endif
	"/data/dalvik-cache/xposed_XResourcesSuperClass.dex",
	"/data/data/com.topjohnwu.magisk",
	"/data/magisk",
	"/data/magisk.img",
	"/data/user/0/com.topjohnwu.magisk",
	"/data/user_de/0/com.topjohnwu.magisk",
	"/data/xposed/XposedBridge.jar",
	"/magisk",
	"/root/magisk",
	"/root/magiskinit",
	"/sbin/su",
	"/storage/emulated/0/MagiskManager",
	"/su/bin/daemonsu",
	"/su/bin/su",
	"/system/bin/app_process64_xposed",
	"/system/bin/su",
	R"(/system/lib/libriruloader.so)",
	R"(/system/lib/libxposed_art.so)",
	R"(/system/lib64/libriruloader.so)",
	"/system/xbin/bstk/su",
	"/system/xbin/daemonsu",
	"/system/xbin/su"};
