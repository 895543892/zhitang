# BLE 重连统一、AAPS 安全、血糖换算、AdaptiveV2、密钥

## 已完成摘要

- AAPS allowlist（1.2.86）；共用 BLE 重连唤醒（1.2.87–1.2.88）
- 血糖 ÷18 统一（1.2.89–1.2.90）
- AdaptiveV2：Estimate / Modes / State / ObservationCore（含 Telemetry、Noise、ObservationModel、TelemetryModel 参数化）（至 1.2.92）；Lag / Estimator 仍分叉
- `KeystoreStringCipher` + `SecurePreferenceStrings`
  - Outbound API token（1.2.91）
  - Nightscout follower secret、Ottai access/glucose secret、MQ auth token/password（1.2.92）
- `StatsViewModel` 构造注入；`compose-migration.md`

## 尚未做

- AdaptiveV2 Estimator / LagEstimator 合并
- BuildConfig 厂商 secret；iCan 云密钥文件
- Compose 屏幕迁移；kover 门槛上调
