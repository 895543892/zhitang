/**
 * 知糖手机 ↔ 小米手环 9 Pro 快应用 · 读数推送约定（v1）
 *
 * 通道：小米官方 interconnect（手机端 xms-wearable SDK，
 *       RPK package 与手机 applicationId 一致：com.zkcarl.zhitang；
 *       且 APK / RPK 必须用同一套签名证书，否则 fingerprint verify 失败）
 *
 * 消息类型（JSON 字符串，UTF-8）：
 *
 * 1) 最新血糖（手环 UI 主路径）
 * {
 *   "type": "glucose",
 *   "v": 1,
 *   "mgdl": 120,          // 必填，整数 mg/dL
 *   "unit": "mmol",       // "mmol" | "mgdl"，决定主数字显示
 *   "trend": "Flat",      // 可选，见 TRENDS
 *   "arrow": "→",         // 可选，直接展示的箭头；缺省由 trend 映射
 *   "ts": 1734400000000,  // 可选，读数时间 epoch ms
 *   "sensor": "Ottai"     // 可选，短标签
 * }
 *
 * 2) 清空 / 演示复位
 * { "type": "clear", "v": 1 }
 *
 * 手环端落盘 key：storage key = "zhitang.glucose.v1"（JSON）
 *
 * 侧载：用 AstroBox（或表盘自定义工具）安装 dist/*.debug.*.rpk；
 * 零售固件通常只接受 debug 包侧载。手机端见知糖 APK「设置 → 手表 → 推送到小米手环」。
 */

export var STORAGE_KEY = 'zhitang.glucose.v1'
export var PROTOCOL_VERSION = 1

export var TRENDS = {
  DoubleUp: '↑↑',
  SingleUp: '↑',
  FortyFiveUp: '↗',
  Flat: '→',
  FortyFiveDown: '↘',
  SingleDown: '↓',
  DoubleDown: '↓↓',
  None: '·',
  NOT_COMPUTABLE: '·',
  RATE_OUT_OF_RANGE: '·'
}

export function arrowFromTrend(trend) {
  if (!trend) return '·'
  return TRENDS[trend] || '·'
}

/** mg/dL → 一位小数 mmol/L（手环展示用，不做医疗舍入争议处理） */
export function mgdlToMmol(mgdl) {
  var n = Number(mgdl)
  if (!isFinite(n)) return '--'
  return (Math.round((n / 18) * 10) / 10).toFixed(1)
}

export function formatAge(ts, nowMs) {
  if (!ts) return ''
  var ageSec = Math.max(0, Math.floor(((nowMs || Date.now()) - Number(ts)) / 1000))
  if (ageSec < 60) return ageSec + 's'
  if (ageSec < 3600) return Math.floor(ageSec / 60) + 'm'
  return Math.floor(ageSec / 3600) + 'h'
}

/**
 * 规范化手机推送或 storage 里的对象 → UI 模型
 * @returns {{ valueText: string, arrow: string, ageText: string, sensor: string, raw: object }|null}
 */
export function normalizeReading(raw, nowMs) {
  if (!raw || raw.type === 'clear') return null
  var mgdl = Number(raw.mgdl)
  if (!isFinite(mgdl) || mgdl <= 0) return null
  var unit = raw.unit === 'mgdl' ? 'mgdl' : 'mmol'
  var valueText = unit === 'mgdl' ? String(Math.round(mgdl)) : mgdlToMmol(mgdl)
  var arrow = raw.arrow || arrowFromTrend(raw.trend)
  return {
    valueText: valueText,
    unitLabel: unit === 'mgdl' ? 'mg/dL' : 'mmol/L',
    arrow: arrow,
    ageText: formatAge(raw.ts, nowMs),
    sensor: raw.sensor ? String(raw.sensor) : '',
    raw: raw
  }
}
