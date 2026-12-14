# BLE 重连统一、AAPS 安全、血糖换算、AdaptiveV2、密钥

## 1. AAPS journal 广播（1.2.86）

- `AapsJournalReceiver` 仍 `exported=true`；`AapsSenderAllowlist` 按包名放行。

## 2. 共用重连唤醒（1.2.87–1.2.88）

- Ottai / Anytime / Sibionics / Medtrum / MQ / ICanHealth 已接入 `BleReconnectWake*`。

## 3. AdaptiveV2（1.2.88–1.2.91）

- Estimate → `drivers.adaptive2`（1.2.88）
- Modes + State（1.2.90）
- Observation 公共：`AdaptiveV2Telemetry` / `NoiseModel` / `ObservationModel` → `AdaptiveV2ObservationCore.kt`（1.2.91）；`TelemetryModel` / `LagEstimator` 仍厂商分叉
- Estimator / Context 未合并

## 4. 血糖换算（1.2.89–1.2.90）

- 统一 `GlucoseFormatter.MGDL_PER_MMOL = 18`；主页 sealed 与历史对齐。

## 5. 密钥起步（1.2.91）

- `KeystoreStringCipher`（AES-GCM / AndroidKeyStore）
- `OutboundApiSettings` 的 destination `token` 存盘加 `ks1:` 前缀加密；`outbound_api` 整文件退出设置备份
- AiDex / DexcomShare 各自 Keystore 不动；BuildConfig 厂商 secret、主 prefs 里 NS/Ottai/MQ/iCan 密钥后置

## 6. History DI（1.2.91）

- `StatsViewModel` 与 Dashboard 一样支持构造注入默认 `HistoryRepository()`

## 7. 尚未做

- AdaptiveV2 Estimator / Lag / TelemetryModel 合并
- 主 prefs token 与 BuildConfig 厂商密钥迁 Keystore
- Compose 屏幕迁移（见 `compose-migration.md`）
- kover 门槛上调；CI verify 改硬失败
