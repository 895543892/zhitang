# BLE 重连统一 & AAPS 导入安全

## 1. AAPS journal 广播（1.2.86）

- `AapsJournalReceiver` 仍 `exported=true`（AAPS 隐式广播需要）。
- `AapsSenderAllowlist`：按包名白名单放行；API 34+ 用 `sentFromPackage` / `sentFromUid`，更早版本反射 `PendingResult.getSendingUid`。
- 识别不出发送方或包名不在 `info.nightscout.*` / `org.nightscout.*` → 丢弃（胰岛素/碳水）。

## 2. 共用重连唤醒（1.2.87）

- `BleReconnectPolicy`：退避曲线 +「≥10s 才上 Exact Alarm」门槛。
- `BleReconnectWakeScheduler` + `BleReconnectWakeReceiver`（`exported=false`）：Doze 下叫醒。
- `BleReconnectWakeBridge`：各 manager 共用的 token / register / cancel 封装。
- 已接入：
  - **Ottai**（直接 Scheduler/Receiver）
  - **Anytime / Sibionics / Medtrum / MQ**（经 Bridge）
- 短延迟仍靠 `Handler.postDelayed`；长延迟（≥10s，含 Sibionics 限流惩罚、会话退避）额外挂 Alarm 备份。
- ICanHealth 仍可逐步迁到共用调度器。

## 3. 尚未做（后续分期）

- AdaptiveV2（aidex vs sibionics）抽公共层 + 一致性测试（体量大，未塞进本版）。
- EncryptedSharedPreferences / Keystore 包 token；厂商 secret 挪出 BuildConfig。
- Compose 迁移清单与删除旧栈判据。
- HistoryRepository 构造注入；kover 门槛拉高。
