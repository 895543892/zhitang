# BLE 重连统一 & AAPS 导入安全

## 1. AAPS journal 广播（1.2.86）

- `AapsJournalReceiver` 仍 `exported=true`（AAPS 隐式广播需要）。
- `AapsSenderAllowlist`：按包名白名单放行；API 34+ 用 `sentFromPackage` / `sentFromUid`，更早版本反射 `PendingResult.getSendingUid`。
- 识别不出发送方或包名不在 `info.nightscout.*` / `org.nightscout.*` → 丢弃（胰岛素/碳水）。

## 2. 共用重连唤醒（1.2.87–1.2.88）

- `BleReconnectPolicy`：退避曲线 +「≥10s 才上 Exact Alarm」门槛。
- `BleReconnectWakeScheduler` + `BleReconnectWakeReceiver`（`exported=false`）：Doze 下叫醒。
- `BleReconnectWakeBridge`：各 manager 共用的 token / register / cancel 封装。
- 已接入：
  - **Ottai**（直接 Scheduler/Receiver）
  - **Anytime / Sibionics / Medtrum / MQ**（经 Bridge）
  - **ICanHealth**（1.2.88）：迁到共用 Receiver；修掉原先 `exactAlarm` 恒 false 导致私有 Alarm 永不调度的问题（含 15 分钟 ended 探测）。删除 `ICanHealthReconnectReceiver`。
- 短延迟仍靠 `Handler.postDelayed`；长延迟额外挂 Alarm 备份。

## 3. AdaptiveV2（起步，1.2.88）

- `ProbabilisticGlucoseEstimate` / `GaussianMixture1D` / `AdaptiveV2Diagnostics` 抽到 `drivers.adaptive2`。
- aidex / sibionics 包内用 typealias 保持旧 import。
- Modes / Estimator / Observation / State 仍有厂商分叉（尤其 lag），未合并。

## 4. 尚未做（后续分期）

- AdaptiveV2 余下公共层（Modes 依赖 `V2` state 常量，需连 State 一起设计）。
- EncryptedSharedPreferences / Keystore 包 token；厂商 secret 挪出 BuildConfig。
- Compose 迁移清单与删除旧栈判据。
- HistoryRepository 构造注入；kover 门槛拉高。
