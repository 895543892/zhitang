# BLE 重连统一、AAPS 安全、血糖换算

## 1. AAPS journal 广播（1.2.86）

- `AapsJournalReceiver` 仍 `exported=true`（AAPS 隐式广播需要）。
- `AapsSenderAllowlist`：按包名白名单放行；API 34+ 用 `sentFromPackage` / `sentFromUid`，更早版本反射 `PendingResult.getSendingUid`。
- 识别不出发送方或包名不在 `info.nightscout.*` / `org.nightscout.*` → 丢弃（胰岛素/碳水）。

## 2. 共用重连唤醒（1.2.87–1.2.88）

- `BleReconnectPolicy` + `BleReconnectWakeScheduler` / `Receiver`（`exported=false`）。
- 已接入 Ottai、Anytime、Sibionics、Medtrum、MQ、ICanHealth。

## 3. AdaptiveV2（1.2.88–1.2.90）

- Estimate 类型 → `drivers.adaptive2`（1.2.88）。
- Modes + State（`V2` / `AdaptiveV2Gaussian` / `AdaptiveV2Transition`）→ 同包（1.2.90）；aidex/sibionics 用 typealias。
- Estimator / Observation 仍有厂商分叉（lag 等），未合并。

## 4. 血糖换算统一（1.2.89–1.2.90）

- 显示与写入统一 `GlucoseFormatter.MGDL_PER_MMOL = 18`（对齐 `Applic.mgdLmult` / CONV18）。
- 1.2.89：去掉历史 `×0.0555`。
- 1.2.90：Medtrum / MQ / iCan / Anytime / AiDex / API / Nightscout / VirtualBridge 现场÷18；主页大数字优先 sealed 与历史行一致；mode 2 有 auto 即用历史；native `gformat` 两位；`g.cpp` raw 不再 fork 18.0182。

## 5. 尚未做（后续分期）

- AdaptiveV2 Estimator/Observation 合并。
- EncryptedSharedPreferences / Keystore；厂商 secret 出 BuildConfig。
- Compose 迁移清单；HistoryRepository DI；kover 门槛。
