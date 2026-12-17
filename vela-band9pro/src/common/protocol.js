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
 *   "sensor": "Ottai",    // 可选，短标签
 *   "pts": [95,98,...,120], // 可选，近期点（mg/dL 整数，时间从早到晚，最多约 48）
 *   "lo": 70,             // 可选，目标下限 mg/dL（着色参考）
 *   "hi": 180             // 可选，目标上限 mg/dL
 * }
 *
 * 2) 清空 / 演示复位
 * { "type": "clear", "v": 1 }
 *
 * 手环端落盘：
 *   - storage key = "zhitang.glucose.v1"（JSON，快应用 UI）
 *   - internal://files/cgm.txt（Lua 主页表盘；见 facedata.js / watchface/FACE_DATA.md）
 *
 * 侧载：AstroBox 安装 dist/*.debug.*.rpk，再装 watchface/dist/zhitang-cgm.face；
 * 零售固件通常只接受 debug RPK。手机端「设置 → 手表 → 推送到小米手环」。
 *
 * 主页表盘：走 band10-cgm 同款「RPK 写文件 / Lua 读文件」，不是 wfDef dataSrc。
 * 二进制 wfDef 表盘仍无法绑第三方血糖。
 */

export var STORAGE_KEY = 'zhitang.glucose.v1'
export var PROTOCOL_VERSION = 1
export var MAX_SPARK_BARS = 36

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

function parsePts(raw) {
  if (!raw || !raw.pts || !raw.pts.length) return []
  var out = []
  for (var i = 0; i < raw.pts.length; i++) {
    var n = Number(raw.pts[i])
    if (isFinite(n) && n > 0) out.push(Math.round(n))
  }
  return out
}

/**
 * 把近期 mg/dL 点压成迷你柱高度（%），供手环 sparkline 使用。
 * @returns {{ bars: Array<{i:number,h:number}>, hasSpark: boolean }}
 */
export function buildSparkBars(pts, loMgdl, hiMgdl) {
  if (!pts || pts.length < 2) {
    return { bars: [], hasSpark: false }
  }
  var list = pts
  if (list.length > MAX_SPARK_BARS) {
    var step = list.length / MAX_SPARK_BARS
    var sampled = []
    for (var s = 0; s < MAX_SPARK_BARS - 1; s++) {
      sampled.push(list[Math.floor(s * step)])
    }
    sampled.push(list[list.length - 1])
    list = sampled
  }
  var lo = isFinite(Number(loMgdl)) && Number(loMgdl) > 0 ? Number(loMgdl) : 70
  var hi = isFinite(Number(hiMgdl)) && Number(hiMgdl) > lo ? Number(hiMgdl) : 180
  var minV = Math.min.apply(null, list)
  var maxV = Math.max.apply(null, list)
  var pad = Math.max(8, Math.round((maxV - minV) * 0.15) || 8)
  var yMin = Math.min(minV - pad, lo - 10)
  var yMax = Math.max(maxV + pad, hi + 10)
  if (yMax <= yMin) yMax = yMin + 40
  var span = yMax - yMin
  var bars = []
  for (var i = 0; i < list.length; i++) {
    var h = Math.round(((list[i] - yMin) / span) * 100)
    if (h < 8) h = 8
    if (h > 100) h = 100
    bars.push({ i: i, h: h })
  }
  return { bars: bars, hasSpark: true }
}

/**
 * 规范化手机推送或 storage 里的对象 → UI 模型
 * @returns {{ valueText: string, arrow: string, ageText: string, sensor: string, sparkBars: Array, hasSpark: boolean, raw: object }|null}
 */
export function normalizeReading(raw, nowMs) {
  if (!raw || raw.type === 'clear') return null
  var mgdl = Number(raw.mgdl)
  if (!isFinite(mgdl) || mgdl <= 0) return null
  var unit = raw.unit === 'mgdl' ? 'mgdl' : 'mmol'
  var valueText = unit === 'mgdl' ? String(Math.round(mgdl)) : mgdlToMmol(mgdl)
  var arrow = raw.arrow || arrowFromTrend(raw.trend)
  var pts = parsePts(raw)
  if (pts.length === 0) pts = [Math.round(mgdl)]
  var spark = buildSparkBars(pts, raw.lo, raw.hi)
  return {
    valueText: valueText,
    unitLabel: unit === 'mgdl' ? 'mg/dL' : 'mmol/L',
    arrow: arrow,
    ageText: formatAge(raw.ts, nowMs),
    sensor: raw.sensor ? String(raw.sensor) : '',
    sparkBars: spark.bars,
    hasSpark: spark.hasSpark,
    raw: raw
  }
}
