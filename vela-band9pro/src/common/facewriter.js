/**
 * 手机 interconnect 推送 → storage（快应用 UI）+ cgm.txt（Lua 主页表盘）。
 * 在 app.onCreate 里 start()：手机 launchWearApp 后立刻有消息，不必等页面 onInit。
 *
 * 参考：ChrisB85/band10-cgm band-app/src/common/receiver.js
 */
import file from '@system.file'
import storage from '@system.storage'

import { STORAGE_KEY } from './protocol'
import { FACE_DATA_URI, toFaceData } from './facedata'

var conn = null
var listeners = []

export function onStored(cb) {
  if (typeof cb === 'function') listeners.push(cb)
}

function notify(raw) {
  for (var i = 0; i < listeners.length; i++) {
    try {
      listeners[i](raw)
    } catch (e) {
      console.warn('zhitang-band: listener', e)
    }
  }
}

function writeFaceFile(text, done) {
  if (!text) {
    // clear：写空文件，表盘 parse 失败后显示「无数据」
    file.writeText({
      uri: FACE_DATA_URI,
      text: '',
      success: function () {
        if (done) done()
      },
      fail: function (data, code) {
        console.warn('zhitang-band: face clear fail ' + code)
        if (done) done()
      }
    })
    return
  }
  file.writeText({
    uri: FACE_DATA_URI,
    text: text,
    success: function () {
      console.info('zhitang-band: wrote cgm.txt')
      if (done) done()
    },
    fail: function (data, code) {
      console.warn('zhitang-band: face write fail ' + code)
      if (done) done()
    }
  })
}

function persistStorage(raw) {
  try {
    storage.set({
      key: STORAGE_KEY,
      value: JSON.stringify(raw)
    })
  } catch (e) {
    console.warn('zhitang-band: storage set', e)
  }
}

export function storePayload(message) {
  var text = message
  if (message && typeof message === 'object') {
    text = message.data || message.message || message.body || ''
  }
  if (!text) return
  var raw
  try {
    raw = typeof text === 'string' ? JSON.parse(text) : text
  } catch (e) {
    console.warn('zhitang-band: bad payload', e)
    return
  }
  if (!raw) return

  if (raw.type === 'clear') {
    persistStorage({ type: 'clear', v: 1 })
    writeFaceFile('', function () {
      notify(raw)
    })
    return
  }

  var faceText = toFaceData(raw)
  persistStorage(raw)
  if (faceText) {
    writeFaceFile(faceText, function () {
      notify(raw)
    })
  } else {
    notify(raw)
  }
}

export function start() {
  if (conn) return
  try {
    // 部分固件 default import 的 instance 收不到消息；与 band10-cgm 一样用 require
    conn = require('@system.interconnect').instance()
    conn.onmessage = function (res) {
      storePayload(res && res.data !== undefined ? res.data : res)
    }
    console.info('zhitang-band: facewriter interconnect bound')
  } catch (e) {
    console.warn('zhitang-band: interconnect unavailable', e)
    conn = null
  }
}

export function stop() {
  if (conn && conn.close) {
    try {
      conn.close()
    } catch (e) {}
  }
  conn = null
  listeners.length = 0
}
