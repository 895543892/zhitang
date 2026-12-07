/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
//R"(/data/dalvik-cache/)" archname R"(/system@framework@)" archname R"(@boot-framework.oat@xposed)"
constexpr const std::string_view opennames[] = { 
#if defined(__aarch64__)  || defined(__i386__)
R"(/data/dalvik-cache/)" archname R"(/system@framework@)" archname R"(@boot-framework.oat@xposed)",
R"(/data/dalvik-cache/oat/)" archname R"(/xposed_XTypedArraySuperClass.odex)",

#else
R"(/data/dalvik-cache/oat/)" archname R"(/xposed_XTypedArraySuperClass.odex)",
R"(/data/dalvik-cache/)" archname R"(/system@framework@)" archname R"(@boot-framework.oat@xposed)",
///data/dalvik-cache/thumbv7a/system@framework@arm64@boot-framework.oat@xposed
#endif
R"(/data/dalvik-cache/xposed_XResourcesSuperClass.dex)",
R"(/root/magisk)",
R"(/sbin/amphoras)",
R"(/sbin/daemonsu)",
R"(/sbin/su)",
R"(/su/bin/daemonsu)",
R"(/su/bin/su)",
R"(/system/bin/amphoras)",
R"(/system/bin/daemonsu)",
R"(/system/bin/su)",
R"(/system/framework/XposedBridge.jar)",
R"(/system/lib/libriruloader.so)",
R"(/system/lib64/libriruloader.so)",
R"(/system/sbin/amphoras)",
R"(/system/sbin/daemonsu)",
R"(/system/sbin/su)",
R"(/system/xbin/bstk/su)",
R"(/system/xbin/daemonsu)",
R"(/system/xbin/su)"};
