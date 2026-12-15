# BLE 重连统一、AAPS 安全、血糖换算、AdaptiveV2、密钥

## 已完成摘要

- AAPS allowlist（1.2.86）；共用 BLE 重连唤醒（1.2.87–1.2.88）
- 血糖 ÷18 统一（1.2.89–1.2.90）
- AdaptiveV2：Estimate / Modes / State / ObservationCore / EstimatorCore+Profile（至 1.2.93）；LagEstimator 仍按驱动分叉（接口 `AdaptiveV2LagEstimatorApi`）
- `KeystoreStringCipher` + `SecurePreferenceStrings`
  - Outbound API token（1.2.91）
  - Nightscout follower secret、Ottai access/glucose secret、MQ auth token/password（1.2.92）
  - iCan 云 appSecret、AES 会话密钥（prefs）；SettingsExporter 排除 `icanhealth_cloud_app_secret` / `icanhealth_aes_key_*`
  - iCan `ican-cloud-creds.json` 首次加载迁入加密 prefs 后删除明文（1.2.94）
  - MQ 登录手机号（1.2.94）
- `StatsViewModel` 构造注入；`compose-migration.md`

## 尚未做 / 刻意保留

- AdaptiveV2 LagEstimator **实现**合并：语义与二进制格式不兼容，已共享 `AdaptiveV2LagEstimatorApi`
- BuildConfig 厂商 secret（`ICAN_CLOUD_*` / `AIDEX_CN_APP_SECRET`）：注入后仍在 APK 字符串中可见；发行优先用加密 prefs，BuildConfig 仅作可选兜底且默认空
- Compose 大块收敛（`bluediag`）：见 `compose-migration.md`；JNI 面板（1.2.95）与 Menus/TalkBack（1.2.96）已在 Compose 下切断
- kover（AGP 9 需 ≥0.9.5；仓库用 0.9.8）：
  - 门禁包：`alerts` / `data.calibration` / `data.prediction` / `drivers.*` / `security`
  - 分档目标：alerts+calibration ≥70%；drivers ≥60%；data.other(prediction) ≥40%
  - 当前 CI 硬门禁是 **基线 − 2～3 点** 的 `koverVerifyTiers`（mobileDebug XML），避免立刻全红；抬升路径见该任务日志与 `Common/build.gradle` 中 `koverTierFloors`
  - unit 步骤仍可 soft（1.2.101 债）；**koverVerifyTiers / :core:koverVerify 硬失败**
